package hilmanzamannaw.belajarandroiddasar

import android.content.pm.PackageManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var editName: EditText
    private lateinit var btnSayHello: Button
    private lateinit var textResult: TextView

    private fun checkFingerprintFeature() {
        val pm = packageManager

        // Mengecek apakah perangkat memiliki fitur fingerprint
        val hasFingerprint = pm.hasSystemFeature(PackageManager.FEATURE_FINGERPRINT)

        if (hasFingerprint) {
            Log.i("FingerprintCheck", "Feature Fingerprint On")
        } else {
            Log.i("FingerprintCheck", "Feature Fingerprint Off")
        }
    }

    private fun checkAndroidSDKVersion() {
        val currentSDK = Build.VERSION.SDK_INT  // Mendapatkan SDK yang sedang digunakan
        val requiredSDK = 31                    // Minimum SDK yang dibutuhkan

        // Log versi SDK yang digunakan sekarang
        Log.i("SDKCheck", "Current Android SDK Version: $currentSDK")

        // Mengecek apakah versi SDK kurang dari 31
        if (currentSDK < requiredSDK) {
            Log.i("SDKCheck", "The platform version is below the required Android version.")
        } else {
            Log.i("SDKCheck", "The platform version meets the required Android version.")
        }
    }

    private fun hellobro(name: String) {
        Log.i("DebugLog", "Hello $name")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.say_hello)

        // Hubungkan dengan komponen di XML
        editName = findViewById(R.id.editName)
        btnSayHello = findViewById(R.id.btnSayHello)
        textResult = findViewById(R.id.textResult)

        btnSayHello.setOnClickListener {

            hellobro("kimid a")


            checkFingerprintFeature()
            checkAndroidSDKVersion()

            val json = assets.open("example.json").bufferedReader().use { it.readText() }
            android.util.Log.i("JSON", json)

            val raw = resources.openRawResource(R.raw.example).bufferedReader().use { it.readText() }
            android.util.Log.i("RAW", raw)

            val name = editName.text.toString().trim()

            // Logging semua level untuk belajar
            // --- Mengambil resource lain dari other.xml ---
            val maxValue = resources.getInteger(R.integer.max_value)
            val isFeatureEnabled = resources.getBoolean(R.bool.is_feature_enabled)
            val luckyNumbers = resources.getIntArray(R.array.lucky_numbers)
            val tag = "infoHp"

            // Log semua resource


            if (name.isNotEmpty()) {
                // Ambil dari string resource dengan placeholder (%1$s)
                val message = getString(R.string.message_hello, name)
                val redColor = getColor(R.color.button_red)
            } else {
                // Ambil dari string resource
                val blueColor = getColor(R.color.button_blue)
                textResult.text = getString(R.string.message_empty_name)
            }

            // Ambil data dari resource array
            val namaArray = resources.getStringArray(R.array.nama_array)
        }
    }
}
