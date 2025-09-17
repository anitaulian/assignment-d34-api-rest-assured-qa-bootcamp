package body.sportCategory;

import org.json.JSONObject;

public class UpdateCategory {
    public JSONObject UpdateCategory(String name) {
        JSONObject body = new JSONObject();
        body.put("name", name);
        return body;
    }
}
