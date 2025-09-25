package com.example.myapplication

import android.app.Application
import android.app.Activity
import androidx.compose.ui.platform.LocalContext
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.biocatch.client.android.sdk.contract.ExtendedOptions
import com.example.myapplication.SDKManager.SDK_TAG
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startBioCatch()


        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    topBar = {
                        AppBar(
                            "title",
                        )
                    },

                    ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                            .fillMaxSize()
                    ) {

                        Spacer(modifier = Modifier.size(20.dp))

                        SimpleTextField()

                        Spacer(modifier = Modifier.size(20.dp))


                        Spacer(modifier = Modifier.size(20.dp))


                        Button(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            onClick = {
                                // STOP BC
                            },
                        ) {
                            Text(
                                text = "Turn off Bio Catch",
                            )
                        }

                        Button(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            onClick = {
                                //START BC
                            },
                        ) {
                            Text(
                                text = "Turn on Bio Catch",
                            )
                        }

                    }
                }
            }
        }
    }

    private fun startBioCatch() {

        var serverUrl = "https://wup-4ff4f23f.eu.v2.we-stats.com"
        var customerID = "dummy"
        val csid = UUID.randomUUID().toString()
        val extendedOptions = ExtendedOptions()
        serverUrl = "https://wup-lizzietest.eu.v2.customers.biocatch.com"
        customerID = "lizzietest"
        Log.d(SDK_TAG, "csid: $csid")


        SDKManager.start(
            serverUrl!!,
            customerID!!,
            this.applicationContext as Application,
            csid = csid,
            extendedOptions = extendedOptions
        )
    }

    @Composable
    fun SimpleTextField(modifier: Modifier = Modifier) {
        var text by remember { mutableStateOf(TextFieldValue("")) }

        Column {
            TextField(
                value = text,
                onValueChange = { newText -> text = newText },
                label = { Text("Text field") }
            )

            Spacer(modifier = Modifier.size(20.dp))
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AppBar(
        title: String,
        modifier: Modifier = Modifier,
    ) {
        val context = LocalActivity.current
        TopAppBar(
            title = { Text(title) },
            navigationIcon = {
                IconButton(
                    onClick = { context?.finish() }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "abc"
                    )
                }
            }
        )
    }
}



