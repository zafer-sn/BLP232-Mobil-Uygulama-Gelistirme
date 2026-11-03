fun topla(fonksiyon1: (sayi3: Int) -> Double, sayi1: Int, sayi2: Int)
{
    fonksiyon1(15)
}
topla({ deger ->
    deger.toDouble()
}, 11,22)


fun cikar(sayi1: Int = 50, sayi2: Int = 100, fonksiyon2: () -> Unit)
{

}
cikar {

}