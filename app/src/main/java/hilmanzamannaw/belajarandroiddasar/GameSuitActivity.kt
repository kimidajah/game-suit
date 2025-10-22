package hilmanzamannaw.belajarandroiddasar

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameSuitActivity : AppCompatActivity() {

    private val game = GameSuit()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_suit)

        // Inisialisasi komponen dari layout
        val imgPlayerChoice: ImageView = findViewById(R.id.imgPlayerChoice)
        val imgComputerChoice: ImageView = findViewById(R.id.imgComputerChoice)
        val tvResult: TextView = findViewById(R.id.tvResult)
        val imgResult: ImageView = findViewById(R.id.imgResult)

        val btnBatu: ImageButton = findViewById(R.id.btnBatu)
        val btnGunting: ImageButton = findViewById(R.id.btnGunting)
        val btnKertas: ImageButton = findViewById(R.id.btnKertas)

        // Listener untuk tombol
        btnBatu.setOnClickListener {
            playGame(GameSuit.Pilihan.BATU, imgPlayerChoice, imgComputerChoice, tvResult, imgResult)
        }

        btnGunting.setOnClickListener {
            playGame(GameSuit.Pilihan.GUNTING, imgPlayerChoice, imgComputerChoice, tvResult, imgResult)
        }

        btnKertas.setOnClickListener {
            playGame(GameSuit.Pilihan.KERTAS, imgPlayerChoice, imgComputerChoice, tvResult, imgResult)
        }
    }

    private fun playGame(
        playerChoice: GameSuit.Pilihan,
        imgPlayer: ImageView,
        imgComputer: ImageView,
        tvResult: TextView,
        imgResult: ImageView
    ) {
        val computerChoice = game.pilihanKomputer()
        val hasil = game.tentukanPemenang(playerChoice, computerChoice)

        // Tampilkan gambar pilihan pemain dan komputer
        imgPlayer.setImageResource(getImageRes(playerChoice))
        imgComputer.setImageResource(getImageRes(computerChoice))

        // Tentukan teks dan gambar hasil
        val resultText: String
        val resultImageRes: Int

        when (hasil) {
            GameSuit.Hasil.MENANG -> {
                tvResult.setTextColor(getColor(R.color.green))
                resultText = "Kamu Menang!"
                resultImageRes = R.drawable.menang
            }
            GameSuit.Hasil.KALAH -> {
                tvResult.setTextColor(getColor(R.color.red))
                resultText = "Kamu Kalah!"
                resultImageRes = R.drawable.kalah
            }
            GameSuit.Hasil.SERI -> {
                tvResult.setTextColor(getColor(R.color.yellow))
                resultText = "Seri!"
                resultImageRes = R.drawable.seri
            }
        }

        // Tampilkan teks hasil
        tvResult.text = resultText

        // Tampilkan gambar hasil
        imgResult.setImageResource(resultImageRes)
        imgResult.visibility = View.VISIBLE
    }

    private fun getImageRes(choice: GameSuit.Pilihan): Int {
        return when (choice) {
            GameSuit.Pilihan.BATU -> R.drawable.batu
            GameSuit.Pilihan.GUNTING -> R.drawable.gunting
            GameSuit.Pilihan.KERTAS -> R.drawable.kertas
        }
    }
}
