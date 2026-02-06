package com.example.hancer;

import android.os.Handler;
import android.os.Looper;
import java.util.List;

public class ScanManager {

    public interface ScanCallback {
        void onStatusChanged(SysConfigItem item, String status, int color, boolean showIcon);
        void onProgressChanged(int percent);
        void onScanFinished();
    }

    private List<SysConfigItem> deviceList;
    private NetworkService networkManager;
    private ScanCallback callback;
    private int currentIndex = 0;

    public ScanManager(List<SysConfigItem> deviceList, ScanCallback callback) {
        this.deviceList = deviceList;
        this.callback = callback;
        this.networkManager = new NetworkService();
    }

    public void startScan() {
        if (deviceList == null || deviceList.isEmpty()) return;

        currentIndex = 0;
        callback.onProgressChanged(0);

        for (SysConfigItem item : deviceList) {
            callback.onStatusChanged(item, "BEKLİYOR..", 0xFFFF5252, false);
        }

        scanNext();
    }

    private void scanNext() {
        if (currentIndex >= deviceList.size()) {
            callback.onProgressChanged(100);
            callback.onScanFinished();
            return;
        }

        SysConfigItem currentDevice = deviceList.get(currentIndex);

        callback.onStatusChanged(currentDevice, "DENETLENİYOR.", 0xFFFFC107, false);

        networkManager.pingAt(currentDevice.ip, isSuccess -> {
            if (isSuccess) {
                callback.onStatusChanged(currentDevice, "BAŞARILI", 0xFF4CAF50, true);
            } else {
                callback.onStatusChanged(currentDevice, "BAŞARISIZ", 0xFFFF0000, false);
            }

            int progress = (int) (((float)(currentIndex + 1) / deviceList.size()) * 100);
            callback.onProgressChanged(progress);

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                currentIndex++;
                scanNext();
            }, 800);
        });
    }
}