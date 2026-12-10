package online.magazinpitesti.store

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import online.magazinpitesti.store.databinding.ActivityIntroBinding
import com.google.android.play.core.install.model.AppUpdateType
import com.google.androidbrowserhelper.trusted.TwaLauncher

const val PREF_NAME = "app_prefs"
const val KEY_STARTED = "started"

class IntroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIntroBinding
    private lateinit var appUpdateManagerUtil: AppUpdateManagerUtil

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen().setKeepOnScreenCondition { false }
        super.onCreate(savedInstanceState)

        binding = ActivityIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appUpdateManagerUtil = AppUpdateManagerUtil(this, binding, AppUpdateType.IMMEDIATE).apply {
            checkForUpdate()
        }

        val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        if (prefs.getBoolean(KEY_STARTED, false)) {
            startMain()
            return
        } else {
            binding.parent.visibility = View.VISIBLE
        }

        val manifest = readManifestData(this)
        binding.itemTitle.text = manifest.name
        binding.subtitle.text = manifest.description

        binding.sanatateButton.text = "Frumusețe"

        binding.getStartedButton.setOnClickListener {
            prefs.edit { putBoolean(KEY_STARTED, true) }
            startMain()
        }

        // BUTON 1 - FASHION - DOMENIU TĂU: magazinpitesti.online
        binding.fashionButton.setOnClickListener {
            prefs.edit { putBoolean(KEY_STARTED, true) }
            startMainWithUrl("https://magazinpitesti.online/categorie/fashion/")
        }

        // BUTON 2 - FRUMUSEȚE
        binding.sanatateButton.setOnClickListener {
            prefs.edit { putBoolean(KEY_STARTED, true) }
            startMainWithUrl("https://magazinpitesti.online/categorie/frumusete/")
        }

        // BUTON 3 - TELEFOANE
        binding.telefoaneButton.setOnClickListener {
            prefs.edit { putBoolean(KEY_STARTED, true) }
            startMainWithUrl("https://magazinpitesti.online/categorie/telefoane/")
        }
    }

    private fun startMain() {
        val manifest = readManifestData(this)
        TwaLauncher(this).launch(manifest.startUrl.toUri())
    }

    private fun startMainWithUrl(url: String) {
        TwaLauncher(this).launch(url.toUri())
    }
}
