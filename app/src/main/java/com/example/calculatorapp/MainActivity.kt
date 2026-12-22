package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────
// Pure Kotlin math engine — zero external libraries needed
// Handles +  -  *  /  % with correct operator precedence
// ─────────────────────────────────────────────────────────

private fun evaluateExpression(expression: String): Double {
    val tokens = tokenize(expression.trim())
    val mutableTokens = tokens.toMutableList()
    val result = parseAddSub(mutableTokens)
    if (mutableTokens.isNotEmpty()) {
        throw IllegalArgumentException("Unexpected input")
    }
    return result
}

private fun tokenize(expr: String): List<String> {
    val tokens = mutableListOf<String>()
    var i = 0
    while (i < expr.length) {
        val ch = expr[i]
        when {
            ch.isWhitespace() -> i++
            ch.isDigit() || ch == '.' -> {
                val start = i
                while (i < expr.length && (expr[i].isDigit() || expr[i] == '.')) i++
                tokens.add(expr.substring(start, i))
            }
            ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%' -> {
                tokens.add(ch.toString())
                i++
            }
            else -> i++
        }
    }
    return tokens
}

private fun parseAddSub(tokens: MutableList<String>): Double {
    var result = parseMulDiv(tokens)
    while (tokens.isNotEmpty() && (tokens[0] == "+" || tokens[0] == "-")) {
        val op = tokens.removeAt(0)
        val right = parseMulDiv(tokens)
        result = if (op == "+") result + right else result - right
    }
    return result
}

private fun parseMulDiv(tokens: MutableList<String>): Double {
    var result = parseNumber(tokens)
    while (tokens.isNotEmpty() &&
        (tokens[0] == "*" || tokens[0] == "/" || tokens[0] == "%")
    ) {
        val op = tokens.removeAt(0)
        val right = parseNumber(tokens)
        result = when (op) {
            "*" -> result * right
            "/" -> {
                if (right == 0.0) throw ArithmeticException("Division by zero")
                result / right
            }
            "%" -> result % right
            else -> result
        }
    }
    return result
}

private fun parseNumber(tokens: MutableList<String>): Double {
    if (tokens.isEmpty()) throw IllegalArgumentException("Expected a number")
    return tokens.removeAt(0).toDoubleOrNull()
        ?: throw IllegalArgumentException("Invalid number")
}

// ─────────────────────────────────────────────────────────
// UI Composables
// ─────────────────────────────────────────────────────────

@Composable
fun CalculatorScreen() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .padding(16.dp),
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = input,
            color = Color.White,
            fontSize = 48.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .weight(1f)
        )

        Text(
            text = result,
            color = Color.LightGray,
            fontSize = 32.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            CalculatorButtonRow(
                buttons = listOf("C", "DEL", "%", "/"),
                buttonColors = listOf(
                    Color(0xFFFFA500), Color(0xFFFFA500),
                    Color(0xFFFFA500), Color(0xFFFFA500)
                )
            ) { handleButtonClick(it, input, { v -> input = v }, { v -> result = v }) }

            CalculatorButtonRow(
                buttons = listOf("7", "8", "9", "*"),
                buttonColors = listOf(
                    Color.Gray, Color.Gray, Color.Gray, Color(0xFFFFA500)
                )
            ) { handleButtonClick(it, input, { v -> input = v }, { v -> result = v }) }

            CalculatorButtonRow(
                buttons = listOf("4", "5", "6", "-"),
                buttonColors = listOf(
                    Color.Gray, Color.Gray, Color.Gray, Color(0xFFFFA500)
                )
            ) { handleButtonClick(it, input, { v -> input = v }, { v -> result = v }) }

            CalculatorButtonRow(
                buttons = listOf("1", "2", "3", "+"),
                buttonColors = listOf(
                    Color.Gray, Color.Gray, Color.Gray, Color(0xFFFFA500)
                )
            ) { handleButtonClick(it, input, { v -> input = v }, { v -> result = v }) }

            CalculatorButtonRow(
                buttons = listOf("0", ".", "="),
                buttonColors = listOf(
                    Color.Gray, Color.Gray, Color(0xFFFFA500)
                )
            ) { handleButtonClick(it, input, { v -> input = v }, { v -> result = v }) }
        }
    }
}

@Composable
fun CalculatorButtonRow(
    buttons: List<String>,
    buttonColors: List<Color>,
    onButtonClick: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        buttons.forEachIndexed { index, text ->
            CalculatorButton(
                text = text,
                color = buttonColors[index],
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .padding(4.dp)
            ) {
                onButtonClick(text)
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 32.sp
            )
        }
    }
}

fun handleButtonClick(
    buttonText: String,
    currentInput: String,
    updateInput: (String) -> Unit,
    updateResult: (String) -> Unit
) {
    when (buttonText) {
        "C" -> {
            updateInput("")
            updateResult("")
        }
        "DEL" -> {
            if (currentInput.isNotEmpty()) {
                updateInput(currentInput.dropLast(1))
            }
            updateResult("")
        }
        "=" -> {
            try {
                val calculatedValue = evaluateExpression(currentInput)
                val formattedResult = if (calculatedValue % 1.0 == 0.0) {
                    calculatedValue.toLong().toString()
                } else {
                    calculatedValue.toString()
                }
                updateResult(formattedResult)
                updateInput(formattedResult)
            } catch (e: ArithmeticException) {
                updateResult("Can't divide by zero")
            } catch (e: Exception) {
                updateResult("Error")
            }
        }
        else -> {
            if (buttonText == "." && currentInput.contains(".")) return
            updateInput(currentInput + buttonText)
            updateResult("")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    CalculatorAppTheme {
        CalculatorScreen()
    }
}