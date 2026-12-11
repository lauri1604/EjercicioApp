package com.example.ejercicioapp.ui.screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicioapp.R

@Composable
fun ResumenScreen(modifier: Modifier = Modifier, minutos: Int, onVolver: () -> Unit) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.resumen), style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.minutos_realizados)} $minutos", fontSize = 30.sp)
        Spacer(modifier = modifier.height(16.dp))
        Text(stringResource(R.string.nivel_de_ejercicio), fontSize = 24.sp)
        val nivel = when {
            minutos < 30 -> stringResource(R.string.bajo)
            minutos in 30..59 -> stringResource(R.string.medio)
            else -> stringResource(R.string.alto)
        }
        Text("${stringResource(R.string.nivel_de_ejercicio)} $nivel",
            fontSize = 24.sp
        )
        Spacer(modifier = modifier.height(16.dp))
        Button(onClick = onVolver) {
            Text(text = "Volver")
        }
    }
}

@Preview(name = "ResumenScreen", showBackground = true)
@Composable
private fun ResumenScreenPreview(minutos: Int = 0) {
    ResumenScreen(minutos = minutos, onVolver = {})
}