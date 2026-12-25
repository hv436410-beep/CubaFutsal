package com.cubafutsal.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val Panel = Color(0xFF1B2738)
private val Gold = Color(0xFFE2B84B)
private val Red = Color(0xFFD83A43)
private val Green = Color(0xFF24845C)
private val Muted = Color(0xFF9AA8BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CubaFutsalApp() }
    }
}

data class Tournament(val name: String, val place: String, val status: String, val code: String)

@Composable
fun CubaFutsalApp() {
    var selected by remember { mutableStateOf("Inicio") }
    var search by remember { mutableStateOf("") }
    val tournaments = listOf(
        Tournament("Torneo de Regla", "Regla · La Habana", "En curso", "CF-REG-2027"),
        Tournament("Copa Municipal", "La Habana", "Inscripciones", "CF-COP-014"),
        Tournament("Liga de Barrio", "Cuba", "En curso", "CF-LIG-022")
    )
    val filtered = tournaments.filter { it.name.contains(search, true) || it.code.contains(search, true) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Gold, secondary = Red, background = Navy, surface = Panel,
        onPrimary = Navy, onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Gold) {
                    val tabs = listOf("Inicio", "Buscar", "En vivo", "Cuenta")
                    val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.SportsSoccer, Icons.Default.Person)
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = { Icon(icons[index], contentDescription = tab) },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Gold, selectedTextColor = Gold,
                                indicatorColor = Navy, unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                "Buscar" -> SearchScreen(search, { search = it }, filtered, Modifier.padding(padding))
                "En vivo" -> SimpleScreen("Partidos en vivo", "Aquí aparecerán los encuentros con marcador actualizado.", Modifier.padding(padding))
                "Cuenta" -> SimpleScreen("Tu cuenta", "Accede como aficionado u organizador. El acceso de administración estará protegido.", Modifier.padding(padding))
                else -> HomeScreen(
                    onSearch = { selected = "Buscar" },
                    onOrganizer = { selected = "Cuenta" },
                    tournaments = tournaments,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
fun HomeScreen(onSearch: () -> Unit, onOrganizer: () -> Unit, tournaments: List<Tournament>, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        item {
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(46.dp).background(Gold, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.SportsSoccer, contentDescription = null, tint = Navy, modifier = Modifier.size(29.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("CUBAFUTSAL", fontSize = 23.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.2.sp)
                    Text("GESTIÓN DE TORNEOS", fontSize = 10.sp, color = Gold, letterSpacing = 2.sp)
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onOrganizer) { Icon(Icons.Default.AccountCircle, null, tint = Gold) }
            }
            Spacer(Modifier.height(24.dp))
            Text("EL FUTSAL SE VIVE AQUÍ", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Text("Encuentra tu torneo.", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Bold)
            Text("Calendarios, resultados y estadísticas en un solo lugar.", color = Muted, fontSize = 14.sp)
            Spacer(Modifier.height(18.dp))
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { onSearch() },
                color = Panel, shape = RoundedCornerShape(16.dp)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Search, null, tint = Gold)
                    Spacer(Modifier.width(10.dp))
                    Text("Buscar torneo por nombre o código", color = Muted)
                }
            }
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Torneos destacados", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text("VER TODOS", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))
        }
        items(tournaments) { TournamentCard(it) }
        item {
            Spacer(Modifier.height(18.dp))
            Surface(color = Color(0xFF202D40), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { onOrganizer() }) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("¿Organizas un torneo?", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("Solicita tu acceso de organizador.", color = Muted, fontSize = 13.sp)
                    }
                    Icon(Icons.Default.ArrowForward, null, tint = Gold)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun SearchScreen(search: String, onSearch: (String) -> Unit, tournaments: List<Tournament>, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(18.dp)) {
        Text("Buscar torneos", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("Encuentra competiciones por nombre o código.", color = Muted)
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = search, onValueChange = onSearch, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ej. Torneo de Regla o CF-REG-2027") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Gold, unfocusedBorderColor = Muted,
                focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                cursorColor = Gold
            )
        )
        Spacer(Modifier.height(16.dp))
        if (tournaments.isEmpty()) Text("No encontramos torneos con esa búsqueda.", color = Muted)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(tournaments) { TournamentCard(it) }
        }
    }
}

@Composable
fun TournamentCard(t: Tournament) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 9.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(t.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.weight(1f))
                Surface(color = if (t.status == "En curso") Green.copy(alpha = .2f) else Gold.copy(alpha = .16f), shape = RoundedCornerShape(30.dp)) {
                    Text(t.status, color = if (t.status == "En curso") Color(0xFF70D6A5) else Gold, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                }
            }
            Spacer(Modifier.height(7.dp))
            Text(t.place, color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(7.dp))
            Text("Código: ${t.code}", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun SimpleScreen(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.Center) {
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Muted, fontSize = 15.sp)
    }
}

