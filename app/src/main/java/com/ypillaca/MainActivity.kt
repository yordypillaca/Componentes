package com.ypillaca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.constraintlayout.compose.ConstraintLayout
import com.ypillaca.ui.theme.ComponentesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item { Text("CONTENEDORES", fontWeight = FontWeight.Bold,
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize) }
                        item { LazyColumnExample() }
                        item { LazyRowExample() }
                        item { GridExample() }
                        item { ConstraintLayoutExample() }
                        item { ScaffoldExample() }
                        item { SurfaceExample() }
                        item { ChipExample() }
                        item { BackdropScaffoldExample() }
                        item { FlowRowExample() }
                        item { FlowColumnExample() }

                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item { Text("CONTROLES", fontWeight = FontWeight.Bold,
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize) }
                        item { AlertDialogExample() }
                        item { CardExample() }
                        item { CheckboxExample() }
                        item { FloatingActionButtonExample() }
                        item { IconExample() }
                        item { ImageExample() }
                        item { ProgressBarExample() }
                        item { RadioButtonExample() }
                        item { SliderExample() }
                        item { SpacerExample() }
                        item { SwitchExample() }
                        item { TopAppBarExample() }
                        item { BottomNavigationExample() }
                        item { DialogExample() }
                        item { DividerExample() }
                        item { DropDownMenuExample() }
                        item { LazyVerticalGridExample() }
                        item { NavigationRailExample() }
                        item { OutlinedTextFieldExample() }
                        item { PagerExample() }
                        item { SnackbarExample() }
                        item { TabRowExample() }
                        item { TooltipExample() }
                    }
                }
            }
        }
    }
}

// CONTENEDORES

@Composable
fun LazyColumnExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyColumn", fontWeight = FontWeight.Bold)
            LazyColumn(
                modifier = Modifier.height(100.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(5) { index ->
                    Text("Item $index", modifier = Modifier.padding(4.dp))
                }
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyRow", fontWeight = FontWeight.Bold)
            LazyRow(
                modifier = Modifier.height(50.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(5) { index ->
                    Text("Item $index", modifier = Modifier.padding(4.dp))
                }
            }
        }
    }
}

@Composable
fun GridExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Grid", fontWeight = FontWeight.Bold)
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(120.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(9) { index ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(30.dp)
                            .background(Color.Blue.copy(alpha = 0.3f))
                            .padding(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$index")
                    }
                }
            }
        }
    }
}

@Composable
fun ConstraintLayoutExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("ConstraintLayout", fontWeight = FontWeight.Bold)
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
            ) {
                val (text1, text2, text3) = createRefs()

                Text(
                    "Top Left",
                    modifier = Modifier.constrainAs(text1) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                    }
                )

                Text(
                    "Center",
                    modifier = Modifier.constrainAs(text2) {
                        centerTo(parent)
                    }
                )

                Text(
                    "Bottom Right",
                    modifier = Modifier.constrainAs(text3) {
                        bottom.linkTo(parent.bottom)
                        end.linkTo(parent.end)
                    }
                )
            }
        }
    }
}

@Composable
fun ScaffoldExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Scaffold", fontWeight = FontWeight.Bold)
            Text("Scaffold proporciona la estructura básica de la pantalla")
        }
    }
}

@Composable
fun SurfaceExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Surface", fontWeight = FontWeight.Bold)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                color = Color.Blue.copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Surface con contenido")
                }
            }
        }
    }
}

@Composable
fun ChipExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Chip", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    onClick = { },
                    label = { Text("Filtro") },
                    selected = false
                )
                AssistChip(
                    onClick = { },
                    label = { Text("Asistencia") }
                )
            }
        }
    }
}

@Composable
fun BackdropScaffoldExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("BackdropScaffold", fontWeight = FontWeight.Bold)
            Text("BackdropScaffold - Componente avanzado para layouts complejos")
        }
    }
}

@Composable
fun FlowRowExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FlowRow", fontWeight = FontWeight.Bold)
            Text("FlowRow - Layout que fluye horizontalmente")
        }
    }
}

@Composable
fun FlowColumnExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FlowColumn", fontWeight = FontWeight.Bold)
            Text("FlowColumn - Layout que fluye verticalmente")
        }
    }
}

// CONTROLES

@Composable
fun AlertDialogExample() {
    var showDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("AlertDialog", fontWeight = FontWeight.Bold)
            Button(onClick = { showDialog = true }) {
                Text("Mostrar Dialog")
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Título") },
                    text = { Text("Este es un AlertDialog de ejemplo") },
                    confirmButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("OK")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Card", fontWeight = FontWeight.Bold)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Contenido de la Card")
                    Text("Segunda línea de contenido")
                }
            }
        }
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Checkbox", fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it }
                )
                Text("Opción seleccionable")
            }
        }
    }
}

@Composable
fun FloatingActionButtonExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FloatingActionButton", fontWeight = FontWeight.Bold)
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                FloatingActionButton(
                    onClick = { },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar")
                }
            }
        }
    }
}

@Composable
fun IconExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Icon", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(Icons.Default.Favorite, contentDescription = "Favorito")
                Icon(Icons.Default.Menu, contentDescription = "Menú")
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    }
}

@Composable
fun ImageExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Image", fontWeight = FontWeight.Bold)
            Text("Image - Para mostrar imágenes desde recursos o URLs")
        }
    }
}

@Composable
fun ProgressBarExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("ProgressBar", fontWeight = FontWeight.Bold)
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                progress = { 0.7f }
            )
            Spacer(modifier = Modifier.height(8.dp))
            CircularProgressIndicator(
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

@Composable
fun RadioButtonExample() {
    var selectedOption by remember { mutableStateOf("Opción 1") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("RadioButton", fontWeight = FontWeight.Bold)
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == "Opción 1",
                        onClick = { selectedOption = "Opción 1" }
                    )
                    Text("Opción 1")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == "Opción 2",
                        onClick = { selectedOption = "Opción 2" }
                    )
                    Text("Opción 2")
                }
            }
        }
    }
}

@Composable
fun SliderExample() {
    var sliderValue by remember { mutableStateOf(0.5f) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Slider", fontWeight = FontWeight.Bold)
            Text("Valor: ${(sliderValue * 100).toInt()}")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it }
            )
        }
    }
}

@Composable
fun SpacerExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Spacer", fontWeight = FontWeight.Bold)
            Text("Texto superior")
            Spacer(modifier = Modifier.height(20.dp))
            Text("Texto inferior con espacio")
        }
    }
}

@Composable
fun SwitchExample() {
    var isChecked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Switch", fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
                Text("Activar función")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("TopAppBar", fontWeight = FontWeight.Bold)
            TopAppBar(
                title = { Text("Título") },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú")
                    }
                }
            )
        }
    }
}

@Composable
fun BottomNavigationExample() {
    var selectedItem by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("BottomNavigation", fontWeight = FontWeight.Bold)
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") },
                    selected = selectedItem == 0,
                    onClick = { selectedItem = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Menu, contentDescription = "Menú") },
                    label = { Text("Menú") },
                    selected = selectedItem == 1,
                    onClick = { selectedItem = 1 }
                )
            }
        }
    }
}

@Composable
fun DialogExample() {
    var showDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Dialog", fontWeight = FontWeight.Bold)
            Button(onClick = { showDialog = true }) {
                Text("Mostrar Dialog")
            }

            if (showDialog) {
                Dialog(onDismissRequest = { showDialog = false }) {
                    Card(
                        modifier = Modifier.padding(16.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Dialog personalizado")
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { showDialog = false }) {
                                Text("Cerrar")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DividerExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Divider", fontWeight = FontWeight.Bold)
            Text("Texto superior")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Texto inferior")
        }
    }
}

@Composable
fun DropDownMenuExample() {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("DropDownMenu", fontWeight = FontWeight.Bold)
            Box {
                Button(onClick = { expanded = true }) {
                    Text("Menú desplegable")
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Opción 1") },
                        onClick = { expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Opción 2") },
                        onClick = { expanded = false }
                    )
                }
            }
        }
    }
}

@Composable
fun LazyVerticalGridExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyVerticalGrid", fontWeight = FontWeight.Bold)
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(100.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(4) { index ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .background(Color.Green.copy(alpha = 0.3f))
                            .padding(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Grid $index")
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationRailExample() {
    var selectedItem by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("NavigationRail", fontWeight = FontWeight.Bold)
            NavigationRail {
                NavigationRailItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") },
                    selected = selectedItem == 0,
                    onClick = { selectedItem = 0 }
                )
                NavigationRailItem(
                    icon = { Icon(Icons.Default.Menu, contentDescription = "Menú") },
                    label = { Text("Menú") },
                    selected = selectedItem == 1,
                    onClick = { selectedItem = 1 }
                )
            }
        }
    }
}

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("OutlinedTextField", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Ingrese texto") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun PagerExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Pager", fontWeight = FontWeight.Bold)
            Text("Pager - Para contenido deslizable horizontalmente")
        }
    }
}

@Composable
fun SnackbarExample() {
    var showSnackbar by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Snackbar", fontWeight = FontWeight.Bold)
            Button(onClick = { showSnackbar = true }) {
                Text("Mostrar Snackbar")
            }

            if (showSnackbar) {
                LaunchedEffect(Unit) {
                    kotlinx.coroutines.delay(2000)
                    showSnackbar = false
                }
                Snackbar(
                    modifier = Modifier.fillMaxWidth(),
                    action = {
                        TextButton(onClick = { showSnackbar = false }) {
                            Text("Cerrar")
                        }
                    }
                ) {
                    Text("Este es un Snackbar")
                }
            }
        }
    }
}

@Composable
fun TabRowExample() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("TabRow", fontWeight = FontWeight.Bold)
            TabRow(selectedTabIndex = selectedTabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title) }
                    )
                }
            }
            Text("Contenido de ${tabs[selectedTabIndex]}")
        }
    }
}

@Composable
fun TooltipExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Tooltip", fontWeight = FontWeight.Bold)
            Text("Tooltip - Información adicional al hacer hover")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    ComponentesTheme {
        LazyColumn(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Text("CONTENEDORES",
                fontWeight = FontWeight.Bold, fontSize = MaterialTheme.typography.headlineMedium.fontSize) }
            item { LazyColumnExample() }
            item { LazyRowExample() }
            item { GridExample() }
            item { ConstraintLayoutExample() }
            item { ScaffoldExample() }
            item { SurfaceExample() }
            item { ChipExample() }
            item { BackdropScaffoldExample() }
            item { FlowRowExample() }
            item { FlowColumnExample() }

            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { Text("CONTROLES",
                fontWeight = FontWeight.Bold, fontSize = MaterialTheme.typography.headlineMedium.fontSize) }
            item { AlertDialogExample() }
            item { CardExample() }
            item { CheckboxExample() }
            item { FloatingActionButtonExample() }
            item { IconExample() }
            item { ImageExample() }
            item { ProgressBarExample() }
            item { RadioButtonExample() }
            item { SliderExample() }
            item { SpacerExample() }
            item { SwitchExample() }
            item { TopAppBarExample() }
            item { BottomNavigationExample() }
            item { DialogExample() }
            item { DividerExample() }
            item { DropDownMenuExample() }
            item { LazyVerticalGridExample() }
            item { NavigationRailExample() }
            item { OutlinedTextFieldExample() }
            item { PagerExample() }
            item { SnackbarExample() }
            item { TabRowExample() }
            item { TooltipExample() }
        }
    }
}
