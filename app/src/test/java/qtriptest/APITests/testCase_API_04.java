package qtriptest.APITests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class testCase_API_04 {

    @Test(groups = {"API Tests"})
    public void testNegativeRegistrationFLow()
    {
      RestAssured.baseURI="https://qtrip-backend.labs.crio.do";
      RestAssured.basePath="/api/v1/register";
      RequestSpecification http=RestAssured.given();
 
      String emailID="test_" + UUID.randomUUID() + "@gmail.com";
      String requestBody="{\"email\":\""+emailID+"\",\"password\":\"abcdd@gmail.com\",\"confirmpassword\":\"abcdd@gmail.com\"}";
      Response response=http.contentType(ContentType.JSON).body(requestBody).post();
      Assert.assertEquals(response.getStatusCode(), 201);
 
      RestAssured.baseURI="https://qtrip-backend.labs.crio.do";
      RestAssured.basePath="/api/v1/register";
      http=RestAssured.given();
      response=http.contentType(ContentType.JSON).body(requestBody).post();
      Assert.assertEquals(response.getStatusCode(), 400);
      Assert.assertEquals(response.jsonPath().getString("message"), "Email already exists");
  
    }
}




