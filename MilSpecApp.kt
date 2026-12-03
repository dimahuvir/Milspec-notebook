package com.devnotebook.milspec

import android.app.Application
import com.devnotebook.milspec.data.AppDatabase
import com.devnotebook.milspec.data.AppDatabaseProvider

class MilSpecApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppDatabaseProvider.init(this)
    }
}
