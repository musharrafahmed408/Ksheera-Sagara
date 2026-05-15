package com.ksheerasagara.ui.screen.expense

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ksheerasagara.ui.screen.expense.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    viewModel: ExpenseViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cows by viewModel.cows.collectAsState()
    var catExpanded by remember { mutableStateOf(false) }
    var cowExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log Expense") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = { viewModel.saveExpense(onBack) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                enabled = viewModel.amount.isNotEmpty()
            ) {
                Text("Save Expense")
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Category Selection
            ExposedDropdownMenuBox(
                expanded = catExpanded,
                onExpandedChange = { catExpanded = !catExpanded }
            ) {
                OutlinedTextField(
                    value = viewModel.category,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = catExpanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable, true).fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = catExpanded,
                    onDismissRequest = { catExpanded = false }
                ) {
                    viewModel.categories.forEach { cat ->
                        DropdownMenuItem(
                            text = { Text(cat) },
                            onClick = {
                                viewModel.category = cat
                                catExpanded = false
                            }
                        )
                    }
                }
            }

            // Cow Selection (Optional for expense)
            ExposedDropdownMenuBox(
                expanded = cowExpanded,
                onExpandedChange = { cowExpanded = !cowExpanded }
            ) {
                OutlinedTextField(
                    value = cows.find { it.id == viewModel.selectedCowId }?.name ?: "General (No Specific Cow)",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Associated Cow (Optional)") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = cowExpanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable, true).fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = cowExpanded,
                    onDismissRequest = { cowExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("General (No Specific Cow)") },
                        onClick = {
                            viewModel.selectedCowId = null
                            cowExpanded = false
                        }
                    )
                    cows.forEach { cow ->
                        DropdownMenuItem(
                            text = { Text(cow.name) },
                            onClick = {
                                viewModel.selectedCowId = cow.id
                                cowExpanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = viewModel.amount,
                onValueChange = { viewModel.amount = it },
                label = { Text("Amount") },
                prefix = { Text("₹") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.description,
                onValueChange = { viewModel.description = it },
                label = { Text("Description (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
        }
    }
}
