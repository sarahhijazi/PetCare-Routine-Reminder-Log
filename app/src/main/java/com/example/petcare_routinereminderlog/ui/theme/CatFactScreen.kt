
package com.example.petcare_routinereminderlog.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.petcare_routinereminderlog.CatFactViewModel

private val Cream = Color(0xFFFAF8F2)
private val Sage = Color(0xFF879B80)
private val DarkGreen = Color(0xFF405746)
private val Beige = Color(0xFFEDE8DC)
private val Charcoal = Color(0xFF303A32)
private val SoftRed = Color(0xFFB45D55)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatFactScreen(
    onBack: () -> Unit,
    catFactViewModel: CatFactViewModel = viewModel()
) {
    val uiState by catFactViewModel.uiState
        .collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        catFactViewModel.fetchCatFact()
    }

    Scaffold(
        containerColor = Cream,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Cat Facts 🐱",
                        color = DarkGreen,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text(
                            text = "Back",
                            color = DarkGreen
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Cream
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "A Little Cat Knowledge",
                style = MaterialTheme.typography.headlineSmall,
                color = DarkGreen
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Discover something new about your furry friends!",
                style = MaterialTheme.typography.bodyMedium,
                color = Charcoal
            )

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "🐾",
                        style = MaterialTheme.typography.displayMedium
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    when {
                        uiState.isLoading -> {

                            CircularProgressIndicator(
                                color = Sage
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Finding a fun cat fact...",
                                color = Charcoal
                            )
                        }

                        uiState.error != null -> {

                            Text(
                                text = "Oops! Something went wrong.",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftRed
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = uiState.error!!,
                                color = Charcoal,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        uiState.fact.isNotEmpty() -> {

                            Text(
                                text = uiState.fact,
                                color = Charcoal,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }

                        else -> {
                            Text(
                                text = "Your next cat fact is waiting!",
                                color = Charcoal
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    catFactViewModel.fetchCatFact()
                },
                enabled = !uiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkGreen,
                    contentColor = Color.White,
                    disabledContainerColor = Beige,
                    disabledContentColor = Charcoal
                )
            ) {
                Text(
                    text = "Get Another Fact",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Because every cat has a story 🐱",
                color = Sage,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
