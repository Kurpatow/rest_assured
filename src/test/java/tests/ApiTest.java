package tests;

import api.endpoints.PostEndpoints;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class ApiTest {

    PostEndpoints postApi = new PostEndpoints();

    @Test
    void getAllPostsTest() {

        postApi.getAllPosts()
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    void getPostByIdTest() {

        postApi.getPostById(1)
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", notNullValue());
    }

    @Test
    void createPostTest() {

        String body = """
                {
                  "title":"My Post",
                  "body":"REST Assured Homework",
                  "userId":1
                }
                """;

        Response response =
                postApi.createPost(body);

        response.then()
                .statusCode(201)
                .body("title", equalTo("My Post"));

        int id =
                response.jsonPath().getInt("id");

        System.out.println("Created ID = " + id);
    }

    @Test
    void updatePostTest() {

        String body = """
                {
                  "id":1,
                  "title":"Updated Title",
                  "body":"Updated Body",
                  "userId":1
                }
                """;

        postApi.updatePost(1, body)
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"));
    }

    @Test
    void deletePostTest() {

        postApi.deletePost(1)
                .then()
                .statusCode(200);
    }
}