package com.example.hancer;

import android.content.Context;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ConfigReader {
    private JSONObject jsonObject;
    public ConfigReader(Context context) {
        try {
            InputStream is = context.getAssets().open("config.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            String jsonString = new String(buffer, StandardCharsets.UTF_8);
            jsonObject = new JSONObject(jsonString);
        } catch (Exception e) {
            e.printStackTrace();
            jsonObject = new JSONObject();
        }
    }
    public Map<String, Object> getSysConfiguration() {
        Map<String, Object> allData = new HashMap<>();
        Iterator<String> keys = jsonObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            try {
                allData.put(key, jsonObject.get(key));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return allData;
    }
}
