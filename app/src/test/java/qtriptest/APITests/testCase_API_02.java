package qtriptest.APITests;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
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

import java.io.File;
import java.util.LinkedHashMap;
import java.util.UUID;
public class testCase_API_02 {
  @Test(groups = {"API Tests"})
  public void testCitySearch()
  {
    RestAssured.baseURI="https://qtrip-backend.labs.crio.do";
    RestAssured.basePath="/api/v1/cities?q=beng";
    RequestSpecification http=RestAssured.given();

    Response response=http.get();
    Assert.assertEquals(response.getStatusCode(), 200);
    System.out.println(response.jsonPath().getList("$").size());
    
    //Assert.assertEquals(response.jsonPath().getList("$").size(), 1);
    
    Assert.assertEquals(response.jsonPath().getString("[0].description"),"100+ Places");
    

  }
    




}
