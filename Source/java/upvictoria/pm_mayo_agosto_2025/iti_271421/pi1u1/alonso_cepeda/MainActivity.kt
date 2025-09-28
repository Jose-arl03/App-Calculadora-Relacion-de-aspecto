package upvictoria.pm_mayo_agosto_2025.iti_271421.pi1u1.alonso_cepeda

// package com.example.aspectratiocalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import upvictoria.pm_mayo_agosto_2025.iti_271421.pi1u1.alonso_cepeda.ui.theme.Z_U1_ALONSO_CEPEDA_JOSEMANUELTheme
import kotlin.math.round
import kotlin.math.sqrt
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState


// Enum para las diferentes pantallas
enum class CalculatorScreen(val displayName: String) {
    ASPECT_RATIO("Aspect Ratio"),
    WIDTH("Width"),
    HEIGHT("Height"),
    RESIZE_COMPARE("Resize/Compare")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Z_U1_ALONSO_CEPEDA_JOSEMANUELTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Z_U1_ALONSO_CEPEDA_JOSEMANUELApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WidthCalculatorContent(
    aspectRatioWidth: String,
    aspectRatioHeight: String,
    heightForWidth: String,
    selectedUnit: String,
    unitOptions: List<String>,
    showResults: Boolean,
    widthResult: String,
    aspectRatioDecimal: String,
    aspectRatioWhole: String,
    nearestStandard: String,
    calculatedHeight: String,
    diagonal: String,
    onAspectRatioWidthChange: (String) -> Unit,
    onAspectRatioHeightChange: (String) -> Unit,
    onHeightChange: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onCalculate: (Double, Double, Double) -> Unit,
    onClear: () -> Unit
) {
    Column {
        // Aspect Ratio input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Aspect Ratio =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = aspectRatioWidth,
                    onValueChange = onAspectRatioWidthChange,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = " : ",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                OutlinedTextField(
                    value = aspectRatioHeight,
                    onValueChange = onAspectRatioHeightChange,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Height input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Height =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            OutlinedTextField(
                value = heightForWidth,
                onValueChange = onHeightChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Units dropdown
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Units:",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            var expanded by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = selectedUnit,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                        .clickable { expanded = true }
                        .padding(12.dp)
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    unitOptions.forEach { unit ->
                        DropdownMenuItem(
                            text = { Text(unit) },
                            onClick = {
                                onUnitChange(unit)
                                expanded = false




                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(
                onClick = onClear,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    if (aspectRatioWidth.isNotEmpty() && aspectRatioHeight.isNotEmpty() && heightForWidth.isNotEmpty()) {
                        val ratioW = aspectRatioWidth.toDoubleOrNull()
                        val ratioH = aspectRatioHeight.toDoubleOrNull()
                        val h = heightForWidth.toDoubleOrNull()

                        if (ratioW != null && ratioH != null && h != null && ratioW > 0 && ratioH > 0 && h > 0) {
                            onCalculate(ratioW, ratioH, h)
                        }
                    }
                },
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Calculate")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Results
        if (showResults) {
            Text(
                text = "Answer:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Width",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tabla simple
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.Gray)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Text(
                    text = "Display",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(8.dp)
                )

                // Rows
                SimpleTableRow("Aspect Ratio actual", "$aspectRatioWhole or $aspectRatioDecimal")
                SimpleTableRow("Aspect Ratio nearest standard", nearestStandard)
                SimpleTableRow("Width", widthResult)
                SimpleTableRow("Height", calculatedHeight)
                SimpleTableRow("Diagonal", diagonal)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeightCalculatorContent(
    aspectRatioWidth: String,
    aspectRatioHeight: String,
    widthForHeight: String,
    selectedUnit: String,
    unitOptions: List<String>,
    showResults: Boolean,
    heightResult: String,
    aspectRatioDecimal: String,
    aspectRatioWhole: String,
    nearestStandard: String,
    calculatedWidth: String,
    diagonal: String,
    onAspectRatioWidthChange: (String) -> Unit,
    onAspectRatioHeightChange: (String) -> Unit,
    onWidthChange: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onCalculate: (Double, Double, Double) -> Unit,
    onClear: () -> Unit
) {
    Column {
        // Aspect Ratio input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Aspect Ratio =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = aspectRatioWidth,
                    onValueChange = onAspectRatioWidthChange,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = " : ",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                OutlinedTextField(
                    value = aspectRatioHeight,
                    onValueChange = onAspectRatioHeightChange,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Width input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Width =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            OutlinedTextField(
                value = widthForHeight,
                onValueChange = onWidthChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Units dropdown
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Units:",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            var expanded by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = selectedUnit,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                        .clickable { expanded = true }
                        .padding(12.dp)
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    unitOptions.forEach { unit ->
                        DropdownMenuItem(
                            text = { Text(unit) },
                            onClick = {
                                onUnitChange(unit)
                                expanded = false


                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(
                onClick = onClear,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    if (aspectRatioWidth.isNotEmpty() && aspectRatioHeight.isNotEmpty() && widthForHeight.isNotEmpty()) {
                        val ratioW = aspectRatioWidth.toDoubleOrNull()
                        val ratioH = aspectRatioHeight.toDoubleOrNull()
                        val w = widthForHeight.toDoubleOrNull()

                        if (ratioW != null && ratioH != null && w != null && ratioW > 0 && ratioH > 0 && w > 0) {
                            onCalculate(ratioW, ratioH, w)
                        }
                    }
                },
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Calculate")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Results
        if (showResults) {
            Text(
                text = "Answer:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Height",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tabla simple
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.Gray)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Text(
                    text = "Display",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(8.dp)
                )

                // Rows
                SimpleTableRow("Aspect Ratio actual", "$aspectRatioWhole or $aspectRatioDecimal")
                SimpleTableRow("Aspect Ratio nearest standard", nearestStandard)
                SimpleTableRow("Width", calculatedWidth)
                SimpleTableRow("Height", heightResult)
                SimpleTableRow("Diagonal", diagonal)
            }
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResizeCompareCalculatorContent(
    width1: String,
    height1: String,
    width2: String,
    height2: String,
    selectedUnit: String,
    unitOptions: List<String>,
    showResults: Boolean,
    aspectRatio1Decimal: String,
    aspectRatio1Whole: String,
    nearestStandard1: String,
    diagonal1: String,
    aspectRatio2Decimal: String,
    aspectRatio2Whole: String,
    nearestStandard2: String,
    diagonal2: String,
    onWidth1Change: (String) -> Unit,
    onHeight1Change: (String) -> Unit,
    onWidth2Change: (String) -> Unit,
    onHeight2Change: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onCalculate: (Double, Double, Double, Double) -> Unit,
    onClear: () -> Unit
) {
    Column {
        // Texto descriptivo
        Text(
            text = "- enter three values to size the fourth",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "- enter four values to compare",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Headers para las columnas
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "1",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(80.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "2",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Width inputs
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Width =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            OutlinedTextField(
                value = width1,
                onValueChange = onWidth1Change,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(80.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedTextField(
                value = width2,
                onValueChange = onWidth2Change,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Height inputs
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Height =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            OutlinedTextField(
                value = height1,
                onValueChange = onHeight1Change,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(80.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedTextField(
                value = height2,
                onValueChange = onHeight2Change,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Units dropdown
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Units:",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            var expanded by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = selectedUnit,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                        .clickable { expanded = true }
                        .padding(12.dp)
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    unitOptions.forEach { unit ->
                        DropdownMenuItem(
                            text = { Text(unit) },
                            onClick = {
                                onUnitChange(unit)
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(
                onClick = onClear,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    val w1 = width1.toDoubleOrNull()
                    val h1 = height1.toDoubleOrNull()
                    val w2 = width2.toDoubleOrNull()
                    val h2 = height2.toDoubleOrNull()

                    // Verificar que al menos tengamos valores completos para comparar o calcular
                    val hasCompleteSet1 = w1 != null && h1 != null && w1 > 0 && h1 > 0
                    val hasCompleteSet2 = w2 != null && h2 != null && w2 > 0 && h2 > 0

                    if (hasCompleteSet1 && hasCompleteSet2) {
                        onCalculate(w1!!, h1!!, w2!!, h2!!)
                    }
                },
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Calculate")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Results
        if (showResults) {
            Text(
                text = "Answer:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tabla comparativa
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.Gray)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header con columnas
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                ) {
                    Text(
                        text = "Display",
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    )
                    Text(
                        text = "1",
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    )
                    Text(
                        text = "2",
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    )
                }

                // Rows
                CompareTableRow("Aspect Ratio", "$aspectRatio1Whole or $aspectRatio1Decimal", "$aspectRatio2Whole or $aspectRatio2Decimal")
                CompareTableRow("Aspect Ratio", nearestStandard1, nearestStandard2, "nearest standard")
                CompareTableRow("Width", "${width1.toDoubleOrNull()?.toInt() ?: 0} ${getUnitAbbreviation(selectedUnit)}", "${width2.toDoubleOrNull()?.toInt() ?: 0} ${getUnitAbbreviation(selectedUnit)}")
                CompareTableRow("Height", "${height1.toDoubleOrNull()?.toInt() ?: 0} ${getUnitAbbreviation(selectedUnit)}", "${height2.toDoubleOrNull()?.toInt() ?: 0} ${getUnitAbbreviation(selectedUnit)}")
                CompareTableRow("Diagonal", diagonal1, diagonal2)
            }
        }
    }
}


@Composable
fun CompareTableRow(label: String, value1: String, value2: String, subtitle: String = "") {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, Color.Gray)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        ) {
            Text(
                text = label,
                fontSize = 14.sp
            )
            if (subtitle.isNotEmpty()) {
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    color = Color.Gray
                )
            }
        }
        Text(
            text = value1,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        )
        Text(
            text = value2,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        )
    }
}

@Composable
fun Z_U1_ALONSO_CEPEDA_JOSEMANUELApp(modifier: Modifier = Modifier) {
    // Estados principales
    var currentScreen by remember { mutableStateOf(CalculatorScreen.ASPECT_RATIO) }
    var selectedUnit by remember { mutableStateOf("pixels (px)") }

    // Estados para Aspect Ratio (pantalla actual)
    var width by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var showResults by remember { mutableStateOf(false) }
    var aspectRatioDecimal by remember { mutableStateOf("") }
    var aspectRatioWhole by remember { mutableStateOf("") }
    var nearestStandard by remember { mutableStateOf("") }
    var calculatedWidth by remember { mutableStateOf("") }
    var calculatedHeight by remember { mutableStateOf("") }
    var diagonal by remember { mutableStateOf("") }

    // Estados para Width Calculator
    var aspectRatioWidth by remember { mutableStateOf("") }
    var aspectRatioHeight by remember { mutableStateOf("") }
    var heightForWidth by remember { mutableStateOf("") }
    var showWidthResults by remember { mutableStateOf(false) }
    var widthResult by remember { mutableStateOf("") }
    var widthAspectRatioDecimal by remember { mutableStateOf("") }
    var widthAspectRatioWhole by remember { mutableStateOf("") }
    var widthNearestStandard by remember { mutableStateOf("") }
    var widthCalculatedHeight by remember { mutableStateOf("") }
    var widthDiagonal by remember { mutableStateOf("") }

    // Estados para Height Calculator
    var heightAspectRatioWidth by remember { mutableStateOf("") }
    var heightAspectRatioHeight by remember { mutableStateOf("") }
    var widthForHeight by remember { mutableStateOf("") }
    var showHeightResults by remember { mutableStateOf(false) }
    var heightResult by remember { mutableStateOf("") }
    var heightAspectRatioDecimal by remember { mutableStateOf("") }
    var heightAspectRatioWhole by remember { mutableStateOf("") }
    var heightNearestStandard by remember { mutableStateOf("") }
    var heightCalculatedWidth by remember { mutableStateOf("") }
    var heightDiagonal by remember { mutableStateOf("") }

    // Estados para Resize/Compare Calculator
    var resizeWidth1 by remember { mutableStateOf("") }
    var resizeHeight1 by remember { mutableStateOf("") }
    var resizeWidth2 by remember { mutableStateOf("") }
    var resizeHeight2 by remember { mutableStateOf("") }
    var showResizeResults by remember { mutableStateOf(false) }
    var resize1AspectRatioDecimal by remember { mutableStateOf("") }
    var resize1AspectRatioWhole by remember { mutableStateOf("") }
    var resize1NearestStandard by remember { mutableStateOf("") }
    var resize1Diagonal by remember { mutableStateOf("") }
    var resize2AspectRatioDecimal by remember { mutableStateOf("") }
    var resize2AspectRatioWhole by remember { mutableStateOf("") }
    var resize2NearestStandard by remember { mutableStateOf("") }
    var resize2Diagonal by remember { mutableStateOf("") }


    val unitOptions = listOf("pixels (px)", "inches (in)", "centimeters (cm)", "millimeters (mm)")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header rojo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFB85450))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Aspect Ratio Calculator",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Calculate dropdown - CORREGIDO
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Calculate:",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            var expanded by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = currentScreen.displayName,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                        .clickable { expanded = true }
                        .padding(12.dp)
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    CalculatorScreen.values().forEach { screen ->
                        DropdownMenuItem(
                            text = { Text(screen.displayName) },
                            onClick = {
                                currentScreen = screen
                                expanded = false
                                // Limpiar resultados al cambiar de pantalla
                                showResults = false
                                showWidthResults = false
                                width = ""
                                height = ""
                                aspectRatioWidth = ""
                                aspectRatioHeight = ""
                                heightForWidth = ""
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Contenido dinámico según la pantalla seleccionada
        when (currentScreen) {
            CalculatorScreen.ASPECT_RATIO -> {
                Z_U1_ALONSO_CEPEDA_JOSEMANUELContent(
                    width = width,
                    height = height,
                    selectedUnit = selectedUnit,
                    unitOptions = unitOptions,
                    showResults = showResults,
                    aspectRatioDecimal = aspectRatioDecimal,
                    aspectRatioWhole = aspectRatioWhole,
                    nearestStandard = nearestStandard,
                    calculatedWidth = calculatedWidth,
                    calculatedHeight = calculatedHeight,
                    diagonal = diagonal,
                    onWidthChange = { width = it },
                    onHeightChange = { height = it },
                    onUnitChange = { selectedUnit = it },
                    onCalculate = { w, h ->
                        val ratio = w / h
                        aspectRatioDecimal = "${round(ratio * 100) / 100}:1"

                        val gcd = findGCD(w.toInt(), h.toInt())
                        val wholeW = (w / gcd).toInt()
                        val wholeH = (h / gcd).toInt()
                        aspectRatioWhole = "$wholeW:$wholeH"

                        nearestStandard = findNearestStandardRatio(ratio)
                        calculatedWidth = "${w.toInt()} ${getUnitAbbreviation(selectedUnit)}"
                        calculatedHeight = "${h.toInt()} ${getUnitAbbreviation(selectedUnit)}"

                        val diagonalValue = sqrt(w * w + h * h)
                        diagonal = "${round(diagonalValue * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"

                        showResults = true
                    },
                    onClear = {
                        width = ""
                        height = ""
                        showResults = false
                    }
                )
            }
            CalculatorScreen.WIDTH -> {
                WidthCalculatorContent(
                    aspectRatioWidth = aspectRatioWidth,
                    aspectRatioHeight = aspectRatioHeight,
                    heightForWidth = heightForWidth,
                    selectedUnit = selectedUnit,
                    unitOptions = unitOptions,
                    showResults = showWidthResults,
                    widthResult = widthResult,
                    aspectRatioDecimal = widthAspectRatioDecimal,
                    aspectRatioWhole = widthAspectRatioWhole,
                    nearestStandard = widthNearestStandard,
                    calculatedHeight = widthCalculatedHeight,
                    diagonal = widthDiagonal,
                    onAspectRatioWidthChange = { aspectRatioWidth = it },
                    onAspectRatioHeightChange = { aspectRatioHeight = it },
                    onHeightChange = { heightForWidth = it },
                    onUnitChange = { selectedUnit = it },
                    onCalculate = { ratioW, ratioH, h ->
                        val ratio = ratioW / ratioH
                        val calculatedW = h * ratio

                        widthResult = "${round(calculatedW * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"
                        widthAspectRatioDecimal = "${round(ratio * 100) / 100}:1"

                        val gcd = findGCD(ratioW.toInt(), ratioH.toInt())
                        val wholeW = (ratioW / gcd).toInt()
                        val wholeH = (ratioH / gcd).toInt()
                        widthAspectRatioWhole = "$wholeW:$wholeH"

                        widthNearestStandard = findNearestStandardRatio(ratio)
                        widthCalculatedHeight = "${h.toInt()} ${getUnitAbbreviation(selectedUnit)}"

                        val diagonalValue = sqrt(calculatedW * calculatedW + h * h)
                        widthDiagonal = "${round(diagonalValue * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"

                        showWidthResults = true
                    },
                    onClear = {
                        aspectRatioWidth = ""
                        aspectRatioHeight = ""
                        heightForWidth = ""
                        showWidthResults = false
                    }
                )
            }


            CalculatorScreen.HEIGHT -> {
                HeightCalculatorContent(
                    aspectRatioWidth = heightAspectRatioWidth,
                    aspectRatioHeight = heightAspectRatioHeight,
                    widthForHeight = widthForHeight,
                    selectedUnit = selectedUnit,
                    unitOptions = unitOptions,
                    showResults = showHeightResults,
                    heightResult = heightResult,
                    aspectRatioDecimal = heightAspectRatioDecimal,
                    aspectRatioWhole = heightAspectRatioWhole,
                    nearestStandard = heightNearestStandard,
                    calculatedWidth = heightCalculatedWidth,
                    diagonal = heightDiagonal,
                    onAspectRatioWidthChange = { heightAspectRatioWidth = it },
                    onAspectRatioHeightChange = { heightAspectRatioHeight = it },
                    onWidthChange = { widthForHeight = it },
                    onUnitChange = { selectedUnit = it },
                    onCalculate = { ratioW, ratioH, w ->
                        val ratio = ratioW / ratioH
                        val calculatedH = w / ratio

                        heightResult = "${round(calculatedH * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"
                        heightAspectRatioDecimal = "${round(ratio * 100) / 100}:1"

                        val gcd = findGCD(ratioW.toInt(), ratioH.toInt())
                        val wholeW = (ratioW / gcd).toInt()
                        val wholeH = (ratioH / gcd).toInt()
                        heightAspectRatioWhole = "$wholeW:$wholeH"

                        heightNearestStandard = findNearestStandardRatio(ratio)
                        heightCalculatedWidth = "${w.toInt()} ${getUnitAbbreviation(selectedUnit)}"

                        val diagonalValue = sqrt(w * w + calculatedH * calculatedH)
                        heightDiagonal = "${round(diagonalValue * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"

                        showHeightResults = true
                    },
                    onClear = {
                        heightAspectRatioWidth = ""
                        heightAspectRatioHeight = ""
                        widthForHeight = ""
                        showHeightResults = false
                    }
                )
            }

            CalculatorScreen.RESIZE_COMPARE -> {
                ResizeCompareCalculatorContent(
                    width1 = resizeWidth1,
                    height1 = resizeHeight1,
                    width2 = resizeWidth2,
                    height2 = resizeHeight2,
                    selectedUnit = selectedUnit,
                    unitOptions = unitOptions,
                    showResults = showResizeResults,
                    aspectRatio1Decimal = resize1AspectRatioDecimal,
                    aspectRatio1Whole = resize1AspectRatioWhole,
                    nearestStandard1 = resize1NearestStandard,
                    diagonal1 = resize1Diagonal,
                    aspectRatio2Decimal = resize2AspectRatioDecimal,
                    aspectRatio2Whole = resize2AspectRatioWhole,
                    nearestStandard2 = resize2NearestStandard,
                    diagonal2 = resize2Diagonal,
                    onWidth1Change = { resizeWidth1 = it },
                    onHeight1Change = { resizeHeight1 = it },
                    onWidth2Change = { resizeWidth2 = it },
                    onHeight2Change = { resizeHeight2 = it },
                    onUnitChange = { selectedUnit = it },
                    onCalculate = { w1, h1, w2, h2 ->
                        // Cálculos para el primer conjunto
                        val ratio1 = w1 / h1
                        resize1AspectRatioDecimal = "${round(ratio1 * 100) / 100}:1"

                        val gcd1 = findGCD(w1.toInt(), h1.toInt())
                        val wholeW1 = (w1 / gcd1).toInt()
                        val wholeH1 = (h1 / gcd1).toInt()
                        resize1AspectRatioWhole = "$wholeW1:$wholeH1"

                        resize1NearestStandard = findNearestStandardRatio(ratio1)
                        val diagonalValue1 = sqrt(w1 * w1 + h1 * h1)
                        resize1Diagonal = "${round(diagonalValue1 * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"

                        // Cálculos para el segundo conjunto
                        val ratio2 = w2 / h2
                        resize2AspectRatioDecimal = "${round(ratio2 * 100) / 100}:1"

                        val gcd2 = findGCD(w2.toInt(), h2.toInt())
                        val wholeW2 = (w2 / gcd2).toInt()
                        val wholeH2 = (h2 / gcd2).toInt()
                        resize2AspectRatioWhole = "$wholeW2:$wholeH2"

                        resize2NearestStandard = findNearestStandardRatio(ratio2)
                        val diagonalValue2 = sqrt(w2 * w2 + h2 * h2)
                        resize2Diagonal = "${round(diagonalValue2 * 100) / 100} ${getUnitAbbreviation(selectedUnit)}"

                        showResizeResults = true
                    },
                    onClear = {
                        resizeWidth1 = ""
                        resizeHeight1 = ""
                        resizeWidth2 = ""
                        resizeHeight2 = ""
                        showResizeResults = false
                    }
                )
            }
        }
    }
}

@Composable
fun Z_U1_ALONSO_CEPEDA_JOSEMANUELContent(
    width: String,
    height: String,
    selectedUnit: String,
    unitOptions: List<String>,
    showResults: Boolean,
    aspectRatioDecimal: String,
    aspectRatioWhole: String,
    nearestStandard: String,
    calculatedWidth: String,
    calculatedHeight: String,
    diagonal: String,
    onWidthChange: (String) -> Unit,
    onHeightChange: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onCalculate: (Double, Double) -> Unit,
    onClear: () -> Unit
) {
    Column {
        // Width input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Width =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            OutlinedTextField(
                value = width,
                onValueChange = onWidthChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Height input
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Height =",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )
            OutlinedTextField(
                value = height,
                onValueChange = onHeightChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Units dropdown
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Units:",
                fontSize = 16.sp,
                modifier = Modifier.width(100.dp)
            )

            var expanded by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = selectedUnit,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                        .clickable { expanded = true }
                        .padding(12.dp)
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    unitOptions.forEach { unit ->
                        DropdownMenuItem(
                            text = { Text(unit) },
                            onClick = {
                                onUnitChange(unit)
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(
                onClick = onClear,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    if (width.isNotEmpty() && height.isNotEmpty()) {
                        val w = width.toDoubleOrNull()
                        val h = height.toDoubleOrNull()

                        if (w != null && h != null && w > 0 && h > 0) {
                            onCalculate(w, h)
                        }
                    }
                },
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Calculate")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Results
        if (showResults) {
            Text(
                text = "Answer:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Aspect Ratio",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = aspectRatioWhole,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "or $aspectRatioDecimal",
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tabla simple
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.Gray)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Text(
                    text = "Display",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(8.dp)
                )

                // Rows
                SimpleTableRow("Aspect Ratio actual", "$aspectRatioWhole or $aspectRatioDecimal")
                SimpleTableRow("Aspect Ratio nearest standard", nearestStandard)
                SimpleTableRow("Width", calculatedWidth)
                SimpleTableRow("Height", calculatedHeight)
                SimpleTableRow("Diagonal", diagonal)
            }
        }
    }
}

@Composable
fun SimpleTableRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, Color.Gray)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// Funciones de cálculo (sin cambios)
fun findGCD(a: Int, b: Int): Int {
    return if (b == 0) a else findGCD(b, a % b)
}

fun findNearestStandardRatio(ratio: Double): String {
    val standardRatios = mapOf(
        1.0 to "1:1",
        1.25 to "5:4",
        1.33 to "4:3",
        1.5 to "3:2",
        1.6 to "16:10",
        1.78 to "16:9",
        2.35 to "21:9"
    )

    var closestRatio = 1.0
    var smallestDifference = kotlin.math.abs(ratio - 1.0)

    for (standardRatio in standardRatios.keys) {
        val difference = kotlin.math.abs(ratio - standardRatio)
        if (difference < smallestDifference) {
            smallestDifference = difference
            closestRatio = standardRatio
        }
    }

    return standardRatios[closestRatio] ?: "1:1"
}

fun getUnitAbbreviation(unit: String): String {
    return when (unit) {
        "pixels (px)" -> "px"
        "inches (in)" -> "in"
        "centimeters (cm)" -> "cm"
        "millimeters (mm)" -> "mm"
        else -> "px"
    }
}

@Preview(showBackground = true)
@Composable
fun Z_U1_ALONSO_CEPEDA_JOSEMANUELPreview() {
    Z_U1_ALONSO_CEPEDA_JOSEMANUELTheme {
        Z_U1_ALONSO_CEPEDA_JOSEMANUELApp()
    }
}