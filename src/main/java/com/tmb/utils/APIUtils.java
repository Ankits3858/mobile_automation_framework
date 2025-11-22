package com.tmb.utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class APIUtils {

    private String baseURI;
    private String authToken;
    private List<Response> responses;
    private List<Long> responseTimes;

    public APIUtils() {
        this.responses = new ArrayList<>();
        this.responseTimes = new ArrayList<>();
    }

    public void setBaseURI(String baseURI) {
        this.baseURI = baseURI;
        RestAssured.baseURI = baseURI;
    }

    public String getAuthToken() {
        Response response = given()
                .contentType(ContentType.JSON)
                .body("{\"username\":\"testuser\",\"password\":\"testpass\"}")
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract().response();
        
        this.authToken = response.jsonPath().getString("token");
        return this.authToken;
    }

    public Response getUserProfile() {
        Response response = given()
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON)
                .when()
                .get("/api/user/profile")
                .then()
                .extract().response();
        
        responses.add(response);
        responseTimes.add(response.getTime());
        return response;
    }

    public Response syncUserProfile(String updatedName) {
        Response response = given()
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON)
                .body("{\"name\":\"" + updatedName + "\"}")
                .when()
                .put("/api/user/profile")
                .then()
                .extract().response();
        
        responses.add(response);
        responseTimes.add(response.getTime());
        return response;
    }

    public Response makeRequest(String endpoint, String method) {
        RequestSpecification request = given()
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON);

        Response response;
        switch (method.toUpperCase()) {
            case "GET":
                response = request.when().get(endpoint);
                break;
            case "POST":
                response = request.when().post(endpoint);
                break;
            case "PUT":
                response = request.when().put(endpoint);
                break;
            case "DELETE":
                response = request.when().delete(endpoint);
                break;
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
        
        responses.add(response);
        responseTimes.add(response.getTime());
        return response;
    }

    public boolean areAllRequestsSuccessful() {
        return responses.stream().allMatch(r -> r.getStatusCode() >= 200 && r.getStatusCode() < 300);
    }

    public double getAverageResponseTime() {
        return responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);
    }

    public long getMaxResponseTime() {
        return responseTimes.stream().mapToLong(Long::longValue).max().orElse(0L);
    }

    public Response get(String endpoint, Map<String, String> headers, Map<String, String> params) {
        RequestSpecification request = given().contentType(ContentType.JSON);
        
        if (headers != null) {
            request.headers(headers);
        }
        if (params != null) {
            request.queryParams(params);
        }
        
        return request.when().get(endpoint).then().extract().response();
    }

    public Response post(String endpoint, Object body, Map<String, String> headers) {
        RequestSpecification request = given().contentType(ContentType.JSON);
        
        if (headers != null) {
            request.headers(headers);
        }
        
        return request.body(body).when().post(endpoint).then().extract().response();
    }

    public void resetMetrics() {
        responses.clear();
        responseTimes.clear();
    }
}
