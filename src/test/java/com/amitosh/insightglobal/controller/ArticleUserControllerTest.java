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
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=coloneltcb&page=1"))
                .andRespond(withSuccess("""
                        {
                             "page": 1,
                             "per_page": 10,
                             "total": 1,
                             "total_pages": 1,
                             "data": [
                                 {
                                     "id": 12,
                                     "username": "coloneltcb",
                                     "about": "I work at Twilio, with Jol Franusic. Comments are my own.<p>[ my public key: https://keybase.io/selviano; my proof: https://keybase.io/selviano/sigs/fxZxeSakx-aPR2d0iICZU9FpHnDqPDW0Kz4s9OkrGS0 ]",
                                     "submitted": 2249,
                                     "updated_at": "2019-08-31T20:31:24.000Z",
                                     "submission_count": 2137,
                                     "comment_count": 88,
                                     "created_at": 1205248131
                                 }
                             ]
                         }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=coloneltcb&page=1"))
                .andRespond(withSuccess("""
                        {
                             "page": 1,
                             "per_page": 10,
                             "total": 14,
                             "total_pages": 2,
                             "data": [
                                 {
                                     "title": "Paul Allen has died",
                                     "url": "https://www.cnbc.com/2018/10/15/microsoft-co-founder-paul-allen-dies-of-cancer-at-age-65.html",
                                     "author": "coloneltcb",
                                     "num_comments": 277,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1539640814
                                 },
                                 {
                                     "title": "No Thank You, Mr. Pecker",
                                     "url": "https://medium.com/@jeffreypbezos/no-thank-you-mr-pecker-146e3922310f",
                                     "author": "coloneltcb",
                                     "num_comments": 730,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1549579936
                                 },
                                 {
                                     "title": "Uber Paid Hackers to Delete Stolen Data on 57M People",
                                     "url": "https://www.bloomberg.com/news/articles/2017-11-21/uber-concealed-cyberattack-that-exposed-57-million-people-s-data",
                                     "author": "coloneltcb",
                                     "num_comments": 572,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1511301725
                                 },
                                 {
                                     "title": "Facebook Network Breach Impacts Up to 50M Users",
                                     "url": "https://www.nytimes.com/2018/09/28/technology/facebook-hack-data-breach.html",
                                     "author": "coloneltcb",
                                     "num_comments": 609,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1538153229
                                 },
                                 {
                                     "title": "Leonard Nimoy, Spock of ‘Star Trek,’ Dies at 83",
                                     "url": "http://www.nytimes.com/2015/02/27/arts/television/leonard-nimoy-spock-of-star-trek-dies-at-83.html?smid=tw-bna",
                                     "author": "coloneltcb",
                                     "num_comments": 165,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1425057162
                                 },
                                 {
                                     "title": "Obama Commutes Bulk of Chelsea Manning’s Sentence",
                                     "url": "https://www.nytimes.com/2017/01/17/us/politics/obama-commutes-bulk-of-chelsea-mannings-sentence.html?_r=0",
                                     "author": "coloneltcb",
                                     "num_comments": 713,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1484687885
                                 },
                                 {
                                     "title": "Apple has pushed a silent Mac update to remove hidden Zoom web server",
                                     "url": "https://techcrunch.com/2019/07/10/apple-silent-update-zoom-app/",
                                     "author": "coloneltcb",
                                     "num_comments": 532,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1562797504
                                 },
                                 {
                                     "title": "Uber's playbook for sabotaging Lyft",
                                     "url": "http://www.theverge.com/2014/8/26/6067663/this-is-ubers-playbook-for-sabotaging-lyft",
                                     "author": "coloneltcb",
                                     "num_comments": 391,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1409082197
                                 },
                                 {
                                     "title": "Silicon Valley Women, in Cultural Shift, Frankly Describe Sexual Harassment",
                                     "url": "https://www.nytimes.com/2017/06/30/technology/women-entrepreneurs-speak-out-sexual-harassment.html?_r=0",
                                     "author": "coloneltcb",
                                     "num_comments": 730,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1498859192
                                 },
                                 {
                                     "title": "AMP for email is a terrible idea",
                                     "url": "https://techcrunch.com/2018/02/13/amp-for-email-is-a-terrible-idea/",
                                     "author": "coloneltcb",
                                     "num_comments": 465,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1518567466
                                 }
                             ]
                         }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=coloneltcb&page=2"))
                .andRespond(withSuccess("""
                        {
                             "page": 2,
                             "per_page": 10,
                             "total": 14,
                             "total_pages": 2,
                             "data": [
                                 {
                                     "title": null,
                                     "url": null,
                                     "author": "coloneltcb",
                                     "num_comments": 764,
                                     "story_id": null,
                                     "story_title": "How Uber Used Secret “Greyball” Tool to Deceive Authorities Worldwide",
                                     "story_url": "https://www.nytimes.com/2017/03/03/technology/uber-greyball-program-evade-authorities.html?_r=0",
                                     "parent_id": null,
                                     "created_at": 1488569681
                                 },
                                 {
                                     "title": "FTC Probing Facebook for Use of Personal Data, Source Says",
                                     "url": "https://www.bloomberg.com/news/articles/2018-03-20/ftc-said-to-be-probing-facebook-for-use-of-personal-data",
                                     "author": "coloneltcb",
                                     "num_comments": 371,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1521552658
                                 },
                                 {
                                     "title": "WhatsApp co-founder tells everyone to delete Facebook",
                                     "url": "https://www.theverge.com/2018/3/20/17145200/brian-acton-delete-facebook-whatsapp",
                                     "author": "coloneltcb",
                                     "num_comments": 628,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1521588274
                                 },
                                 {
                                     "title": "Hijack of Amazon’s domain service used to reroute web traffic for two hours",
                                     "url": "https://doublepulsar.com/hijack-of-amazons-internet-domain-service-used-to-reroute-web-traffic-for-two-hours-unnoticed-3a6f0dda6a6f",
                                     "author": "coloneltcb",
                                     "num_comments": 284,
                                     "story_id": null,
                                     "story_title": null,
                                     "story_url": null,
                                     "parent_id": null,
                                     "created_at": 1524591279
                                 }
                             ]
                         }
                        """, MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("coloneltcb");

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).contains(
                "I work at Twilio, with Jol Franusic. Comments are my own.<p>[ my public key: https://keybase.io/selviano; my proof: https://keybase.io/selviano/sigs/fxZxeSakx-aPR2d0iICZU9FpHnDqPDW0Kz4s9OkrGS0 ]",
                "Paul Allen has died",
                "No Thank You, Mr. Pecker",
                "Uber Paid Hackers to Delete Stolen Data on 57M People",
                "Facebook Network Breach Impacts Up to 50M Users",
                "Leonard Nimoy, Spock of ‘Star Trek,’ Dies at 83",
                "Obama Commutes Bulk of Chelsea Manning’s Sentence",
                "Apple has pushed a silent Mac update to remove hidden Zoom web server",
                "Uber's playbook for sabotaging Lyft",
                "Silicon Valley Women, in Cultural Shift, Frankly Describe Sexual Harassment",
                "AMP for email is a terrible idea",
                "How Uber Used Secret “Greyball” Tool to Deceive Authorities Worldwide",
                "FTC Probing Facebook for Use of Personal Data, Source Says",
                "WhatsApp co-founder tells everyone to delete Facebook",
                "Hijack of Amazon’s domain service used to reroute web traffic for two hours");
        mockServer.verify();
    }

    @Test
    void skipsBlankAboutAndTitlesAndHandlesNonArrayUserData()
    {
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=test&page=1"))
                .andRespond(withSuccess("""
                        {"page":1,"per_page":10,"total":0,"total_pages":0,"data":[]}
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=test&page=1"))
                .andRespond(withSuccess("""
                       {"page":1,"per_page":10,"total":0,"total_pages":0,"data":[]}
                        """, MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("test");

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(List.of());
        mockServer.verify();
    }

    @Test
    void ignoresAboutWhenUsernameDoesNotMatch()
    {
        mockServer.expect(requestTo(ARTICLE_USERS_URL + "?username=coloneltcb&page=1"))
                .andRespond(withSuccess("""
                        {
                          "total_pages": 1,
                          "data": [{"username": "another-user", "about": "Not coloneltcb"}]
                        }
                        """, MediaType.APPLICATION_JSON));
        mockServer.expect(requestTo(ARTICLES_URL + "?author=coloneltcb&page=1"))
                .andRespond(withSuccess("{\"total_pages\":1,\"data\":[]}", MediaType.APPLICATION_JSON));

        var response = controller.getAuthorHistory("coloneltcb");

        assertThat(response.getBody()).isEmpty();
        mockServer.verify();
    }
}

