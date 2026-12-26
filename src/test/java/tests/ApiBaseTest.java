package tests;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import java.util.Map;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ApiBaseTest {
    protected static final String BASE_URL = "https://restful-booker.herokuapp.com";
    protected final Gson gson = new Gson();
    protected Playwright playwright;
    protected APIRequestContext api;

    @BeforeClass
    public void setupApiContext() {
        playwright = Playwright.create();
        api = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(BASE_URL)
                .setExtraHTTPHeaders(Map.of(
                        "Content-Type", "application/json",
                        "Accept", "application/json")));
    }

    @AfterClass
    public void tearDownApiContext() {
        if (api != null) {
            api.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
