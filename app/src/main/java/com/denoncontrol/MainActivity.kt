package com.denoncontrol

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.preference.PreferenceManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    
    private lateinit var denonController: DenonController
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this)
        val ipAddress = sharedPreferences.getString("ip_address", "192.168.68.78") ?: "192.168.68.78"
        denonController = DenonController(ipAddress)
        
        setupButtons()
    }
    
    override fun onResume() {
        super.onResume()
        val ipAddress = sharedPreferences.getString("ip_address", "192.168.68.78") ?: "192.168.68.78"
        denonController.updateIpAddress(ipAddress)
    }
    
    private fun setupButtons() {
        findViewById<Button>(R.id.btnPowerOn).setOnClickListener {
            sendCommand { denonController.powerOn() }
        }
        
        findViewById<Button>(R.id.btnPowerOff).setOnClickListener {
            sendCommand { denonController.powerOff() }
        }
        
        findViewById<Button>(R.id.btnVolumeUp).setOnClickListener {
            sendCommand { denonController.volumeUp() }
        }
        
        findViewById<Button>(R.id.btnVolumeDown).setOnClickListener {
            sendCommand { denonController.volumeDown() }
        }
        
        findViewById<Button>(R.id.btnInputCBL).setOnClickListener {
            sendCommand { denonController.selectInputCBL() }
        }
        
        findViewById<Button>(R.id.btnInputDVD).setOnClickListener {
            sendCommand { denonController.selectInputDVD() }
        }
        
        findViewById<Button>(R.id.btnSettings).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun sendCommand(command: suspend () -> Boolean) {
        lifecycleScope.launch {
            val success = command()
            if (!success) {
                Toast.makeText(this@MainActivity, getString(R.string.connection_error), Toast.LENGTH_SHORT).show()
            }
        }
    }
}