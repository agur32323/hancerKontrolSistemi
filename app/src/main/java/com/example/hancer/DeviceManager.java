package com.example.hancer;

import android.content.Context;
import android.util.Patterns;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DeviceManager {
    private ConfigReader configReader;

    public DeviceManager(Context context) {
        this.configReader = new ConfigReader(context);
    }


    public List<SysConfigItem> getValidDeviceList() {
        List<SysConfigItem> temizListe = new ArrayList<>();
        Map<String, Object> tumVeriler = configReader.getSysConfiguration();

        for (Map.Entry<String, Object> entry : tumVeriler.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            String ip = null;
            String comment = "";

            if (value instanceof String) {
                ip = (String) value;
            } else if (value instanceof JSONObject) {
                JSONObject obj = (JSONObject) value;
                ip = obj.optString("ip");
                comment = obj.optString("comment");
            }

            if (ip != null && isValidIP(ip)) {
                temizListe.add(new SysConfigItem(key, ip, comment));
            }
        }
        return temizListe;
    }

    private boolean isValidIP(String ip) {
        return Patterns.IP_ADDRESS.matcher(ip).matches();
    }
}