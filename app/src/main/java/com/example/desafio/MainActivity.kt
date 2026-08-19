package com.example.desafio

import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.desafio.ui.theme.DesafioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesafioTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Conteudo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



@Composable
fun Conteudo(modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxSize().padding(6.dp),
        Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Identificacao(R.drawable.ic_launcher_background, "Felipe", "Desafio")
        Contatos("+00 (00) 000 000", "@ffelipe",
            "felipe@gmail.com",
        )
    }
}

@Composable
fun Contatos(numero: String, midia: String, email: String) {
    Column(
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().fillMaxHeight(0.80f)
    )  {
        Column() {
            Item(R.drawable.ic_launcher_background,
                numero)
            Item(R.drawable.ic_launcher_background,
                midia)
            Item(R.drawable.ic_launcher_background,
                email)
        }
    }
}

@Composable
fun Item(icone: Int, mensagem: String, modifier: Modifier = Modifier) {
    val imagem = painterResource(icone)
    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center) {
        Image(
            painter = imagem,
            null,
            modifier = Modifier.size(20.dp)
        )
        Text(mensagem, modifier = Modifier.padding(6.dp),
            fontSize = 16.sp
        )
    }
}

@Composable
fun Identificacao(imagem: Int , nome: String, titulo: String) {
    val imagemPainter = painterResource(imagem)
    Column(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.75f),
        Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = imagemPainter,
            null,
            modifier = Modifier.padding(6.dp)
        )
        Text(nome, fontSize = 32.sp, modifier = Modifier)
        Text(titulo, fontWeight = FontWeight.Bold)
    }
}

@Preview
@Composable
fun ItemPreview() {
    DesafioTheme {
        Item(R.drawable.ic_launcher_background, "+00 (00) 000 000")
    }
}

@Preview
@Composable
fun ContatosPreview() {
    DesafioTheme {
        Contatos("+00 (00) 000 000", "@ffelipe", "felipe@gmail.com")
    }
}

@Preview(showBackground = true)
@Composable
fun ConteudoPreview() {
    DesafioTheme {
        Conteudo()
    }
}

// @Preview(showBackground = true)
@Composable
fun TextPreview() {
    DesafioTheme {
        Text("Android")
    }
}