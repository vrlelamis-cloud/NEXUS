package com.nexus.app

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nexus.app.ui.AvatarFragment
import com.nexus.app.ui.DashboardFragment
import com.nexus.app.ui.DiagnosticFragment
import com.nexus.app.ui.HousingFragment
import com.nexus.app.ui.IncomeFragment
import com.nexus.app.ui.WelcomeFragment
import com.nexus.app.data.UserState

class MainActivity : AppCompatActivity() {

    lateinit var userState: UserState
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var container: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userState = UserState() // TODO: load from SharedPreferences / DataStore

        bottomNav = findViewById(R.id.bottom_nav)
        container = findViewById(R.id.fragment_container)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    if (userState.diagnosticCompleted) {
                        openFragment(DashboardFragment())
                    } else {
                        openFragment(WelcomeFragment())
                    }
                    true
                }
                R.id.nav_housing -> {
                    openFragment(HousingFragment())
                    true
                }
                R.id.nav_income -> {
                    openFragment(IncomeFragment())
                    true
                }
                R.id.nav_avatar -> {
                    openFragment(AvatarFragment())
                    true
                }
                else -> false
            }
        }

        // Start
        if (userState.diagnosticCompleted) {
            bottomNav.selectedItemId = R.id.nav_home
            openFragment(DashboardFragment())
        } else {
            bottomNav.visibility = View.GONE
            openFragment(WelcomeFragment())
        }
    }

    fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    fun showBottomNav(show: Boolean) {
        bottomNav.visibility = if (show) View.VISIBLE else View.GONE
    }

    fun onDiagnosticFinished(newState: UserState) {
        userState = newState
        showBottomNav(true)
        bottomNav.selectedItemId = R.id.nav_home
        openFragment(DashboardFragment())
    }
}
