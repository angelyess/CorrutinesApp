package com.example.corrutinesapp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.corrutinesapp.ui.theme.CorrutinesAppTheme
import com.example.corrutinesapp.viewmodel.MainViewModel

@Composable
fun CorrutinesApp(mainVM: MainViewModel, modifier: Modifier = Modifier) {

    var changeColor by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Button(
            onClick = {
            changeColor = !changeColor
        },
            colors = ButtonDefaults.buttonColors(
                if (changeColor) Color.Blue else Color.Red

            )
        ) {
            Text(text = stringResource(R.string.cambio_de_color))
        }
        Spacer(modifier = Modifier.height(30.dp))
        // Contadores
        Text(text = "Contador 1: ${mainVM.countTime1} [s]")
        Text(text = "Contador 2: ${mainVM.countTime2} [s]")
        Spacer(modifier = Modifier.height(30.dp))
        Spacer(modifier = Modifier.height(30.dp))
        //Text(text= mainVM.resultState)
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = {
            mainVM.fetchData()
        }) {
            Text(text = stringResource(R.string.realizar_consulta))
        }
        // Botón para Cancelar ambos contadores
        Button(
            onClick = { mainVM.cancelarContadores() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text(text = "Cancelar Procesos")
        }
    }

}

/*@Preview(showBackground = true)
@Composable
fun CorrutinesAppPreview() {
    CorrutinesAppTheme(darkTheme = false) {

    }
}*/