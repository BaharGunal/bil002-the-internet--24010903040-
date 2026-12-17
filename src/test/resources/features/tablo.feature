# language: tr
@tablo @pozitif
Özellik: Borç tablosunda sıralama ve kayıt bütünlüğü
  Geçmiş:
    Diyelim ki borç tablosunu açtım

  @T01
  Senaryo: En düşük borçlar başa alınır
    Eğer ki borçları küçükten büyüğe sıralarsam
    O zaman tutarlar sayısal olarak artan sırada olmalı
    Ve her kişinin borcu ve iletişim bilgileri korunmalı

  @T02
  Senaryo: Sıralama yönü değiştiğinde en yüksek borç başa alınır
    Eğer ki borçları büyükten küçüğe sıralarsam
    O zaman tutarlar sayısal olarak azalan sırada olmalı
    Ve her kişinin borcu ve iletişim bilgileri korunmalı

  @T03
  Senaryo: Alfabetik sıralamada aynı tutarı borçlanan kişiler ayrı kalır
    Eğer ki kayıtları soyadına göre sıralarsam
    O zaman soyadları alfabetik sırada olmalı
    Ve her kişinin borcu ve iletişim bilgileri korunmalı
