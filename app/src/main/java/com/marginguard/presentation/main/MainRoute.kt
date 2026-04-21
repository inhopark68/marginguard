package com.marginguard.presentation.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.marginguard.navigation.AppRoute

@Composable
fun MainRoute(
    navController: NavHostController
) {
    Scaffold(
        containerColor = Color.White
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Text("Margin Guard 홈", color = Color.Black)

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("빠른 이동", color = Color.Black)

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = {
                                    navController.navigate(AppRoute.PositionList.route)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("포지션")
                            }

                            Button(
                                onClick = {
                                    navController.navigate(AppRoute.StrategyList.route)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("전략")
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = {
                                    navController.navigate(AppRoute.PositionEditor.createRoute(null))
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("포지션 추가")
                            }

                            Button(
                                onClick = {
                                    navController.navigate(AppRoute.Settings.route)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("설정")
                            }
                        }
                    }
                }
            }
        }
    }
}