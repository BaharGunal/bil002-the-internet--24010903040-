# The Internet web arayüzü testleri — BIL 002 Yazılım Doğrulama ve Sınama Dönem Projesi (Kısım 2)

Kısım 2 için [The Internet](https://the-internet.herokuapp.com/) seçildi. Deneme sayfalarında gerçek hesap açmadan form kuralları, gecikmeli değişiklikler ve kayıt bütünlüğü sınanabiliyor. Senaryolar Chrome'da sırayla çalışır. Normal testlerde her vaka yeni tarayıcı oturumuyla başlar.

## Çalıştırma

JDK 17, Maven ve Google Chrome kurulu olmalıdır. `java -version` ve `mvn -version` ile Java sürümünü doğrulayın. İnternet bağlantısı gerekir. İlk çalıştırmada Maven bağımlılıkları, Selenium Manager ise uygun ChromeDriver sürümünü indirir.

`pom.xml` dosyasının bulunduğu dizinde tüm testleri çalıştırın.

```shell
mvn test
```

Varsayılan ayarda tarayıcı penceresi görünmez. Her vaka için ayrı bir Chrome penceresi açmak veya etiketle filtrelemek için aşağıdaki komutlardan birini kullanın.

```shell
mvn test -Dheadless=false
mvn test "-Dcucumber.filter.tags=@form"
mvn test "-Dcucumber.filter.tags=@K03" -Dheadless=false
```

## Tek pencerede sunum

Windows'ta [Sunum.cmd](Sunum.cmd) dosyasına çift tıklayın. K03 onay kutusunun kaldırılıp geri getirilmesini, Y02 gecikmeli mesajı gösterir. Aynı kısa sunumu terminalden başlatmak için şu komutu çalıştırın.

```shell
mvn test -Psunum "-Dcucumber.filter.tags=@K03 or @Y02"
```

Tüm vakaları sunmak için `mvn test -Psunum` kullanın. Alt panel her başarılı adımı 3,5 saniye gösterir. **Duraklat** otomatik geçişi durdurur. **İlerle** sıradaki adıma geçer. Duraklatılmışken **Otomatik oynat** ile devam edebilirsiniz. Dört dakika işlem yapılmazsa otomatik geçiş yeniden başlar. Son adımın ardından Chrome kapanır.

Sunum profili tek Chrome oturumu kullanır. Her yeni senaryodan önce çerezler ve sitenin yerel ve oturum depoları temizlenir. Panel yalnızca adımlar arasında gösterilir. Sunum sonuçları `target/sunum/` altındadır. Teslim için tam izolasyonla çalışan `mvn test` sonuçlarını kullanın.

## Test kapsamı

| Dosya ve etiket | Kimlikler | Tanım | Vaka | Beklenen davranış |
|---|---|---:|---:|---|
| [form.feature](src/test/resources/features/form.feature) · `@form` | F01–F04 | 4 | 6 | 18 ve 120 kabul edilir, 17 ve 121 reddedilir. Yaş boş bırakılabilir. Hatalı e-posta düzeltilebilir. |
| [kontroller.feature](src/test/resources/features/kontroller.feature) · `@kontroller` | K01–K03 | 3 | 3 | Metin korunur, geri eklenen kutu işaretsizdir. |
| [tablo.feature](src/test/resources/features/tablo.feature) · `@tablo` | T01–T03 | 3 | 3 | Tutar ve soyadı sıralaması kayıtları bozmaz. |
| [yukleme.feature](src/test/resources/features/yukleme.feature) · `@yukleme` | Y01–Y02 | 2 | 2 | Gizli veya sonradan eklenen sonuç görünür. |

İki senaryo taslağının her biri iki örnekle çalışır. Böylece 12 senaryo tanımından 14 vaka üretilir. `@negatif` etiketi F02 ve F04'ü seçer. Geçersiz girdinin doğru reddedilmesi başarılı bir testtir. Form gönderilmez, kişisel veri kullanılmaz.

## Kod ve çıktılar

- [Sayfa sınıfları](src/test/java/bil002/pages) öğeleri bulur ve `WebDriverWait` ile hazır olmalarını bekler.
- [Adım tanımları](src/test/java/bil002/stepdefs) sayfa metotlarını çağırır ve JUnit doğrulamalarını yapar. PicoContainer, aynı senaryonun adımlarına aynı `Browser` örneğini sağlar.
- [Koşucu](src/test/java/bil002/runner/CucumberTestRunner.java) Türkçe Gherkin dosyalarını JUnit Platform üzerinden bulur.
- Her çalıştırmada `target/cucumber.html`, `target/cucumber.json` ve `target/surefire-reports/` yenilenir. Başarısız senaryonun ekran görüntüsü tarayıcı açıksa rapora ve `target/screenshots/` altına kaydedilir.
- [GitHub Actions](.github/workflows/ui.yml) ana dala gönderimde, çekme isteğinde ve elle başlatıldığında testleri çalıştırır. Çıktıları `the-internet-raporlari` adıyla saklar.

[Kaydedilen Cucumber raporunu](docs/cucumber.html) yerel diskte bir tarayıcıyla açabilirsiniz. Senaryo tablosu, sayfa sınıfları, bekleme stratejisi ve çalıştırma sonucu dönem projesi raporunun [Kısım 2 bölümünde](https://github.com/BaharGunal/bil002-bankaccount--24010903040-/blob/main/docs/RAPOR.md#kisim-2--selenium--cucumber-web-otomasyonu) yer alır.
