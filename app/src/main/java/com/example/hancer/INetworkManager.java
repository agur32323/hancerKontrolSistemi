package com.example.hancer;

public interface INetworkManager {
    void pingAt(String ipAdresi, SonucListener listener);

    interface SonucListener {
        void onSonuc(boolean basarili);
    }
}