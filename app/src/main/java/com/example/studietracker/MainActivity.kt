import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import com.example.studietracker.OpgavelisteActivity
import com.example.studietracker.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val loginButton = findViewById<Button>(R.id.loginButton)

        loginButton.setOnClickListener {
            // Her åbner du næste skærm
            val intent = Intent(this, OpgavelisteActivity::class.java)
            startActivity(intent)
        }
    }
}
