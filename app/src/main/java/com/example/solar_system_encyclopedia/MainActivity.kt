package com.example.solar_system_encyclopedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.solar_system_encyclopedia.ui.theme.Theme
import kotlinx.serialization.Serializable

data class Planet(
    val name: String,
    val description: String,
    val distanceFromSun: String,
    val diameter: String,
    val imageResId: Int,
    val longDescription: String
)

val planets = listOf(
    Planet(
        name = "Mercury",
        description = "Najmniejsza i najbliższa Słońcu planeta Układu Słonecznego.",
        distanceFromSun = "57.9 mln km",
        diameter = "4,879 km",
        imageResId = R.drawable.mercury,
        longDescription = "Merkury jest planetą skalistą, której powierzchnia przypomina Księżyc – pokryta kraterami uderzeniowymi i pozbawiona gęstej atmosfery. " +
                "Jego dzień trwa około 59 ziemskich dni, a rok jedynie 88 dni. Z powodu bliskości Słońca występują na nim ekstremalne różnice temperatur: " +
                "od -180°C w nocy do ponad 430°C w dzień."
    ),
    Planet(
        name = "Venus",
        description = "Druga planeta od Słońca, znana z gęstej, toksycznej atmosfery.",
        distanceFromSun = "108.2 mln km",
        diameter = "12,104 km",
        imageResId = R.drawable.venus,
        longDescription = "Wenus jest podobna rozmiarem do Ziemi, ale jej warunki są skrajnie nieprzyjazne. " +
                "Gęsta atmosfera składająca się głównie z dwutlenku węgla oraz chmury kwasu siarkowego powodują efekt cieplarniany. " +
                "Średnia temperatura powierzchni wynosi około 465°C – goręcej niż na Merkurym. " +
                "Wenus obraca się w przeciwnym kierunku niż większość planet (ruch wsteczny)."
    ),
    Planet(
        name = "Earth",
        description = "Trzecia planeta od Słońca i jedyna znana, na której istnieje życie.",
        distanceFromSun = "149.6 mln km",
        diameter = "12,742 km",
        imageResId = R.drawable.earth,
        longDescription = "Ziemia to jedyna planeta, na której istnieje życie w znanej nam formie. " +
                "Około 71% jej powierzchni pokrywają oceany, a atmosfera zawiera tlen i azot, zapewniając warunki do rozwoju organizmów. " +
                "Posiada naturalnego satelitę – Księżyc, który wpływa na pływy morskie i stabilizuje oś obrotu planety."
    ),
    Planet(
        name = "Mars",
        description = "Czwarta planeta od Słońca, znana jako 'Czerwona Planeta'.",
        distanceFromSun = "227.9 mln km",
        diameter = "6,779 km",
        imageResId = R.drawable.mars,
        longDescription = "Mars swoją czerwoną barwę zawdzięcza tlenkom żelaza na powierzchni. " +
                "Ma cienką atmosferę złożoną głównie z dwutlenku węgla i średnie temperatury około -60°C. " +
                "Na biegunach znajdują się czapy lodowe złożone z wody i suchego lodu. " +
                "Na Marsie znajdują się najwyższa znana góra – Olympus Mons – oraz największy kanion – Valles Marineris."
    ),
    Planet(
        name = "Jupiter",
        description = "Piąta planeta od Słońca i największa w Układzie Słonecznym.",
        distanceFromSun = "778.5 mln km",
        diameter = "139,820 km",
        imageResId = R.drawable.jupiter,
        longDescription = "Jowisz to gazowy gigant składający się głównie z wodoru i helu. " +
                "Charakteryzuje się bardzo silnym polem magnetycznym i ponad 90 księżycami, w tym największym – Ganimedesem. " +
                "Najbardziej znanym elementem jego atmosfery jest Wielka Czerwona Plama – burza większa od Ziemi, która trwa od setek lat."
    ),
    Planet(
        name = "Saturn",
        description = "Szósta planeta od Słońca, słynna z rozbudowanego systemu pierścieni.",
        distanceFromSun = "1.43 mld km",
        diameter = "116,460 km",
        imageResId = R.drawable.saturn,
        longDescription = "Saturn to gazowy gigant, który wyróżnia się spektakularnymi pierścieniami zbudowanymi z lodu i skał. " +
                "Ma co najmniej 83 znane księżyce, z których największy – Tytan – posiada gęstą atmosferę i jeziora ciekłych węglowodorów. " +
                "Saturn obraca się bardzo szybko – jego doba trwa tylko 10,7 godziny."
    ),
    Planet(
        name = "Uranus",
        description = "Siódma planeta od Słońca, gazowy olbrzym o niebieskozielonej barwie.",
        distanceFromSun = "2.87 mld km",
        diameter = "50,724 km",
        imageResId = R.drawable.uranus,
        longDescription = "Uran swoją barwę zawdzięcza obecności metanu w atmosferze, który pochłania czerwone światło. " +
                "Jego oś obrotu jest nachylona aż o 98 stopni, co oznacza, że praktycznie toczy się po orbicie. " +
                "Ma system pierścieni oraz 27 znanych księżyców, z których największe to Tytania i Oberon."
    ),
    Planet(
        name = "Neptune",
        description = "Ósma i najdalsza planeta od Słońca, znana z intensywnego niebieskiego koloru.",
        distanceFromSun = "4.50 mld km",
        diameter = "49,244 km",
        imageResId = R.drawable.neptune,
        longDescription = "Neptun jest gazowym gigantem o bardzo silnych wiatrach, które osiągają prędkość ponad 2000 km/h – to najsilniejsze wiatry w Układzie Słonecznym. " +
                "Atmosfera składa się głównie z wodoru, helu i metanu. " +
                "Neptun ma 14 znanych księżyców, z których największy – Tryton – porusza się w kierunku przeciwnym do rotacji planety."
    )
)

@Serializable
object PlanetListScreen

@Serializable
data class PlanetDetailsScreen(
    val planetIndex: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Theme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = PlanetListScreen
                ) {
                    composable<PlanetListScreen> {
                        PlanetListScreen(navController = navController, planets = planets)
                    }
                    composable<PlanetDetailsScreen> {
                        val args = it.toRoute<PlanetDetailsScreen>()
                        PlanetDetailScreen(navController = navController, planet = planets[args.planetIndex])
                    }
                }
            }
        }
    }
}

@Composable
fun PlanetCard(planet: Planet, onItemClick: (Planet) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
            .clickable { onItemClick(planet) },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF212121)
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = planet.imageResId),
                contentDescription = "${planet.name} image",
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(6.dp)),
                contentScale = ContentScale.Crop
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = planet.name,
                    fontSize = 20.sp,
                    color = Color.White,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = planet.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(1.0f, 1.0f, 1.0f, 0.6f),
                    fontSize = 15.sp,
                    lineHeight = 21.sp,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Odległość od Słońca",
                            color = Color(1.0f, 1.0f, 1.0f, 0.6f),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Normal,
                            lineHeight = 14.sp
                        )
                        Text(
                            text = planet.distanceFromSun,
                            color = Color.White,
                            fontSize = 15.sp,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Średnica",
                            color = Color(1.0f, 1.0f, 1.0f, 0.6f),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Normal,
                            lineHeight = 14.sp
                        )
                        Text(
                            text = planet.diameter,
                            color = Color.White,
                            fontSize = 15.sp,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlanetListScreen(navController: NavHostController, planets: List<Planet>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.Black),
        contentPadding = PaddingValues(vertical = 32.dp)
    ) {
        item {
            Text(
                text = "Solar System",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                letterSpacing = -(0.5).sp
            )
        }
        itemsIndexed(planets) { index, planet ->
            PlanetCard(planet = planet, onItemClick = {
                navController.navigate(PlanetDetailsScreen(
                    planetIndex = index
                ))
            })
        }
    }
}

@Composable
fun PlanetDetailScreen(navController: NavHostController, planet: Planet) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF131313))
            .verticalScroll(scrollState)
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clickable { navController.popBackStack() },
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = "Back",
                color = Color.White,
                fontSize = 20.sp
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = planet.imageResId),
                contentDescription = "${planet.name} image",
                modifier = Modifier
                    .height(250.dp)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = planet.name,
                fontSize = 32.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.5).sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Odległość od Słońca",
                        color = Color(1.0f, 1.0f, 1.0f, 0.6f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = planet.distanceFromSun,
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Średnica",
                        color = Color(1.0f, 1.0f, 1.0f, 0.6f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = planet.diameter,
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            repeat(4) {
                Text(
                    text = planet.longDescription,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(1.0f, 1.0f, 1.0f, 0.8f),
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPlanetListScreen() {
    Theme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = PlanetListScreen
        ) {
            composable<PlanetListScreen> {
                PlanetListScreen(navController = navController, planets = planets)
            }
            composable<PlanetDetailsScreen> {
                val args = it.toRoute<PlanetDetailsScreen>()
                PlanetDetailScreen(navController = navController, planet = planets[args.planetIndex])
            }
        }
    }
}