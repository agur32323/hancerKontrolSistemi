package com.example.hancer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    DeviceManager deviceManager;
    UIManager uiManager;
    ScanManager scanManager;
    List<SysConfigItem> deviceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        uiManager = new UIManager(
                this,
                findViewById(R.id.dynamicContainer),
                findViewById(R.id.progressBar),
                findViewById(R.id.txtYuzde),
                findViewById(R.id.btnBaslat)
        );

        deviceManager = new DeviceManager(this);
        deviceList = deviceManager.getValidDeviceList();

        if (deviceList.isEmpty()) {
            uiManager.showToast("Cihaz bulunamadı!");
        } else {
            uiManager.drawDeviceList(deviceList);
        }

        findViewById(R.id.btnBaslat).setOnClickListener(v -> baslat());
    }

    private void baslat() {
        uiManager.setButtonState(false, "SİSTEM TARANIYOR...");

        scanManager = new ScanManager(deviceList, new ScanManager.ScanCallback() {
            @Override
            public void onStatusChanged(SysConfigItem item, String status, int color, boolean showIcon) {
                runOnUiThread(() ->
                        uiManager.updateItemStatus(item.txtDurum, item.imgIkon, status, color, showIcon)
                );
            }

            @Override
            public void onProgressChanged(int percent) {
                runOnUiThread(() -> uiManager.updateProgress(percent));
            }

            @Override
            public void onScanFinished() {
                runOnUiThread(() -> {
                    uiManager.showToast("Tarama Tamamlandı!");
                    uiManager.setButtonState(true, "SİSTEMİ YENİDEN TARA");
                });
            }
        });

        scanManager.startScan();
    }
}