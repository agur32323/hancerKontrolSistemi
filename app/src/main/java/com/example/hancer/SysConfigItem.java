package com.example.hancer;

import android.widget.ImageView;
import android.widget.TextView;

public class SysConfigItem {
    public String key;
    public String ip;
    public String comment;

    public TextView txtDurum;
    public ImageView imgIkon;

    public SysConfigItem(String key, String ip, String comment) {
        this.key = key;
        this.ip = ip;
        this.comment = comment;
    }

    public void setViews(TextView txtDurum, ImageView imgIkon) {
        this.txtDurum = txtDurum;
        this.imgIkon = imgIkon;
    }
}