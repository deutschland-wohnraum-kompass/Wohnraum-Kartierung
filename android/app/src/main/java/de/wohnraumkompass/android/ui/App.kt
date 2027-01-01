package de.wohnraumkompass.android.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private enum class AppTab(val label: String) {
    MAP("Karte"), LIST("Liste"), FAVORITES("Merkliste"), PROFILE("Profil")
}

private data class DemoProperty(
    val id: Int,
    val title: String,
    val district: String,
    val warmRent: Int,
    val area: Int,
    val rooms: Int,
    val station: String
)

private val demoProperties = listOf(
    DemoProperty(1, "Helle 2-Zimmer-Wohnung", "Düsseldorf-Flingern", 850, 62, 2, "U-Bahn · 450 m"),
    DemoProperty(2, "Kompakte Stadtwohnung", "Düsseldorf-Bilk", 790, 54, 2, "S-Bahn · 600 m"),
    DemoProperty(3, "Ruhige Wohnung mit Balkon", "Düsseldorf-Oberbilk", 920, 71, 3, "Straßenbahn · 300 m")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WohnraumKompassApp() {
    var selectedTab by remember { mutableStateOf(AppTab.MAP) }
    var selectedProperty by remember { mutableStateOf<DemoProperty?>(null) }
    var query by remember { mutableStateOf("") }
    var maxRent by remember { mutableFloatStateOf(1000f) }
    var showFilters by remember { mutableStateOf(false) }
    val favorites = remember { mutableStateListOf<Int>() }

    val filtered = demoProperties.filter {
        (query.isBlank() || it.district.contains(query, ignoreCase = true) ||
            it.title.contains(query, ignoreCase = true)) && it.warmRent <= maxRent
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("Wohnraum-Kompass", fontWeight = FontWeight.Bold)
                            Text("Finden. Vergleichen. Entscheiden.", style = MaterialTheme.typography.labelSmall)
                        }
                    },
                    actions = {
                        IconButton(onClick = { showFilters = !showFilters }) {
                            Icon(Icons.Default.Tune, contentDescription = "Filter")
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    AppTab.entries.forEach { tab ->
                        val icon = when (tab) {
                            AppTab.MAP -> Icons.Default.Map
                            AppTab.LIST -> Icons.Default.Home
                            AppTab.FAVORITES -> Icons.Default.Favorite
                            AppTab.PROFILE -> Icons.Default.Person
                        }
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab; selectedProperty = null },
                            icon = { Icon(icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 16.dp)
            ) {
                if (selectedProperty != null) {
                    PropertyDetail(
                        property = selectedProperty!!,
                        isFavorite = favorites.contains(selectedProperty!!.id),
                        onFavorite = {
                            val id = selectedProperty!!.id
                            if (favorites.contains(id)) favorites.remove(id) else favorites.add(id)
                        },
                        onBack = { selectedProperty = null }
                    )
                } else {
                    when (selectedTab) {
                        AppTab.MAP, AppTab.LIST -> {
                            OutlinedTextField(
                                value = query,
                                onValueChange = { query = it },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                label = { Text("Stadt, Stadtteil oder Suchbegriff") },
                                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                            )
                            if (showFilters) {
                                Card(Modifier.fillMaxWidth().padding(top = 10.dp)) {
                                    Column(Modifier.padding(14.dp)) {
                                        Text("Maximale Warmmiete: ${maxRent.toInt()} €", fontWeight = FontWeight.SemiBold)
                                        Slider(value = maxRent, onValueChange = { maxRent = it }, valueRange = 500f..1600f)
                                    }
                                }
                            }
                            if (selectedTab == AppTab.MAP) {
                                MapPlaceholder(
                                    count = filtered.size,
                                    onShowListings = { selectedTab = AppTab.LIST }
                                )
                            }
                            Text(
                                "${filtered.size} Beispielangebote",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                            )
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(filtered) { property ->
                                    PropertyCard(
                                        property = property,
                                        onClick = { selectedProperty = property },
                                        isFavorite = favorites.contains(property.id),
                                        onFavorite = {
                                            if (favorites.contains(property.id)) favorites.remove(property.id)
                                            else favorites.add(property.id)
                                        }
                                    )
                                }
                            }
                        }
                        AppTab.FAVORITES -> {
                            Text("Merkliste", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            val saved = demoProperties.filter { favorites.contains(it.id) }
                            if (saved.isEmpty()) {
                                Text("Noch keine Wohnungen gespeichert.", modifier = Modifier.padding(top = 16.dp))
                            } else {
                                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    items(saved) { property ->
                                        PropertyCard(property, { selectedProperty = property }, true, {
                                            favorites.remove(property.id)
                                        })
                                    }
                                }
                            }
                        }
                        AppTab.PROFILE -> {
                            Text("Mein Bereich", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            Card(Modifier.fillMaxWidth().padding(top = 12.dp)) {
                                Column(Modifier.padding(16.dp)) {
                                    Text("Projektaktivität", fontWeight = FontWeight.Bold)
                                    Text("GitHub-Verbindung folgt in einer späteren Version.")
                                    Text("Hier werden später Commitها، وضعیت Actions و نسخه‌های جدید نمایش داده می‌شوند.")
                                }
                            }
                            Text("نسخه پایه · داده‌های نمایشی", modifier = Modifier.padding(top = 12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MapPlaceholder(count: Int, onShowListings: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp).height(190.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Map, contentDescription = null, modifier = Modifier.size(42.dp))
                Text("Düsseldorf · Kartenansicht", fontWeight = FontWeight.Bold)
                Text("Interaktive Karte wird als Nächstes integriert.")
                Button(onClick = onShowListings, modifier = Modifier.padding(top = 8.dp)) {
                    Text("$count Angebote anzeigen")
                }
            }
            Icon(
                Icons.Default.FilterList,
                contentDescription = "Filter",
                modifier = Modifier.align(Alignment.TopEnd).padding(14.dp)
            )
        }
    }
}

@Composable
private fun PropertyCard(
    property: DemoProperty,
    onClick: () -> Unit,
    isFavorite: Boolean,
    onFavorite: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(52.dp).background(MaterialTheme.colorScheme.secondaryContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Home, contentDescription = null)
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(property.title, fontWeight = FontWeight.Bold)
                Text(property.district, style = MaterialTheme.typography.bodySmall)
                Text("${property.area} m² · ${property.rooms} Zimmer · ${property.station}", style = MaterialTheme.typography.bodySmall)
                Text("${property.warmRent} € warm", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = onFavorite) {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Merken",
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}

@Composable
private fun PropertyDetail(
    property: DemoProperty,
    isFavorite: Boolean,
    onFavorite: () -> Unit,
    onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        TextButton(onClick = onBack) { Text("← Zurück") }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.size(54.dp))
                Text(property.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(property.district)
                Text("${property.warmRent} € Warmmiete", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                HorizontalDivider(Modifier.padding(vertical = 12.dp))
                Text("Wohnfläche: ${property.area} m²")
                Text("Zimmer: ${property.rooms}")
                Text("ÖPNV: ${property.station}")
                Text("Demo-Datensatz – kein echtes Mietangebot.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 16.dp))
                Button(onClick = onFavorite, modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
                    Text(if (isFavorite) "Aus Merkliste entfernen" else "Zur Merkliste hinzufügen")
                }
            }
        }
    }
}
