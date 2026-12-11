package com.example.myapplication

import com.example.myapplication.R
import android.graphics.Paint
import android.graphics.drawable.Icon
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.content.contentReceiver
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopSearchBar
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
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
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.benimFontum
import com.example.myapplication.ui.theme.benimStilim
import com.google.ai.client.generativeai.type.content
import kotlin.math.max
import kotlin.math.min

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme{
                NavigasyonKontrol()
            }
        }
    }
}
class OrtakVeriler : ViewModel()
{
    var kullaniciAdi by mutableStateOf("")
}

@Composable
fun NavigasyonKontrol(ortakVeriler : OrtakVeriler = viewModel())
{
    var sayfaGecisController = rememberNavController()
    NavHost(
        navController = sayfaGecisController,
        startDestination = "sayfa1"
    ) {
        composable("sayfa1")
        {
            Sayfa1(
                {
                    ortakVeriler.kullaniciAdi = it
                    sayfaGecisController.navigate("sayfa2")
                }
            )
        }
        composable("sayfa2")
        {
            Sayfa2(
                kullaniciAdi = ortakVeriler.kullaniciAdi,
                {
                    sayfaGecisController.popBackStack()
                })
        }
    }
}



@Composable
fun Sayfa1(IkinciSayfayaGit : (String) -> Unit)
{
    var kullaniciAdi by remember { mutableStateOf("") }
    var kullaniciParola by remember { mutableStateOf("") }
    var gizle by remember { mutableStateOf(false) }
    var renkDegis by remember { mutableStateOf(false) }
    var context = LocalContext.current
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(
                space = 12.dp
            )
        ) {
            TextField(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                value = kullaniciAdi,
                onValueChange = {
                    kullaniciAdi = it
                },
                label = {
                    Text(text = "Kullanıcı Adı")
                }
            )
            TextField(
                trailingIcon = {
                    IconButton(
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = RenkDegis(renkDegis)
                        ),
                        onClick = {
                            gizle = !gizle
                            renkDegis = !renkDegis
                        }) {
                        Icon(
                            painter = painterResource(R.drawable.visibility),
                            contentDescription = "Görünürlük İkonu"
                        )
                    }
                },
                visualTransformation = gorunurYap(gizle),
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                value = kullaniciParola,
                onValueChange = {
                    kullaniciParola = it
                },
                label = {
                    Text(text = "Parola")
                }
            )
            Button(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                onClick = {
                    if(kullaniciAdi == "admin" && kullaniciParola == "admin")
                    {
                        IkinciSayfayaGit(kullaniciAdi)
                    } else
                    {
                        Toast.makeText(
                            context,
                            "Kullanıcı adı veya parola yanlış",
                            Toast.LENGTH_LONG).show()
                    }
                }
            ) {
                Text(text = "Giriş Yap")
            }
        }
    }
}
fun RenkDegis(deger: Boolean) : Color
{
    if(deger == true)
    {
        return Color.Blue
    }else
    {
        return Color.Black
    }
}
fun gorunurYap(deger: Boolean) : VisualTransformation
{
    if(deger == true)
    {
        return VisualTransformation.None
    }else
    {
        return PasswordVisualTransformation()
    }
}
@Composable
fun Sayfa2(kullaniciAdi: String, geriDon : () -> Unit)
{
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                text = "Merhaba ${kullaniciAdi}")
            Button(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                onClick = {
                    geriDon()
                }
            ) {
                Text(text = "Geri Dön")
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true
)
fun Sayfa1Onizleme()
{
    NavigasyonKontrol()
}





