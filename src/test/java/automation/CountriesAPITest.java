package automation;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import org.testng.Assert;

import io.restassured.RestAssured;

public class CountriesAPITest{
    @BeforeClass
    public void setup(){
        //Initialization of Baseurl for API
       RestAssured.baseURI = "https://restcountries.com/v3.1";
    }
    @Test
    public void validCountry_Test(){
    	//taking response of valid country
        Response response = RestAssured.given().when().
                            get("/name/India?fullText=true")
                            .then()
                            .statusCode(200)
                            .extract().response();
        String responseBody = response.asString();
        Assert.assertTrue(responseBody.contains("India"));

    }
    @Test
    public void invalidCountry_Test(){
    	//verify when we pass invalid country name 404 error observed
        RestAssured.given().when().
                            get("/name/abcd?fullText=true")
                            .then()
                            .statusCode(404);
                
    }
}