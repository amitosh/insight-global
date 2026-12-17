package com.amitosh.insightglobal.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * Exposes author history assembled from the article-users and articles APIs.
 */
@RestController
@Tag(name = "Author history", description = "Author details and article titles")
public class ArticleUserController
{
    private static final Logger log = LoggerFactory.getLogger(ArticleUserController.class);
    private static final String ARTICLE_USERS_URL = "https://jsonmock.hackerrank.com/api/article_users";
    private static final String ARTICLE_URL = "https://jsonmock.hackerrank.com/api/articles";

    private final RestClient restClient;

    public ArticleUserController(RestClient.Builder restClientBuilder)
    {
        this.restClient = restClientBuilder.build();
    }

    /**
     * Builds an author's history from their about text and article titles.
     * Both upstream APIs are read page by page until all results are collected.
     *
     * @param username author username to look up
     * @return the author's non-empty about text and article titles as JSON
     */
    @GetMapping("/api/article_users")
    @Operation(summary = "Get an author's history",
            description = "Returns the author's about text and article titles across all result pages.")
    @ApiResponse(responseCode = "200", description = "Author history returned successfully")
    public ResponseEntity<List<String>> getAuthorHistory(
            @Parameter(description = "Username of the author", example = "coloneltcb")
            @RequestParam String username)
    {
        if (!StringUtils.hasText(username))
        {
            throw new IllegalArgumentException("Username must not be blank");
        }

        log.info("Starting author history request");
        List<String> history = new ArrayList<>();

        JsonNode userPage = fetchPage(ARTICLE_USERS_URL, "username", username, 1);
        addAuthorAbout(userPage, username, history);
        int userTotalPages = userPage.path("total_pages").asInt(1);
        for (int page = 2; page <= userTotalPages; page++)
        {
            addAuthorAbout(fetchPage(ARTICLE_USERS_URL, "username", username, page), username, history);
        }

        JsonNode articlePage = fetchPage(ARTICLE_URL, "author", username, 1);
        addArticleTitles(articlePage, history);
        int articleTotalPages = articlePage.path("total_pages").asInt(1);
        for (int page = 2; page <= articleTotalPages; page++)
        {
            addArticleTitles(fetchPage(ARTICLE_URL, "author", username, page), history);
        }

        log.info("Completed author history request with {} entries", history.size());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(history);
    }

    /**
     * Fetches one filtered page from an upstream API and parses its JSON response.
     *
     * @param endpoint upstream API endpoint
     * @param filterName query parameter used to filter the results
     * @param username author username passed as the filter value
     * @param page page number to fetch
     * @return parsed JSON response for the requested page
     */
    private JsonNode fetchPage(String endpoint, String filterName, String username, int page)
    {
        log.debug("Fetching page {} from {}", page, endpoint);
        URI uri = UriComponentsBuilder.fromUriString(endpoint)
                .queryParam(filterName, username)
                .queryParam("page", page)
                .build()
                .encode()
                .toUri();
        String response = restClient.get()
                .uri(uri)
                .retrieve()
                .body(String.class);
        return (new ObjectMapper()).readTree(response);
    }

    /**
     * Adds the matching author's non-blank about text from a response page.
     *
     * @param response parsed article-users response
     * @param username username to match
     * @param history list receiving the about text, when present
     */
    private void addAuthorAbout(JsonNode response, String username, List<String> history)
    {
        JsonNode data = response.path("data");
        if (!data.isArray())
        {
            log.warn("Article-user response data is not an array");
            return;
        }

        for (JsonNode user : data)
        {
            if (username.equals(user.path("username").asString()))
            {
                String about = user.path("about").asString();
                if (StringUtils.hasText(about))
                {
                    history.add(about);
                }
                return;
            }
        }
    }

    /**
     * Adds non-blank article titles, using {@code story_title} when {@code title}
     * is blank.
     *
     * @param response parsed articles response
     * @param history list receiving the article titles
     */
    private void addArticleTitles(JsonNode response, List<String> history)
    {
        JsonNode data = response.path("data");
        if (!data.isArray())
        {
            log.warn("Article response data is not an array");
            return;
        }

        for (JsonNode article : data)
        {
            String title = article.path("title").asString();
            if (!StringUtils.hasText(title))
            {
                title = article.path("story_title").asString();
            }
            if (StringUtils.hasText(title))
            {
                history.add(title);
            }
        }
    }
}
