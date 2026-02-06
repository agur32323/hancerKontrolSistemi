package com.example.hancer;

public class TurkishLanguage implements IUiLanguage {
    public String getNetworkChecking() { return "Ağ Bağlantısı Kontrol Ediliyor..."; }
    public String getMotorWaiting() { return "Motor Sürücüleri Bekleniyor..."; }
    public String getCameraWaiting() { return "DVR Bağlantısı Bekleniyor..."; }
    public String getNetworkSuccess() { return "Hançer Ağa Bağlı (Online)"; }
    public String getNetworkError() { return "HATA: Ağ Bağlantısı Yok!"; }
    public String getMotorActive() { return "Motor Sürücüleri: AKTİF"; }
    public String getCameraActive() { return "DVR Sistemi: AKTİF"; }
    public String getCameraError() { return "HATA: DVR'a Ulaşılamadı! (IP: .40)"; }
    public String getPtzWaiting() { return "PTZ Kontrol Bekleniyor..."; }
    public String getPtzActive() { return "PTZ Kontrol: AKTİF"; }
    public String getPtzError() { return "HATA: PTZ Yanıt Vermiyor (IP: .20)"; }
    public String getVcuWaiting() { return "VCU Kontrol Bekleniyor..."; }
    public String getVcuActive() { return "VCU Kontrol: AKTİF"; }
    public String getVcuError() { return "HATA: VCU Yanıt Vermiyor (IP: .30)"; }
    public String getMcuWaiting() { return "MCU Kontrol Bekleniyor..."; }
    public String getMcuActive() { return "MCU Kontrol: AKTİF"; }
    public String getMcuError() { return "HATA: MCU Yanıt Vermiyor (IP: .20)"; }
    public String getGpsWaiting() { return "GPS Sinyali Bekleniyor..."; }
    public String getGpsActive() { return "GPS Sistemi: AKTİF"; }
    public String getGpsError() { return "HATA: GPS Verisi Yok (IP: .60)"; }
    public String getRpiWaiting() { return "Raspberry Pi Bekleniyor..."; }
    public String getRpiActive() { return "Raspberry Pi: AKTİF"; }
    public String getRpiError() { return "HATA: RPi Bağlantısı Yok (IP: .60)"; }
    public String getRfWaiting() { return "RF Kontroller Bekleniyor..."; }
    public String getRfActive() { return "RF Sistemi: AKTİF"; }
    public String getRfError() { return "HATA: RF Sinyali Yok (IP: .80)"; }
    public String getLteWaiting() { return "Vehicle LTE Bekleniyor..."; }
    public String getLteActive() { return "Vehicle LTE: AKTİF"; }
    public String getLteError() { return "HATA: LTE Modemi Yok (IP: .1)"; }
    public String getScanButtonText() { return "SİSTEMİ YENİDEN TARA"; }
    public String getMotorError() { return "Motor Sürücü Hatası!"; }

}
