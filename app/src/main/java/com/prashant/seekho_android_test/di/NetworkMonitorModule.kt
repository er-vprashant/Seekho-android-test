package com.prashant.seekho_android_test.di

import android.content.Context
import com.prashant.seekho_android_test.data.network.ConnectivityNetworkMonitor
import com.prashant.seekho_android_test.domain.network.NetworkMonitor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkMonitorModule {

    @Provides
    @Singleton
    fun provideNetworkMonitor(
        @ApplicationContext context: Context
    ): NetworkMonitor = ConnectivityNetworkMonitor(context)
}
