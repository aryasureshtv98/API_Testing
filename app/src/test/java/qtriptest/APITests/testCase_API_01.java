package qtriptest.APITests;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;
import java.util.UUID;



public class testCase_API_01 {
    @Test(groups = {"API Tests"})
   public void testRegisterLoginFLow()
   {
     RestAssured.baseURI="https://qtrip-backend.labs.crio.do";
     RestAssured.basePath="/api/v1/register";
     RequestSpecification http=RestAssured.given();

     String emailID="test_"+UUID.randomUUID()+"@gmail.com";
     String requestBody="{\"email\":\""+emailID+"\",\"password\":\"s@gmail.com\",\"confirmpassword\":\"s@gmail.com\"}";
     Response response=http.contentType(ContentType.JSON).body(requestBody).post();
     Assert.assertEquals(response.getStatusCode(), 201);

     RestAssured.baseURI="https://qtrip-backend.labs.crio.do";
     RestAssured.basePath="/api/v1/login";
     http=RestAssured.given();
     requestBody="{\"email\":\""+emailID+"\",\"password\":\"s@gmail.com\"}";
     response=http.contentType(ContentType.JSON).body(requestBody).post();
     Assert.assertEquals(response.getStatusCode(), 201);
     Assert.assertNotNull(response.jsonPath().getString("data.token"), "Token cannot be null");
     Assert.assertNotNull(response.jsonPath().getString("data.id"), "User ID cannot be null");
   }
}
