package com.auc.edu.testcases;

import com.auc.edu.utils.LoggerUtil;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * API Tests using RestAssured against JSONPlaceholder
 * JSONPlaceholder is a free stable REST API for practice
 * Endpoints: /posts, /users, /comments, /todos
 *
 * HTTP Methods:
 * GET    = fetch/read data
 * POST   = create new data
 * PUT    = update existing data
 * DELETE = remove data
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ApiTest extends ApiBaseTest {

    private static final Logger log = LoggerUtil.getLogger(ApiTest.class);

    // ── GET Tests ──────────────────────────────────────────────────────────

    @Test
    @Order(1)
    @DisplayName("GET - Fetch all posts")
    public void testGetAllPosts() {
        log.info("▶ Testing GET all posts");

        given()
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()",       equalTo(100))    // JSONPlaceholder has 100 posts
            .body("[0].id",       equalTo(1))
            .body("[0].title",    notNullValue())
            .body("[0].body",     notNullValue())
            .body("[0].userId",   notNullValue());

        log.info("✅ GET all posts passed");
    }

    @Test
    @Order(2)
    @DisplayName("GET - Fetch single post by ID")
    public void testGetSinglePost() {
        log.info("▶ Testing GET single post");

        given()
            .pathParam("id", 1)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200)
            .body("id",     equalTo(1))
            .body("title",  notNullValue())
            .body("body",   notNullValue())
            .body("userId", notNullValue());

        log.info("✅ GET single post passed");
    }

    @Test
    @Order(3)
    @DisplayName("GET - Fetch non-existent post returns 404")
    public void testGetNonExistentPost() {
        log.info("▶ Testing GET non-existent post");

        given()
            .pathParam("id", 9999)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(404);

        log.info("✅ GET non-existent post returned 404 as expected");
    }

    @Test
    @Order(4)
    @DisplayName("GET - Fetch all users")
    public void testGetAllUsers() {
        log.info("▶ Testing GET all users");

        given()
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("size()",       equalTo(10))     // JSONPlaceholder has 10 users
            .body("[0].id",       notNullValue())
            .body("[0].name",     notNullValue())
            .body("[0].email",    notNullValue())
            .body("[0].username", notNullValue());

        log.info("✅ GET all users passed");
    }

    @Test
    @Order(5)
    @DisplayName("GET - Fetch comments for a post")
    public void testGetCommentsForPost() {
        log.info("▶ Testing GET comments for post");

        given()
            .queryParam("postId", 1)
        .when()
            .get("/comments")
        .then()
            .statusCode(200)
            .body("size()",          greaterThan(0))
            .body("[0].postId",      equalTo(1))
            .body("[0].name",        notNullValue())
            .body("[0].email",       notNullValue())
            .body("[0].body",        notNullValue());

        log.info("✅ GET comments for post passed");
    }

    // ── POST Tests ─────────────────────────────────────────────────────────

    @Test
    @Order(6)
    @DisplayName("POST - Create a new post")
    public void testCreatePost() {
        log.info("▶ Testing POST create post");

        String requestBody = "{\n" +
                "    \"title\": \"My Automation Test Post\",\n" +
                "    \"body\": \"This post was created by RestAssured\",\n" +
                "    \"userId\": 1\n" +
                "}";

        Response response =
            given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .post("/posts")
            .then()
                .statusCode(201)
                .body("title",  equalTo("My Automation Test Post"))
                .body("body",   equalTo("This post was created by RestAssured"))
                .body("userId", equalTo(1))
                .body("id",     notNullValue())
            .extract()
                .response();

        int createdPostId = response.jsonPath().getInt("id");
        log.info("✅ POST create post passed — Created post ID: {}", createdPostId);
    }

    @Test
    @Order(7)
    @DisplayName("POST - Create a new user")
    public void testCreateUser() {
        log.info("▶ Testing POST create user");

        String requestBody = "{\n" +
                "    \"name\": \"John Doe\",\n" +
                "    \"username\": \"johndoe\",\n" +
                "    \"email\": \"john.doe@example.com\"\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name",     equalTo("John Doe"))
            .body("username", equalTo("johndoe"))
            .body("email",    equalTo("john.doe@example.com"))
            .body("id",       notNullValue());

        log.info("✅ POST create user passed");
    }

    // ── PUT Tests ──────────────────────────────────────────────────────────

    @Test
    @Order(8)
    @DisplayName("PUT - Update an existing post")
    public void testUpdatePost() {
        log.info("▶ Testing PUT update post");

        String requestBody = "{\n" +
                "    \"id\": 1,\n" +
                "    \"title\": \"Updated Post Title\",\n" +
                "    \"body\": \"Updated post body content\",\n" +
                "    \"userId\": 1\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .pathParam("id", 1)
        .when()
            .put("/posts/{id}")
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Post Title"))
            .body("body",  equalTo("Updated post body content"))
            .body("id",    equalTo(1));

        log.info("✅ PUT update post passed");
    }

    // ── DELETE Tests ───────────────────────────────────────────────────────

    @Test
    @Order(9)
    @DisplayName("DELETE - Delete a post")
    public void testDeletePost() {
        log.info("▶ Testing DELETE post");

        given()
            .pathParam("id", 1)
        .when()
            .delete("/posts/{id}")
        .then()
            .statusCode(200);              // JSONPlaceholder returns 200 for DELETE

        log.info("✅ DELETE post passed");
    }

    // ── Response Extraction Tests ──────────────────────────────────────────

    @Test
    @Order(10)
    @DisplayName("GET - Extract and verify specific field values")
    public void testExtractResponseValues() {
        log.info("▶ Testing response value extraction");

        Response response =
            given()
                .pathParam("id", 1)
            .when()
                .get("/users/{id}")
            .then()
                .statusCode(200)
            .extract()
                .response();

        // Extract individual fields from response
        String name     = response.jsonPath().getString("name");
        String email    = response.jsonPath().getString("email");
        String username = response.jsonPath().getString("username");

        log.info("✅ Extracted user - Name: {}, Email: {}, Username: {}", name, email, username);

        // Assert extracted values
        assert name     != null : "Name should not be null";
        assert email    != null : "Email should not be null";
        assert username != null : "Username should not be null";

        log.info("✅ Response extraction test passed");
    }
}