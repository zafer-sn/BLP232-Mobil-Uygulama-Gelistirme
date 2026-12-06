package com.example.myapplication

import com.example.myapplication.R
import android.graphics.Paint
import android.graphics.drawable.Icon
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.colorspace.ColorModel
import androidx.compose.ui.graphics.colorspace.ColorSpace
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Bullet
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.benimFontum
import com.example.myapplication.ui.theme.benimStilim
import kotlin.math.max
import kotlin.math.min

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AnaSayfa1()
            }
        }
    }
}
@Composable
fun AnaSayfa1()
{
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.size(160.dp),
                painter = painterResource(R.drawable.bseu),
                contentDescription = "BŞEÜ Logosu"
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "BİLECİK ŞEYH EDEBALİ\nÜNİVERSİTESİ",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                lineHeight = 30.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Ortak Giriş Sistemi",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                color = Color.LightGray
            )
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = buildAnnotatedString {
                    withLink(
                        link = LinkAnnotation.Url("https://obs.bilecik.edu.tr")
                    ){
                        withStyle(
                            style = SpanStyle(
                                color = Color.LightGray,
                                fontStyle = FontStyle.Italic
                            )
                        ){
                            append("https://obs.bilecik.edu.tr")
                        }
                    }
                    append(
                        "adresinde oturum\naçıyorsunuz."
                    )
                },
                fontFamily = FontFamily.SansSerif,
                fontSize = 16.sp,
                textAlign = TextAlign.Left
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.person),
                        contentDescription = "Kişi İkonu"
                    )
                },
                shape = RoundedCornerShape(12.dp),
                value = "",
                onValueChange = {},
                placeholder = {
                    Text(text = "Kullanıcı Adı")
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.person),
                        contentDescription = "Kişi İkonu"
                    )
                },
                trailingIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.person),
                            contentDescription = "Görünebilirlik İkonu"
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
                value = "",
                onValueChange = {},
                placeholder = {
                    Text(text = "Parola")
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                modifier = Modifier.width(280.dp),
                text = buildAnnotatedString {

                    withLink(
                        link = LinkAnnotation.Url(
                            url = "https://giris.bilecik.edu.tr/reset-password"
                        )
                    ){
                        withStyle(
                            style = SpanStyle(
                                textDecoration = TextDecoration.None,
                                color = Color(0xFF1677FF)
                            )
                        ) {
                            append(text = "Parolanızı mı unuttunuz?")
                        }
                    }
                },
                textAlign = TextAlign.Right
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.width(280.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1677FF),
                    contentColor = Color.White
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.person),
                    contentDescription = "Giriş İkonu"
                )
                Text(text = "Giriş Yap")
            }
            Row(
                modifier = Modifier.width(280.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f)
                )
                Text(
                    modifier = Modifier.padding(12.dp),
                    text = "Ya Da"
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.width(280.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFA541C),
                    contentColor = Color.White
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.person),
                    contentDescription = "Giriş İkonu"
                )
                Text(text = "e-Devlet ile Giriş Yap")
            }

        }
    }
}
@Composable
fun AnaSayfa2()
{
    var sayi by remember { mutableStateOf(0) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            verticalArrangement = Arrangement.spacedBy(
                space = 20.dp,
                alignment = Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                modifier = Modifier.size(80.dp),
                onClick = {
                    sayi++
                }
            ) {
                Text(
                    text = "+",
                    fontSize = 48.sp
                )
            }
            Text(
                text = "${sayi}",
                fontSize = 48.sp
            )
            Button(
                modifier = Modifier.size(80.dp),
                onClick = {
                    sayi--
                }
            ) {
                Text(
                    text = "-",
                    fontSize = 48.sp
                )
            }
        }
    }
}
@Composable
fun AnaSayfa3()
{
    var kullaniciAdi by remember {mutableStateOf("")}
    var kullaniciParola by remember {mutableStateOf("")}
    var context = LocalContext.current
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            TextField(
                label = {Text(text = "Kullanici Adi")},
                value = kullaniciAdi,
                onValueChange = {
                    kullaniciAdi = it
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            TextField(
                visualTransformation = PasswordVisualTransformation(
                    mask = '*'
                ),
                label = {Text(text = "Parola")},
                value = kullaniciParola,
                onValueChange = {
                    kullaniciParola = it
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                modifier = Modifier.width(280.dp),
                onClick = {
                    if(kullaniciAdi == "admin" && kullaniciParola == "admin")
                    {
                        Toast.makeText(context, "Giriş Yap", Toast.LENGTH_LONG).show()
                    }
                }
            ) {
                Text(text = "Giriş Yap")
            }
        }
    }
}
@Composable
fun AnaSayfa4()
{
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(
                space = 24.dp,
                alignment = Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.clip(CircleShape),
                painter = painterResource(R.drawable.resim),
                contentDescription = "Zafer SERİN"
            )
            Text(
                text = "Zafer Serin",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp
            )
            Text(text = "Android Geliştirici")
            OutlinedTextField(
                shape = RoundedCornerShape(50.dp),
                leadingIcon = {
                    Icon(painter = painterResource(R.drawable.person),
                    contentDescription = "Mesaj İkonu"
                    )
                              },
                value = "",
                placeholder = {Text(text = "Mesajınızı yazın...")},
                onValueChange = {}
            )
            Button(
                modifier = Modifier.width(280.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                ),
                onClick = {}
            ) {
                Text(text = "Gönder")
            }
        }
    }
}
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true)
fun AnaSayfaOnizleme()
{
    AnaSayfa1()
    // AnaSayfa2()
    // AnaSayfa3()
    // AnaSayfa4()
}



