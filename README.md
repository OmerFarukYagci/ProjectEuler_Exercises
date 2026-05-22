# Project Euler Java Çözümleri

Bu proje, [Project Euler](https://projecteuler.net/) platformunda yer alan matematiksel ve algoritmik problemleri Java programlama dili kullanarak çözmeyi amaçlamaktadır. Projede temel programlama mantığından, Java'nın güçlü özellikleri olan `Stream API`, `BigInteger` ve dosya okuma/yazma işlemlerine kadar birçok farklı yaklaşım kullanılmıştır. Her bir problem (`p_...`) kendi klasöründe bağımsız bir Java sınıfı olarak yer almaktadır.

Aşağıda çözülen her bir problemin amacı ve uygulanan çözüm yöntemi detaylandırılmıştır:

## p1_multiples3_5

**Amacı:** 1000'in altındaki sayılardan 3'ün veya 5'in katı olan doğal sayıların toplamını bulmak.

**Çözüm Yöntemi:** Klasik bir `while` döngüsü kullanılarak 0'dan 1000'e kadar (1000 hariç) olan sayılar tek tek taranmaktadır. Döngü içerisinde `(i % 3 == 0) || (i % 5 == 0)` koşulu ile modüler aritmetik kullanılarak sayının 3'e veya 5'e tam bölünüp bölünmediği kontrol edilmektedir. Şartı sağlayan sayılar bir `result` değişkeni üzerinde toplanarak ekrana yazdırılır.

## p4_palindrome

**Amacı:** Üç basamaklı iki sayının çarpımından elde edilebilecek en büyük palindrom (tersten ve düzden okunuşu aynı olan) sayıyı bulmak.

**Çözüm Yöntemi:** 999'dan başlayarak aşağı doğru inen iç içe iki `while` döngüsü ile olası tüm 3 basamaklı sayı çiftleri çarpılır. Palindrom kontrolü yapmak için sayıyı metne (String'e) çevirmek yerine tamamen matematiksel bir yaklaşım tercih edilmiştir. Çıkan çarpım sonucunun basamak sayısı `basamak_sayisi` fonksiyonu ile bulunur. Ardından `10`'un kuvvetleri ile (sağdan ve soldan basamak seçiciler oluşturularak) sayının ilk ve son rakamları sırayla kıyaslanır. Karşılaştırma eşit çıkmaya devam ettikçe ilerlenir. Tüm basamakları eşleşen sayılar palindrom kabul edilir ve bulunan en büyük değer `sonuc` değişkeninde saklanır.

## p7_10001stprime

**Amacı:** 10001. asal sayıyı (sadece 1'e ve kendisine bölünen sayıyı) bulmak.

**Çözüm Yöntemi:** Sayılar 2'den başlatılarak sonsuz bir şekilde `while` döngüsü ile kontrol edilmeye başlanır. Bir sayının (örneğin `i`'nin) asal olup olmadığını sınamak için, `temp` değişkeni 2'den başlayarak `i - 1`'e kadar tüm değerleri alır ve `i`'nin bu `temp` değerlerine bölünüp bölünmediğine bakılır. Eğer tam bölünürse sayı asal değildir (`asal = false`) ve içteki döngüden hemen çıkılır. Asal olduğu tespit edilen her sayı için `toplam_asal_sayi` sayacı 1 artırılır. Bu sayaç 10001 olduğunda işlem son bulur ve o anki asal sayı ekrana yazdırılır.

## p8_largest_pro

**Amacı:** 1000 basamaklı devasa bir sayı içerisindeki ardışık 13 rakamın çarpımından elde edilen en büyük değeri bulmak.

**Çözüm Yöntemi:** Problemdeki büyük sayı, parçalanmaması için metin (`String`) olarak tanımlanmıştır. Çözüm, Java 8 Stream API kullanılarak son derece modern bir yaklaşımla ele alınmıştır. `IntStream.rangeClosed` kullanılarak sayının uzunluğu boyunca (`length() - 13`) kayan bir pencere (sliding window) oluşturulur. Her adımda `substring` ile 13 karakterlik metin parçası alınır. Bu karakterler `Character::getNumericValue` ile rakamlara, ardından `BigInteger` nesnelerine çevrilip kendi aralarında çarpılır (`reduce(BigInteger.ONE, BigInteger::multiply)`). Tüm bu çarpım sonuçları içerisinden `max(BigInteger::compareTo)` ile en büyük olanı seçilir.

## p13_large_sum

**Amacı:** Her biri 50 basamaklı olan 100 adet dev sayının toplamının ilk 10 basamağını bulmak.

**Çözüm Yöntemi:** 50 basamaklı sayılar, Java'daki temel veri tiplerine (long, int vb.) sığmayacağı için bir `String` dizisi (array) içinde tutulmuştur. Çözüm için `Arrays.stream()` ile bu dizinin üzerinden geçilmiş ve `map(BigInteger::new)` ile dizideki her bir metinsel sayı bir `BigInteger` nesnesine çevrilmiştir. Ardından `reduce(BigInteger.ZERO, BigInteger::add)` fonksiyonuyla bu sayılar toplanmıştır. En son, oluşan çok basamaklı toplam değer tekrar metne çevrilip `.substring(0, 10)` ile ilk 10 rakamı kesilerek alınmıştır.

## p16_powerd_sum

**Amacı:** $2^{1000}$ işleminin sonucunda ortaya çıkan sayının rakamları toplamını bulmak.

**Çözüm Yöntemi:** Üslü işlemin sonucu devasa bir sayı olacağı için hesaplama `BigInteger.TWO.pow(1000)` kullanılarak yapılmıştır. Sonucu bulduktan sonra sayının rakamlarını toplamak için yine `Stream API` kullanılmıştır. Elde edilen `BigInteger`, bir String nesnesine dönüştürülüp `.chars()` metoduyla karakter (ASCII) akışına çevrilmiştir. Her karakterin gerçek rakam değeri `Character::getNumericValue` ile alınıp, son olarak `.sum()` işlemi ile bu rakamların toplamı hesaplanmıştır.

## p20_factorial_ds

**Amacı:** $100!$ (100 faktöriyel) işleminin sonucunda ortaya çıkan sayının rakamları toplamını bulmak.

**Çözüm Yöntemi:** $100!$ çok büyük bir sayı olduğundan dolayı, önceki problemlerdeki gibi `BigInteger` sınıfına ihtiyaç duyulmuştur. `IntStream.rangeClosed(1, 100)` ile 1'den 100'e kadar olan sayılar bir akış (stream) içine alınıp `BigInteger` nesnesine map'lenmiş ve `reduce(BigInteger.ONE, BigInteger::multiply)` yardımıyla birbiri ardına çarpılarak faktöriyeli hesaplanmıştır. Elde edilen sonucun rakamları toplamı ise p16 ile aynı mantıkta, sayıyı metne çevirip stream (`.chars()`) üzerinden parçalayarak toplanmıştır.

## p21_amicable_n

**Amacı:** 10000'in altındaki tüm "bağdaşık (amicable)" sayıların toplamını bulmak (Bağdaşık sayılar, birbirlerinin kendi hariç pozitif bölenlerinin toplamına eşit olan sayılardır, örn: 220 ve 284).

**Çözüm Yöntemi:** Öncelikle bir sayının "kendi hariç bölenlerinin toplamını" bulan özel bir metot (`getSumOfProperDivisors`) yazılmıştır. Döngüyü optimize etmek için sayının kareköküne kadar (`Math.sqrt(n)`) olan bölenler taranmaktadır. Bir bölen bulunduğunda karşılığı olan bölüm de (örn. 36 için 2'yi bulunca 18'i de) hesaplanıp aynı anda sonuca dahil edilir. Karekök değerinin iki kere toplanmasını önlemek için bir kontrol (`i == otherValue`) eklenmiştir. `main` metodu içinde ise `IntStream.range(1, 10000)` ile tüm sayılar taranmış, `getSumOfProperDivisors(a) == b` ve `getSumOfProperDivisors(b) == a` eşleşmesini sağlayan (fakat kendisine eşit olmayan: `a != b`) bağdaşık sayılar filtrelenerek toplanmıştır.

## p22_names_scr

**Amacı:** Bir dosyada verilen İngilizce isimleri alfabetik olarak sıraladıktan sonra, her ismin harflerinin alfabetik değerlerinin toplamı ile o ismin listedeki sırasını (indeksini) çarparak oluşan skorların genel toplamını bulmak.

**Çözüm Yöntemi:** Problemin girdisi olan isimler dosyası `Files.readAllBytes` metodu ile sistemden okunarak tek bir String parçası haline getirilmiştir. `.split(",")` kullanılarak kelimeler ayrılmış, `replace` ile etraflarındaki tırnak (" ") işaretlerinden arındırılmış ve `Stream API` yardımı ile alfabetik olarak sıralanıp (`sorted()`) bir Listeye dönüştürülmüştür. Daha sonra, listenin uzunluğu kadar süren bir `IntStream` döngüsü başlatılmıştır. Her bir ismin karakterleri gezilerek `c - 'A' + 1` matematik formülü yardımıyla (ASCII değerlerinden faydalanarak) harflerin puanları toplanır. Son adımda bulunan ismin kelime puanı, listenin içerisindeki sıra numarası ile çarpılıp toplam puana (`totalScore`) aktarılmıştır.