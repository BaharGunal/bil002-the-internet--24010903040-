# language: tr
@form
Özellik: Kayıt öncesinde alanların tarayıcı tarafından doğrulanması
  Geçmiş:
    Diyelim ki kayıt formunu açtım

  @F01 @pozitif
  Senaryo taslağı: Yaş aralığının uç değerleri kabul edilir (<yas>)
    Eğer ki yaş alanına <yas> girersem
    O zaman yaş alanı geçerli olmalı

    Örnekler:
      | yas |
      | 18  |
      | 120 |

  @F02 @negatif
  Senaryo taslağı: Sınırın hemen dışındaki yaş reddedilir (<yas>)
    Eğer ki yaş alanına <yas> girersem
    O zaman yaş alanı geçersiz olmalı

    Örnekler:
      | yas |
      | 17  |
      | 121 |

  @F03 @pozitif
  Senaryo: İsteğe bağlı yaş bilgisi silinebilir
    Eğer ki yaş alanına 32 girersem
    Ve yazdığım yaşı silersem
    O zaman yaş alanı boş ve geçerli olmalı

  @F04 @negatif
  Senaryo: Hatalı e-posta düzeltildiğinde uyarı kalkar
    Eğer ki e-posta alanına "deneme.example.org" yazarsam
    O zaman e-posta alanı geçersiz olmalı
    Eğer ki e-posta alanına "deneme@example.org" yazarsam
    O zaman e-posta alanı geçerli olmalı
