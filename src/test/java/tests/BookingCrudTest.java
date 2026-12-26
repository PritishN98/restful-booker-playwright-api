package tests;

import com.google.gson.JsonObject;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingCrudTest extends ApiBaseTest {

    private String fetchAuthToken() {
        APIResponse authRes = api.post("/auth", RequestOptions.create()
                .setData(Map.of("username", "admin", "password", "password123")));
        Assert.assertEquals(authRes.status(), 200);
        return gson.fromJson(authRes.text(), JsonObject.class).get("token").getAsString();
    }

    @Test
    public void bookingFullCrudLifecycle() {
        Map<String, Object> createPayload = Map.of(
                "firstname", "Pritish",
                "lastname", "Nagargoje",
                "totalprice", 1500,
                "depositpaid", true,
                "bookingdates", Map.of("checkin", "2026-12-28", "checkout", "2026-12-30"),
                "additionalneeds", "Breakfast");

        APIResponse createRes = api.post("/booking", RequestOptions.create().setData(createPayload));
        Assert.assertEquals(createRes.status(), 200);
        JsonObject created = gson.fromJson(createRes.text(), JsonObject.class);
        int bookingId = created.get("bookingid").getAsInt();
        Assert.assertTrue(bookingId > 0);
        Assert.assertEquals(created.getAsJsonObject("booking").get("firstname").getAsString(), "Pritish");

        APIResponse getRes = api.get("/booking/" + bookingId);
        Assert.assertEquals(getRes.status(), 200);
        JsonObject fetched = gson.fromJson(getRes.text(), JsonObject.class);
        Assert.assertEquals(fetched.get("lastname").getAsString(), "Nagargoje");
        Assert.assertEquals(fetched.get("totalprice").getAsInt(), 1500);

        String token = fetchAuthToken();
        Map<String, Object> updatePayload = Map.of(
                "firstname", "Pritish",
                "lastname", "Nagargoje",
                "totalprice", 2100,
                "depositpaid", false,
                "bookingdates", Map.of("checkin", "2026-12-28", "checkout", "2026-12-31"),
                "additionalneeds", "Late Checkout");

        APIResponse putRes = api.put("/booking/" + bookingId, RequestOptions.create()
                .setHeader("Cookie", "token=" + token)
                .setData(updatePayload));
        Assert.assertEquals(putRes.status(), 200);
        JsonObject updated = gson.fromJson(putRes.text(), JsonObject.class);
        Assert.assertEquals(updated.get("totalprice").getAsInt(), 2100);
        Assert.assertEquals(updated.get("additionalneeds").getAsString(), "Late Checkout");

        APIResponse deleteRes = api.delete("/booking/" + bookingId, RequestOptions.create()
                .setHeader("Cookie", "token=" + token));
        Assert.assertEquals(deleteRes.status(), 201);

        APIResponse getAfterDelete = api.get("/booking/" + bookingId);
        Assert.assertEquals(getAfterDelete.status(), 404);
    }
}
