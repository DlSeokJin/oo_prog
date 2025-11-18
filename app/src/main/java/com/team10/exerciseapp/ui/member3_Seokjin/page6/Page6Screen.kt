package com.team10.exerciseapp.ui.member3_Seokjin.page6

import android.R.attr.fontWeight
import android.R.attr.navigationIcon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.team10.exerciseapp.data.model.Exercise
import com.team10.exerciseapp.ui.common.BottomNavigationBar
import com.team10.exerciseapp.ui.common.CommonTopBar
import com.team10.exerciseapp.ui.common.PrimaryBlue
import com.team10.exerciseapp.ui.common.LightGray
import com.team10.exerciseapp.ui.common.TextGray

/**
 * 팀원 3 - Page 6 화면
 * Figma 디자인: 루틴 상세 정보 화면
 * MVVM 패턴 적용
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Page6Screen(
    viewModel: Page6ViewModel = viewModel(),
    routineId: Int,
    onNavigate: (String) -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    LaunchedEffect(routineId) {
        viewModel.loadRoutineDetail(routineId)
    }
    val uiState by viewModel.uiState.collectAsState()
    val routine = uiState.routine

    Scaffold(
        topBar = {
            CommonTopBar(
                title = routine?.name ?: "루틴 상세",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            BottomNavigationBar(
                currentRoute = "page6",
                onNavigate = onNavigate
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (routine != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(LightGray)
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // 루틴 설명
                item {
                    Text(
                        text = routine.description,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }

                // 운동 목록 헤더
                item {
                    Text(
                        text = "운동 목록",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                // 운동 목록 표시
                items(routine.exercises) { exercise ->
                    ExerciseListItem(exercise = exercise)
                }

                // 루틴 시작하기 버튼
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { onNavigate("page2") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryBlue
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "이 루틴 시작하기",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

    }
}

@Composable
fun ExerciseListItem(exercise: Exercise) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = exercise.emoji.ifEmpty { "💪" },
                fontSize = 32.sp,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = exercise.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "${exercise.category.displayName} | ${exercise.difficulty.firstOrNull()?.displayName ?: "정보 없음"}",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Page6ScreenPreview() {
    Page6Screen(routineId = 1)
}
