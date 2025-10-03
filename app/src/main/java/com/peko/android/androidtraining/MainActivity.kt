package com.peko.android.androidtraining

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.peko.android.androidtraining.presentation.add_edit_task.AddEditTaskScreen
import com.peko.android.androidtraining.presentation.task_list.TaskListScreen
import com.peko.android.androidtraining.ui.theme.AndroidTrainingTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * メインのActivity
 * @AndroidEntryPointでHiltによるDIを有効化
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidTrainingTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "task_list"
                ) {
                    composable("task_list") {
                        TaskListScreen(
                            onNavigateToAddTask = {
                                navController.navigate("add_task")
                            }
                        )
                    }

                    composable("add_task") {
                        AddEditTaskScreen(
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
