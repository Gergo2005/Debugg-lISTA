package com.example.debuggeasy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    ShoppingApp()
                }
            }
        }
    }
}


@Composable
fun ShoppingApp() {
    var itemText = remember { mutableStateOf("") }
    var shoppingList = remember { mutableStateListOf<String>() }
    var message = remember { mutableStateOf("Üdv a Bevásárlólistában!") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bevásárlólista", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedTextField(
                value = itemText.value,
                onValueChange = { newValue -> itemText.value = newValue },
                label = { Text("Új tétel") },
                modifier = Modifier.weight(0.7f)
            )
            Button(
                onClick = {
                    if (itemText.value.isEmpty()) {
                        message.value = "Írj be valamit!"
                    } else {
                        shoppingList.add(itemText.value)
                        message.value = "Hozzáadva: ${itemText.value}"
                        itemText.value = ""
                    }
                },
                modifier = Modifier.weight(0.3f)
            ) {
                Text("Hozzáadás")
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(message.value)

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            items(shoppingList) { item ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item, style = MaterialTheme.typography.bodyLarge)
                    Button(onClick = {
                        shoppingList.remove(item)
                        message.value = "Törölve: $item"
                    }) {
                        Text("Törlés")
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                shoppingList.clear()
                message.value = "Minden törölve"
            },
            enabled = shoppingList.isNotEmpty()
        ) {
            Text("Mindent töröl")
        }

        Spacer(Modifier.height(16.dp))

        Text("Összesen ${shoppingList.size} elem van a listában")
    }
}
