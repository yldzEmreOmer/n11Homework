# Odeme Sistemi - SOLID Prensipleri İle Yeni Odeme Yontemi Entegrasyonu

Bu proje, mevcut bir ödeme sistemine yeni ödeme yöntemlerinin SOLID prensiplerine uygun olarak nasıl eklenebileceğini gösteren bir ödev çalışmasıdır.

## Projenin Amacı
Sistem üzerinde başlangıçta çalışan bir ödeme yöntemi bulunduğunu varsayarak, mevcut kod yapısını bozmadan yeni ödeme yöntemleri eklendi. Burada temel odak noktası sorumlulukların ayrılması, kodun sürdürülebilir olması ve yeni özellik eklenirken mevcut sınıfların değiştirilmek zorunda kalmamasıdır.

## Eklenen Odeme Yontemleri
- Kredi Kartı (Örnek olarak varsayılan yöntem)
- PayPal (Yeni eklendi)
- Apple Pay (Yeni eklendi)

## Uygulanan SOLID Prensipleri

### 1- Single Responsibility Principle (Tek Sorumluluk)
Projeyi modüler tutmak için sorumlulukları parçalara böldüm:
- Her ödeme yöntemi sınıfı (CreditCardPayment, PayPalPayment vb.) sadece kendi ödeme kurgusunu işler.
- Veri doğrulama işlerini PaymentValidator arayüzünü uygulayan doğrulayıcı sınıflara ayırdım.
- Loglama işlemleri ConsoleTransactionLogger ve TransactionLogger üzerinden yürütülüyor.
- Ana akışı PaymentService sınıfı yönetiyor.

### 2- Open/Closed Principle (Acik/Kapali)
Projedeki en temel tasarım yaklaşımım buydu. Sistemi yeni ödeme yöntemleri eklemeye açık, ancak mevcut sınıfları değiştirmeye kapalı olacak şekilde tasarladım.
Örneğin yeni bir ödeme yöntemi eklemek istediğimizde PaymentService sınıfına bir if/else veya switch-case bloğu eklemiyoruz. Sadece PaymentMethod arayüzünü uygulayan yeni bir sınıf (örn. BitcoinPayment) yaratıp bunu PaymentService içine kaydediyoruz (register). 

### 3- Liskov Substitution Principle (Liskov Yerine Gecme)
PaymentMethod arayüzünden türeyen tüm ödeme yöntemleri, PaymentService içerisinde birbiri yerine hiçbir sorun olmadan, beklemediğimiz bir davranış sergilemeden kullanılabiliyor.

### 4- Interface Segregation Principle (Arayuz Ayrimi)
Arayüzleri olabildiğince kendi amacına odaklı tuttum. PaymentMethod, PaymentValidator ve TransactionLogger farklı ihtiyaçlar için ayrı ayrı tasarlandı. Böylece bir ödeme yöntemi kullanmayacağı fazladan metotlara gereksiz yere bağımlı bırakılmadı.

### 5- Dependency Inversion Principle (Bagimliligin Ters Cevrilmesi)
PaymentService doğrudan CreditCardPayment gibi somut sınıflara bağımlı değil. Tam tersine PaymentMethod adındaki soyutlamaya (interface) bağımlı çalışıyor. Validator ve logger sınıflarını da constructor üzerinden parametre olarak (dependency injection mantığıyla) gönderdim.

## Tasarim Yaklasimi ve Aldigim Kararlar

PaymentService sınıfında if-else veya switch-case kullanmak yerine Strategy Pattern yaklaşımını tercih ettim. Ödeme yöntemlerini sistem çalışırken dinamik olarak bir Map içerisinde tutuyorum. Böylece dışarıdan sisteme yeni ödeme seçenekleri kaydedildiğinde, PaymentService gelen isteğin tipine bakarak Map üzerinden doğru ödeme yöntemini bulup çağırabiliyor.

PaymentRequest verisini taşırken ödeme yöntemine özel ek bilgileri (kart numarası, paypal mail adresi vs.) tutmak için yine Map yapısı kullandım. Bunu yapmasaydım her yeni ödeme yönteminin özel girdisi için PaymentRequest sınıfına yeni property'ler eklemem gerekecekti. Bu da sınıfı değişime zorlayacağından OCP prensibini kıracaktı.

İşlemlerin sonuçlarını ve loglarını taşıyan PaymentResult nesnesini de değiştirilemez (immutable) olacak şekilde tasarladım. Set metotları yerine sadece oluşturulma aşamasında verisini aldığı için daha tutarlı ve güvenli bir nesne akışı sağlanmış oldu.
