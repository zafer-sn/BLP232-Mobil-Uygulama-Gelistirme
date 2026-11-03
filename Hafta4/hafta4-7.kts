class Math
{
    // Statik yapıların tanımlanması için kullanılır
    companion object
    {
        var piSayisi: Double = 3.1415
        fun hesapla()
        {

        }
    }
}
Math.piSayisi
Math.hesapla()



open class Personel
{
    var ad: String = ""
    var soyad: String = ""
    var yas: Int = 0
    var boy: Double = 0.0
    var kilo: Double = 0.0
    fun Maas()
    {

    }
}

class Insan
{

}
// Birden fazla classtan kalıtım alınamaz!
class AkademikPersonel : Personel(), Insan()
{
    var verdigiDersler = mutableListOf<String>()
}

class IdariPersonel : Personel()
{
    fun OgrenciBelgesi()
    {

    }
}
var p1: Personel = Personel()
var ap1:AkademikPersonel = AkademikPersonel()
var ap2: Personel= AkademikPersonel() // Polymorphism
var ip1: IdariPersonel = IdariPersonel()
