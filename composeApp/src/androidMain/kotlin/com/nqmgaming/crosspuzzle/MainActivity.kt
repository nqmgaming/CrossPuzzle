package com.nqmgaming.crosspuzzle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PuzzleApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PuzzleApp() {
    var target by remember { mutableStateOf("") }
    var guess by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<List<String>>(emptyList()) }

    val puzzleCore = remember { PuzzleCore() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("CrossPuzzle") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = target,
                onValueChange = { target = it.uppercase() },
                label = { Text("Target word") },
                singleLine = true
            )

            OutlinedTextField(
                value = guess,
                onValueChange = { guess = it.uppercase() },
                label = { Text("Your guess") },
                singleLine = true
            )

            Button(
                onClick = {
                    if (target.isNotEmpty() && guess.isNotEmpty()) {
                        result = puzzleCore.evaluateGuess(target, guess)
                            .map { it.name }
                    }
                }
            ) {
                Text("Evaluate")
            }

            if (result.isNotEmpty()) {
                Text("Result: ${result.joinToString(", ")}")
            }
        }
    }
}
