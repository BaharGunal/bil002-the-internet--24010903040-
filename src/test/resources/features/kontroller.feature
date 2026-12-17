# language: tr
@kontroller @pozitif
Özellik: Dinamik kontrollerde kullanıcı seçimlerinin korunması
  Geçmiş:
    Diyelim ki dinamik kontrolleri açtım

  @K01
  Senaryo: Başlangıçta kapalı olan alan etkinleştirildikten sonra Türkçe metin kabul eder
    O zaman metin alanı düzenlemeye kapalı olmalı
    Eğer ki metin alanını etkinleştirip "Öğrenci görüşü" yazarsam
    O zaman metin alanında "Öğrenci görüşü" okunmalı

  @K02
  Senaryo: Düzenleme kapandığında yazılan not kaybolmaz
    Eğer ki metin alanını etkinleştirip "BIL 002" yazarsam
    Ve metin alanını tekrar kapatırsam
    O zaman metin alanı düzenlemeye kapalı olmalı
    Ve metin alanında "BIL 002" okunmalı

  @K03
  Senaryo: Kaldırılan kutunun önceki işareti yeni kutuya taşınmaz
    Eğer ki onay kutusunu işaretlersem
    Ve onay kutusunu kaldırırsam
    O zaman onay kutusu sayfada bulunmamalı
    Eğer ki onay kutusunu geri getirirsem
    O zaman yeni onay kutusu işaretsiz olmalı
