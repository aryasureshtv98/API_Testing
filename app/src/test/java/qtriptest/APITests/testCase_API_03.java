package qtriptest.APITests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.openqa.selenium.json.Json;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.UUID;

public class testCase_API_03 {
  @Test(groups = {"API Tests"})
  public void testReservationMade() {

    String baseURI = "https://qtrip-backend.labs.crio.do";
    String emailID = "test_" + UUID.randomUUID() + "@gmail.com";
    String registerBody = "{ \"email\":\"" + emailID + "\", \"password\":\"Password@12\", \"confirmpassword\":\"Password@12\" }";
    Response registerResponse = RestAssured.given().baseUri(baseURI).basePath("/api/v1/register").contentType(ContentType.JSON).body(registerBody).post();
    Assert.assertEquals(registerResponse.getStatusCode(), 201, "User registration failed");
    String loginBody = "{ \"email\":\"" + emailID + "\", \"password\":\"Password@12\" }";
    Response loginResponse = RestAssured.given().baseUri(baseURI).basePath("/api/v1/login").contentType(ContentType.JSON).body(loginBody).post();
    Assert.assertEquals(loginResponse.getStatusCode(), 201, "User login failed");
    String token = loginResponse.jsonPath().getString("data.token");
    String userId = loginResponse.jsonPath().getString("data.id");
    Assert.assertNotNull(token, "Token should not be null");
    Assert.assertNotNull(userId, "User ID should not be null");
    Response adventureResponse = RestAssured.given().baseUri(baseURI).basePath("/api/v1/adventures").queryParam("city", "bengaluru").contentType(ContentType.JSON).get();
    Assert.assertEquals(adventureResponse.getStatusCode(), 200, "Get adventures API failed");
    String adventureId = adventureResponse.jsonPath().getString("[0].id");
    Assert.assertNotNull(adventureId, "No adventure found for the city");
    String bookingBody = "{"+ "\"userId\":\"" + userId + "\","+ "\"name\":\"TestUser\","+ "\"date\":\"2025-12-12\","+ "\"person\":2,"+ "\"adventure\":\"" + adventureId + "\""+ "}";
    Response bookingResponse = RestAssured.given().baseUri(baseURI).basePath("/api/v1/reservations/new").header("Authorization", "Bearer " + token).contentType(ContentType.JSON).body(bookingBody).post();
    Assert.assertEquals(bookingResponse.getStatusCode(), 200, "Booking API failed");
    Response getReservationsResponse = RestAssured.given().baseUri(baseURI).basePath("/api/v1/reservations").queryParam("id", userId).header("Authorization", "Bearer " + token).get();
    Assert.assertEquals(getReservationsResponse.getStatusCode(), 200, "Get reservations API failed");
    boolean bookingFound = getReservationsResponse.jsonPath().getList("adventure").contains(adventureId);
    Assert.assertTrue(bookingFound, "Booked adventure not found in reservation list");
    System.out.println("Reservation successfully created for user: " + emailID);
  }
   
}
