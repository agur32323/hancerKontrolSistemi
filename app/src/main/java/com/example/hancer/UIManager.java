package com.example.hancer;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class UIManager {
    private Context context;
    private LinearLayout container;
    private ProgressBar progressBar;
    private TextView txtYuzde;
    private Button btnBaslat;

    public UIManager(Context context, LinearLayout container, ProgressBar progressBar, TextView txtYuzde, Button btnBaslat) {
        this.context = context;
        this.container = container;
        this.progressBar = progressBar;
        this.txtYuzde = txtYuzde;
        this.btnBaslat = btnBaslat;
    }

    public void drawDeviceList(List<SysConfigItem> deviceList) {
        container.removeAllViews();

        for (SysConfigItem item : deviceList) {
            View row = LayoutInflater.from(context).inflate(R.layout.item_cihaz, container, false);

            TextView txtIp = row.findViewById(R.id.txtCihazIp);
            TextView txtIsim = row.findViewById(R.id.txtCihazIsim);
            TextView txtComment = row.findViewById(R.id.txtCihazComment);
            TextView txtDurum = row.findViewById(R.id.txtDurum);
            ImageView imgIkon = row.findViewById(R.id.imgDurumIkon);

            txtIp.setText(item.ip);
            txtIsim.setText(item.key);

            if (item.comment != null && !item.comment.isEmpty()) {
                txtComment.setText(item.comment);
                txtComment.setVisibility(View.VISIBLE);
            } else {
                txtComment.setVisibility(View.GONE);
            }

            updateItemStatus(txtDurum, imgIkon, "BEKLİYOR..", 0xFFFF5252, false);

            item.setViews(txtDurum, imgIkon);

            container.addView(row);
        }
    }

    public void updateItemStatus(TextView txt, ImageView img, String status, int color, boolean showIcon) {
        if (txt != null) {
            txt.setText(status);
            txt.setTextColor(color);
        }
        if (img != null) {
            img.setVisibility(showIcon ? View.VISIBLE : View.GONE);
        }
    }

    public void updateProgress(int percent) {
        ObjectAnimator animation = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), percent);
        animation.setDuration(300);
        animation.setInterpolator(new DecelerateInterpolator());
        animation.start();
        txtYuzde.setText("%" + percent);
    }

    public void setButtonState(boolean isEnabled, String text) {
        btnBaslat.setEnabled(isEnabled);
        btnBaslat.setText(text);
    }

    public void showToast(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}