package com.example.hancer;

import android.os.Handler;
import android.os.Looper;
import java.net.InetAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NetworkService implements INetworkManager {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    public void pingAt(String ipAdresi, SonucListener listener) {
        executor.execute(() -> {
            boolean sonuc;
            try {
                InetAddress address = InetAddress.getByName(ipAdresi);
                sonuc = address.isReachable(2000);
            } catch (Exception e) {
                sonuc = false;
            }

            boolean finalSonuc = sonuc;
            handler.post(() -> {
                listener.onSonuc(finalSonuc);
            });
        });
    }
}