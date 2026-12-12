package com.example.gamebacklog

import android.app.Application
import com.example.gamebacklog.data.local.GameJsonDataSource
import com.example.gamebacklog.data.repository.GameRepositoryImpl
import com.example.gamebacklog.domain.repository.GameRepository

class GameApplication : Application() {
    val repository: GameRepository by lazy {
        GameRepositoryImpl(GameJsonDataSource(this))
    }
}
