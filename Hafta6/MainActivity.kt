package com.example.myapplication

import com.example.myapplication.R
import android.graphics.Paint
import android.graphics.drawable.Icon
import android.os.Bundle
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.colorspace.ColorModel
import androidx.compose.ui.graphics.colorspace.ColorSpace
import androidx.compose.ui.graphics.painter.Painter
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
        containerColor = Color.LightGray

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Merhaba")
        }
    }
}
@Composable
fun AnaSayfa2()
{
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Merhaba, bu bir örnek string verisidir ve özellikle birden çok satır içermesi sağlanmıştır.",
                modifier = Modifier.fillMaxWidth(),
                color = Color.Red,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 20.sp,
                    maxFontSize = 28.sp,
                    stepSize = 2.sp
                ),
                fontSize = 32.sp,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                // fontFamily = benimFontum,
                letterSpacing = 24.sp,
                textDecoration = TextDecoration.Underline,
                textAlign = TextAlign.Center,
                lineHeight = 36.sp,
                overflow = TextOverflow.Ellipsis,
                softWrap = false,
                minLines = 2,
                maxLines = 4,
                onTextLayout = {},
                // style = benimStilim
            )
        }
    }
}
@Composable
fun AnaSayfa3()
{
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .background(Color.Red)
                        .size(200.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Green)
                        .size(150.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Blue)
                        .size(100.dp)
                ) { }
            }
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .background(Color.Red)
                        .size(200.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Green)
                        .size(150.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Blue)
                        .size(100.dp)
                ) { }
            }
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(Color.Red)
                        .size(200.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Green)
                        .size(150.dp)
                ) { }
                Box(
                    modifier = Modifier
                        .background(Color.Blue)
                        .size(100.dp)
                ) { }
            }

        }
    }
}
@Composable
fun AnaSayfa4()
{
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .background(Color.Red)
                    .size(200.dp)
                    .weight(1f)
            ) { }
            Box(
                modifier = Modifier
                    .background(Color.Green)
                    .size(200.dp)
                    .weight(4f)
            ) { }
            Box(
                modifier = Modifier
                    .background(Color.Blue)
                    .size(200.dp)
                    .weight(9f)
            ) { }
        }
    }
}
@Composable
fun AnaSayfa5()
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
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "BİLECİK ŞEYH EDEBALİ\nÜNİVERSİTESİ",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                lineHeight = 30.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Ortak Giriş Sistemi",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                color = Color.LightGray
            )
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))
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
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = {Text("Kullanıcı Adı")}
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = {Text("Parola")}
            )
        }
    }
}
@Composable
@Preview(showBackground = true)
fun AnaSayfaOnizleme()
{
    // AnaSayfa1()
    // AnaSayfa2()
    // AnaSayfa3()
    // AnaSayfa4()
    AnaSayfa5()
}




