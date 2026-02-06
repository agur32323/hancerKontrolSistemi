package com.example.hancer;

public class EnglishLanguage implements IUiLanguage {
    public String getNetworkChecking() { return "Checking Network Connection..."; }
    public String getMotorWaiting() { return "Waiting for Motor Drivers..."; }
    public String getNetworkSuccess() { return "Hancer Connected (Online)"; }
    public String getNetworkError() { return "ERROR: No Network!"; }
    public String getMotorActive() { return "Motor Drivers: ACTIVE"; }
    public String getCameraWaiting() { return "Waiting for DVR Connection..."; }
    public String getCameraActive() { return "DVR System: ACTIVE"; }
    public String getCameraError() { return "ERROR: DVR Connection Failed!"; }
    public String getPtzWaiting() { return "Waiting for PTZ Control..."; }
    public String getPtzActive() { return "PTZ Control: ACTIVE"; }
    public String getPtzError() { return "ERROR: PTZ Not Responding!"; }
    public String getVcuWaiting() { return "Waiting for VCU Control..."; }
    public String getVcuActive() { return "VCU Control: ACTIVE"; }
    public String getVcuError() { return "ERROR: VCU Not Responding!"; }
    public String getMcuWaiting() { return "Waiting for MCU Control..."; }
    public String getMcuActive() { return "MCU Control: ACTIVE"; }
    public String getMcuError() { return "ERROR: MCU Not Responding!"; }
    public String getGpsWaiting() { return "Waiting for GPS Signal..."; }
    public String getGpsActive() { return "GPS System: ACTIVE"; }
    public String getGpsError() { return "ERROR: No GPS Signal!"; }
    public String getRpiWaiting() { return "Waiting for Raspberry Pi..."; }
    public String getRpiActive() { return "Raspberry Pi: ACTIVE"; }
    public String getRpiError() { return "ERROR: RPi Connection Failed!"; }
    public String getRfWaiting() { return "Waiting for RF Control..."; }
    public String getRfActive() { return "RF System: ACTIVE"; }
    public String getRfError() { return "ERROR: No RF Signal!"; }
    public String getLteWaiting() { return "Waiting for Vehicle LTE..."; }
    public String getLteActive() { return "Vehicle LTE: ACTIVE"; }
    public String getLteError() { return "ERROR: No LTE Modem Connection!"; }
    public String getScanButtonText() { return "RE-SCAN SYSTEM"; }
    public String getMotorError() { return "Motor Driver Error!"; }
}