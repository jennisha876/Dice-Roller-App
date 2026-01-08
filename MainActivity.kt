// Package containing the DiceRoller application components
package com.example.diceroller

//Import necessary components
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.diceroller.ui.theme.DiceRollerTheme
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DiceRollerTheme {
                DiceRollerApp()
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun DiceRollerApp() {
        var diceResults by remember { mutableStateOf(Pair(1, 1)) }
        DiceWithButtonAndImage(
            diceResults = diceResults,
            setDiceResults = { newDiceResults -> diceResults = newDiceResults }
        )
    }

    @Composable
    fun DiceWithButtonAndImage(
        diceResults: Pair<Int, Int>,
        setDiceResults: (Pair<Int, Int>) -> Unit,
        modifier: Modifier = Modifier
    ) {
        // Column for displaying the dice
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row for displaying the dice side by side
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Images of the dice
                Image(
                    painter = painterResource(
                        id = when (diceResults.first) {
                            1 -> R.drawable.dice_1
                            2 -> R.drawable.dice_2
                            3 -> R.drawable.dice_3
                            4 -> R.drawable.dice_4
                            5 -> R.drawable.dice_5
                            else -> R.drawable.dice_6
                        }
                    ),
                    contentDescription = diceResults.first.toString(),
                    modifier = Modifier.size(100.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Image(
                    painter = painterResource(
                        id = when (diceResults.second) {
                            1 -> R.drawable.dice_1
                            2 -> R.drawable.dice_2
                            3 -> R.drawable.dice_3
                            4 -> R.drawable.dice_4
                            5 -> R.drawable.dice_5
                            else -> R.drawable.dice_6
                        }
                    ),
                    contentDescription = diceResults.second.toString(),
                    modifier = Modifier.size(100.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            // Button for rolling the dice
            Button(onClick = {
                // Generate new random dice results
                val newDiceResults = Pair(Random.nextInt(1, 7), Random.nextInt(1, 7))
                // Call the function to update diceResults
                setDiceResults(newDiceResults)
            }) {
                Text(stringResource(R.string.roll))
            }
        }
    }
}
