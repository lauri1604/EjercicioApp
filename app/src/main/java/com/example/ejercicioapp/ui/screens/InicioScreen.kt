package com.example.ejercicioapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicioapp.R
import com.example.ejercicioapp.theme.EjercicioAppTheme

@Composable
fun InicioScreen(
    modifier: Modifier = Modifier, minutos: Int, onReiniciarMinutos: () -> Unit,
    onResumen: () -> Unit, onAñadir10Minutos: () -> Unit
) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.control_de_ejercicio), fontSize = 30.sp)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.minutos_de_ejercicio)} $minutos", fontSize = 27.sp)
        Spacer(modifier = modifier.height(12.dp))
        Button(onClick = onAñadir10Minutos) {
            Text(text = stringResource(R.string.añadir_10_minutos), fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onClick = onReiniciarMinutos) {
            Text(text = stringResource(R.string.reiniciar), fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onClick = onResumen) {
            Text(text = stringResource(R.string.ver_resumen), fontSize = 24.sp)
        }

    }
}

@Preview(name = "InicioScreen", showBackground = true)
@Composable
private fun InicioScreenPreview() {
    EjercicioAppTheme {
        InicioScreen(
            minutos = 0, onAñadir10Minutos = {}, onReiniciarMinutos = {}, onResumen = {})
    }
}