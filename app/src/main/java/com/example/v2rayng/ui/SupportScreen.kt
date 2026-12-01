package com.example.v2rayng.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SupportScreen(viewModel: MainViewModel) {
    var inputText by remember { mutableStateOf("") }
    val messages = viewModel.supportMessages
    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        viewModel.refreshNewsAndSupport()
        viewModel.markSupportRead()
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            viewModel.markSupportRead()
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    if (viewModel.showSupportClearDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissSupportClearDialog() },
            icon = {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = {
                Text("Очистка чата", fontWeight = FontWeight.Bold)
            },
            text = {
                Text("Чат будет очищен в приложении, вы уверены?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.clearSupportChatLocal()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Да")
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { viewModel.dismissSupportClearDialog() }
                ) {
                    Text("Нет")
                }
            },
            shape = RoundedCornerShape(24.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 4.dp, vertical = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (messages.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Задайте вопрос поддержке, и администратор ответит вам здесь.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(messages) { msg ->
                        val isAdmin = msg.isAdmin
                        val align = if (isAdmin) Alignment.Start else Alignment.End
                        val bubbleColor = if (isAdmin) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary
                        val textColor = if (isAdmin) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimary

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = align
                        ) {
                            Surface(
                                shape = RoundedCornerShape(
                                    topStart = 16.dp,
                                    topEnd = 16.dp,
                                    bottomStart = if (isAdmin) 4.dp else 16.dp,
                                    bottomEnd = if (isAdmin) 16.dp else 4.dp
                                ),
                                color = bubbleColor,
                                modifier = Modifier.widthIn(max = 280.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = if (isAdmin) "Поддержка" else "Я",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isAdmin) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = msg.message,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = textColor,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("Введите сообщение...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                maxLines = 3
            )
            IconButton(
                onClick = {
                    if (inputText.isNotBlank()) {
                        viewModel.sendSupportMessage(inputText.trim())
                        inputText = ""
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview
@Composable
fun SupportScreenPreview() {
    com.example.v2rayng.ui.theme.AetherTheme {
        Surface {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    com.example.v2rayng.data.SupportMessage(1, "Здравствуйте! Чем могу помочь?", true, System.currentTimeMillis()),
                    com.example.v2rayng.data.SupportMessage(2, "Привет, 123", false, System.currentTimeMillis()),
                    com.example.v2rayng.data.SupportMessage(3, "Re", true, System.currentTimeMillis()),
                    com.example.v2rayng.data.SupportMessage(4, "123", false, System.currentTimeMillis())
                ).forEach { msg ->
                    val isAdmin = msg.isAdmin
                    val align = if (isAdmin) Alignment.Start else Alignment.End
                    val bubbleColor = if (isAdmin) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary
                    val textColor = if (isAdmin) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimary

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = align
                    ) {
                        Surface(
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (isAdmin) 4.dp else 16.dp,
                                bottomEnd = if (isAdmin) 16.dp else 4.dp
                            ),
                            color = bubbleColor,
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (isAdmin) "Поддержка" else "Я",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isAdmin) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = msg.message,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = textColor,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
