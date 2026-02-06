Projeyi Kendi Uygulamanıza Entegre Etme

Bu projeyi kendi Android uygulamanıza entegre etmek için repository’i klonlayın veya ZIP olarak indirin ve
config.json dosyasını uygulamanızın assets klasörüne ekleyin. 
ConfigReader sınıfı, konfigürasyon dosyasını tamamen tarayarak IP formatına uyan değerleri otomatik olarak algılar.
DeviceManager, bu verileri işleyerek geçerli cihaz listesini oluşturur ve MainActivity üzerinden UIManager ile
dinamik olarak arayüzde gösterir. Tarama işlemi ScanManager tarafından yönetilir;
her cihazın durumu adım adım güncellenir ve ilerleme yüzdesi otomatik hesaplanır.
Kendi projenize uyarlamak için yalnızca config.json içeriğini düzenlemeniz ve gerekirse NetworkService içindeki 
ping mekanizmasını değiştirmeniz yeterlidir; tarama, durum yönetimi ve UI akışı doğrudan yeniden kullanılabilir.