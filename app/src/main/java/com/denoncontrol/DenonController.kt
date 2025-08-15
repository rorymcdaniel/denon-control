package com.denoncontrol

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

class DenonController(private var ipAddress: String) {
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(5, TimeUnit.SECONDS)
        .build()
    
    fun updateIpAddress(newIpAddress: String) {
        ipAddress = newIpAddress
    }
    
    suspend fun sendCommand(command: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val url = "http://$ipAddress/MainZone/index.put.asp?cmd0=$command"
                val request = Request.Builder()
                    .url(url)
                    .build()
                
                val response = client.newCall(request).execute()
                response.isSuccessful
            } catch (e: IOException) {
                false
            }
        }
    }
    
    suspend fun powerOn(): Boolean {
        return sendCommand("PutZone_OnOff/ON")
    }
    
    suspend fun powerOff(): Boolean {
        return sendCommand("PutZone_OnOff/OFF")
    }
    
    suspend fun volumeUp(): Boolean {
        return sendCommand("PutMasterVolumeBtn/%3E")
    }
    
    suspend fun volumeDown(): Boolean {
        return sendCommand("PutMasterVolumeBtn/%3C")
    }
    
    suspend fun selectInputCBL(): Boolean {
        return sendCommand("PutZone_InputFunction%2FSAT%2FCBL")
    }
    
    suspend fun selectInputDVD(): Boolean {
        return sendCommand("PutZone_InputFunction%2FDVD")
    }
}