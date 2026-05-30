package com.pharmagest.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.pharmagest.app.databinding.ActivityMainBinding
import com.pharmagest.app.ui.auth.LoginActivity
import com.pharmagest.app.ui.dashboard.DashboardFragment
import com.pharmagest.app.ui.medicament.MedicamentListFragment
import com.pharmagest.app.utils.SessionManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        lifecycleScope.launch {
            val loggedIn = sessionManager.isLoggedIn()
            if (!loggedIn) {
                startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                finish()
                return@launch
            }
            setupNavigation()
        }
    }

    private fun setupNavigation() {
        loadFragment(DashboardFragment())

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    loadFragment(DashboardFragment())
                    true
                }
                R.id.nav_produits -> {
                    loadFragment(MedicamentListFragment())
                    true
                }
                R.id.nav_ventes -> {
                    // VentesFragment à ajouter plus tard
                    true
                }
                R.id.nav_achats -> {
                    // AchatsFragment à ajouter plus tard
                    true
                }
                else -> false
            }
        }
    }

    fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }
}