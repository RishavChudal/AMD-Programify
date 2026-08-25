package np.com.rishavchudal.programify

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import np.com.rishavchudal.programify.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var viewBinding: ActivitySplashBinding
    private val tag = "SplashPage"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivitySplashBinding.inflate(layoutInflater)

        setContentView(viewBinding.root)

        viewBinding.tvSplash.text = "This is a textview"

        Log.i(tag, "onCreate: ")


        Handler().postDelayed({
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }, 4000)
    }

    override fun onStart() {
        super.onStart()
        Log.i(tag, "onStart: ")
    }

    override fun onResume() {
        super.onResume()
        Log.i(tag, "onResume: ")
    }

    override fun onPause() {
        super.onPause()
        Log.i(tag, "onPause: ")
    }

    override fun onStop() {
        super.onStop()
        Log.i(tag, "onStop: ")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(tag, "onRestart: ")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(tag, "onDestroy: ")
    }
}
