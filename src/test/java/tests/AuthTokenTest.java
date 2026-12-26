package tests;

import com.google.gson.JsonObject;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTokenTest extends ApiBaseTest {

    @Test
    public void createTokenWithValidCredentials() {
        APIResponse response = api.post("/auth", RequestOptions.create()
                .setData(Map.of("username", "admin", "password", "password123")));

        Assert.assertEquals(response.status(), 200);
        JsonObject body = gson.fromJson(response.text(), JsonObject.class);
        Assert.assertTrue(body.has("token"));
        Assert.assertFalse(body.get("token").getAsString().isBlank());
    }

    @Test
    public void createTokenWithInvalidPasswordReturnsReason() {
        APIResponse response = api.post("/auth", RequestOptions.create()
                .setData(Map.of("username", "admin", "password", "wrongpass")));

        Assert.assertEquals(response.status(), 200);
        JsonObject body = gson.fromJson(response.text(), JsonObject.class);
        Assert.assertEquals(body.get("reason").getAsString(), "Bad credentials");
    }
}
