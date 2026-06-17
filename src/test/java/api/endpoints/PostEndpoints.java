package api.endpoints;

import api.ApiClient;
import io.restassured.response.Response;

public class PostEndpoints {

    public Response getAllPosts() {

        return ApiClient.getRequestSpec()
                .when()
                .get("/posts");
    }

    public Response getPostById(int id) {

        return ApiClient.getRequestSpec()
                .when()
                .get("/posts/" + id);
    }

    public Response createPost(String body) {

        return ApiClient.getRequestSpec()
                .body(body)
                .when()
                .post("/posts");
    }

    public Response updatePost(int id, String body) {

        return ApiClient.getRequestSpec()
                .body(body)
                .when()
                .put("/posts/" + id);
    }

    public Response deletePost(int id) {

        return ApiClient.getRequestSpec()
                .when()
                .delete("/posts/" + id);
    }
}