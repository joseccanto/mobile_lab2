package com.labo2.sensormonitorpro.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.labo2.sensormonitorpro.model.getReading
import com.labo2.sensormonitorpro.viewmodel.SensorViewModel
import com.labo2.sensormonitorpro.viewmodel.UIState

@Composable
fun SensorScreen ( viewModel : SensorViewModel = viewModel () ){
    val state by viewModel . uiState . collectAsState ()

    Box (
        modifier = Modifier . fillMaxSize () . padding (16. dp ) ,
        contentAlignment = Alignment . Center
    ) {
        when (val s = state) {
            is UIState . Loading -> CircularProgressIndicator ()
            is UIState . Error -> Text (
                text = " Error : ${s. message }",
                color = MaterialTheme . colorScheme . error
            )
            is UIState . Success -> LazyColumn (
                verticalArrangement = Arrangement . spacedBy (12. dp ) ,
                modifier = Modifier . fillMaxWidth ()
            ) {
                items ( s . sensors ) { sensor ->
                    Card ( modifier = Modifier . fillMaxWidth () ) {
                        Column ( modifier = Modifier . padding (16. dp ) ) {
                            Text (
                                text = sensor . label ,
                                fontWeight = FontWeight . Bold ,
                                style = MaterialTheme . typography .
                                titleMedium
                            )
                            Spacer ( modifier = Modifier . height (4. dp ) )
                            Text (
                                text = sensor . getReading () ,
                                style = MaterialTheme . typography .
                                headlineSmall
                            )
                        }
                    }
                }
            }
        }
    }



}