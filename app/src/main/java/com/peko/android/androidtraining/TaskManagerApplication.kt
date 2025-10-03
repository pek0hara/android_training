package com.peko.android.androidtraining

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Applicationクラス
 * HiltでDIを初期化するために@HiltAndroidAppアノテーションを付与
 */
@HiltAndroidApp
class TaskManagerApplication : Application()
