package np.com.rishavchudal.programify

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import np.com.rishavchudal.programify.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var viewBinding: ActivityLoginBinding
    private val tag = "LoginPage"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        Log.i(tag, "onCreate: ")

        viewBinding.mbLogin.setOnClickListener {
            val email = viewBinding.tietEmail.text.toString().trim()
            val password = viewBinding.tietPassword.text.toString().trim()

            // Email validation using Utility
            ValidationUtils.validateEmail(email)?.let { error ->
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Password validation using Utility
            ValidationUtils.validatePassword(password)?.let { error ->
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // Server connection (Mock)
            // TODO: Implement actual server login logic
            Toast.makeText(this, "Validating Login", Toast.LENGTH_SHORT).show()
        }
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
