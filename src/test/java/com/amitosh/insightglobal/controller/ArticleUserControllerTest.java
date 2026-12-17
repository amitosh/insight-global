package com.amitosh.insightglobal.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class ArticleUserControllerTest
{
    private static final String ARTICLE_USERS_URL = "https://jsonmock.hackerrank.com/api/article_users";
    private static final String ARTICLES_URL = "https://jsonmock.hackerrank.com/api/articles";

    private MockRestServiceServer mockServer;
    private ArticleUserController controller;

    @BeforeEach
    void setUp()
    {
        RestClient.Builder restClientBuilder = RestClient.builder();
        mockServer = MockRestServiceServer.bindTo(restClientBuilder).build();
        controller = new ArticleUserController(restClientBuilder);
    }

    @Test
    void returnsAboutAndArticleTitlesAcrossPages()
    {
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=alice&page=1"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 1,
                          "data": [{"username": "alice", "about": "Author bio"}]
                        }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=alice&page=1"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 2,
                          "data": [
                            {"title": "First article", "story_title": "Ignored fallback"},
                            {"title": "", "story_title": "Fallback story"},
                            {"title": "", "story_title": ""}
                          ]
                        }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=alice&page=2"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 2,
                          "data": [{"title": "Second article", "story_title": null}]
                        }
                        """, MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("alice");

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).containsExactly(
                "Author bio", "First article", "Fallback story", "Second article");
        mockServer.verify();
    }

    @Test
    void skipsBlankAboutAndTitlesAndHandlesNonArrayUserData()
    {
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=alice&page=1"))
                .andRespond(withSuccess("""
                        {"total_pages": 1, "data": {"username": "alice", "about": "Not an array"}}
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=alice&page=1"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 1,
                          "data": [
                            {"title": "", "story_title": null},
                            {"title": null, "story_title": "  "}
                          ]
                        }
                        """, MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("alice");

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(List.of());
        mockServer.verify();
    }

    @Test
    void ignoresAboutWhenUsernameDoesNotMatch()
    {
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=alice&page=1"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 1,
                          "data": [{"username": "another-user", "about": "Not Alice"}]
                        }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=alice&page=1"))
                .andRespond(withSuccess("{\"total_pages\":1,\"data\":[]}", MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("alice");

        assertThat(response.getBody()).isEmpty();
        mockServer.verify();
    }
}

