package com.example.readingbook

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.readingbook.databinding.ActivityMainBinding
import com.example.readingbook.notification.NotificationHelper
import com.example.readingbook.ui.favorites.FavoritesFragment
import com.example.readingbook.ui.home.HomeFragment
import com.example.readingbook.ui.search.SearchFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.nav_home)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment(), getString(R.string.nav_home))
        }

        setupBottomNavigation()
    }

    // Menyu yaratish (3 nuqta uchun)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Menyu tugmalarini bosish
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_notify -> {
                NotificationHelper.showBookNotification(this)
                Toast.makeText(this, "Bildirishnoma yuborildi", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_share -> {
                shareApp()
                true
            }
            R.id.action_about -> {
                showAboutDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment(), getString(R.string.nav_home))
                    true
                }
                R.id.nav_search -> {
                    loadFragment(SearchFragment(), getString(R.string.nav_search))
                    true
                }
                R.id.nav_favorites -> {
                    loadFragment(FavoritesFragment(), getString(R.string.nav_favorites))
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment, title: String) {
        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }

    private fun shareApp() {
        val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                android.content.Intent.EXTRA_TEXT,
                "📚 Reading Book ilovasi - kitoblar olamiga xush kelibsiz!\n\nGoogle Play'dan yuklab oling."
            )
        }
        startActivity(android.content.Intent.createChooser(shareIntent, "Ulashish"))
    }

    private fun showAboutDialog() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Reading Book v1.0")
            .setMessage(
                "📚 Reading Book - kitoblar uchun mobil ilova\n\n" +
                        "• Google Books API\n" +
                        "• SQLite (Room)\n" +
                        "• MVVM arxitekturasi\n" +
                        "• Retrofit, Coroutines\n\n" +
                        "Mustaqil ish, Mobil ilovalarni ishlab chiqish fani"
            )
            .setPositiveButton("OK", null)
            .show()
    }
}