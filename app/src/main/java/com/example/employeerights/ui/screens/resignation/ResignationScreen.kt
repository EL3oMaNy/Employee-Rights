package com.example.employeerights.ui.screens.resignation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.employeerights.ui.components.AppBottomNavigationBar

@Composable
fun ResignationScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "لم تضاف بعد"
            )
        }

        AppBottomNavigationBar(
            navController = navController,
            currentRoute = "leaves"
        )
    }
}