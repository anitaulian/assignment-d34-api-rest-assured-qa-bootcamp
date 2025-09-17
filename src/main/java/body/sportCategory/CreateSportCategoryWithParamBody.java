package body.sportCategory;

import org.json.JSONObject;

public class CreateCategory {
    public JSONObject CreateCategory(String name) {
        JSONObject body = new JSONObject();
        body.put("name", name);
        return body;
    }
}
