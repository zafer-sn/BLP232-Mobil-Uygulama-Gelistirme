
// Kotlinde herbir class varsayılan olarak final anahtar sözcüğü ile işaretlidir!
// final bir classın kalıtım vermeye kapalı olduğu anlamına gelir!
interface IGPS
{
    var positionX: Double
    var positionY: Double
    fun findPosition()
}
open class Arac (var marka: String, var model: String, var KM: Double)
{
    // var positionX: Double - Hata
    // lateinit ile yalnizca referans tipli degiskenler kullanilabilir
    // val ile lateinit kullanilamaz!
    // lateinit ile tanimlanan degisken kullanilmadan once degeri mutlaka atanmalıdır!
    // lateinit var marka: String
    /* var marka: String = ""
    var model: String = ""
    var KM: Double = 0.0 */
    open fun menzilHesapla(yakitMiktari: Double, KMdeGidis: Double) : Double
    {
        return yakitMiktari * KMdeGidis
    }
}
class ElektrikliArac (marka: String, model: String, KM: Double) : Arac(marka, model, KM)
{
    var bataryaMiktari: Double = 0.0
    override fun menzilHesapla(yakitMiktari: Double, KMdeGidis: Double): Double {
        return this.bataryaMiktari * KMdeGidis
    }
}
class TonajliArac (marka: String, model: String, KM: Double) : Arac(marka, model, KM), IGPS
{
    override var positionX: Double = 25.4

    override var positionY: Double = 54.3

    override fun findPosition() {

    }

}
var arac1: Arac = Arac("Honda", "Civic", 50000.0)
arac1.menzilHesapla(32.3, 5.3)
var elektrikliArac1: ElektrikliArac = ElektrikliArac("TOGG", "T10X", 30000.0)
elektrikliArac1.menzilHesapla(25.5, 7.3)


class Musteri
{
    // Kotlin'de varsayilan erisim belirteci publictir
    private var bakiye: Double = 0.0
    fun getBakiye() : Double
    {
        return this.bakiye*2
    }
    fun setBakiye(gelenBakiye: Double)
    {
        this.bakiye = gelenBakiye * 2
    }
}

var musteri1: Musteri = Musteri()
musteri1.setBakiye(50000.0)
println(musteri1.getBakiye())


class Ogrenci
{
    var isim: String = ""
    var yas: Int = 0
    // Secondary(İkincil) constructor
    constructor(isim: String, yas: Int)
    {
        this.isim = isim
        this.yas = yas
        println("Ogrenci nesnesi olusturuldu!")
    }
}
var ogrenci1:Ogrenci = Ogrenci("Kubra", 20)
var ogrenci2:Ogrenci = Ogrenci("Gamze", 21)




// Primary(birincil) yapıcı metot
class Personel (var isim: String, var yas: Int)
{
    // init -> initialize -> başlatmak
    init {
        println("${this.isim} personeli, ${this.yas} yaşında oluşturuldu!")
    }
    var verilenDersler = mutableListOf<String>()
}
var personel1:Personel = Personel("Zafer", 32)
personel1.verilenDersler.add("Mobil")
personel1.verilenDersler.add("Programlama")
var personel2:Personel = Personel("Serkan", 45)
/*
class Personel
{
    public Personel()
    {
    }
}
 */


/* class Arac
{
    // property-field
    var marka: String = ""
    var model: String = ""
    var KM: Int = 0
    // metot (class içerisindeki fonksiyonlara metot adını veriyoruz)
    // void - Unit
    fun menzilHesapla(yakitMiktari: Double, kacKM: Double) : Double
    {
        this.marka = "Opel"
        return yakitMiktari * kacKM
    }

}
// Arac arac1 = new Arac();
var arac1: Arac = Arac()
var arac2: Arac = Arac()
arac1 = arac2
arac1.KM = 150000
println(arac2.KM)
var sayi1: Int = 11
var sayi2: Int = 22
sayi1=sayi2
sayi1 = 55
println(sayi2)
*/