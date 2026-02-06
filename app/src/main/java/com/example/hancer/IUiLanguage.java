package com.example.hancer;

public interface IUiLanguage {
    String getNetworkChecking();
    String getMotorWaiting();
    String getCameraWaiting();
    String getPtzWaiting();

    String getNetworkSuccess();
    String getNetworkError();
    String getMotorActive();
    String getCameraActive();
    String getPtzActive();

    String getCameraError();
    String getPtzError();
    String getVcuWaiting();
    String getVcuActive();
    String getVcuError();
    String getMcuWaiting();
    String getMcuActive();
    String getMcuError();
    String getGpsWaiting();
    String getGpsActive();
    String getGpsError();
    String getRpiWaiting();
    String getRpiActive();
    String getRpiError();
    String getRfWaiting();
    String getRfActive();
    String getRfError();
    String getLteWaiting();
    String getLteActive();
    String getLteError();
    String getScanButtonText();
    String getMotorError();


}