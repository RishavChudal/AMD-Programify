package np.com.rishavchudal.programify

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import np.com.rishavchudal.programify.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var viewBinding: ActivityLoginBinding
    private val tag = "LoginPage"
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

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

            Toast.makeText(this, "Validating Login", Toast.LENGTH_SHORT).show()

            // Firebase authentication implementation
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // Sign in success, update UI with the signed-in user's information
                        Log.d(tag, "signInWithEmail:success")
                        Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        // If sign in fails, display a message to the user.
                        Log.w(tag, "signInWithEmail:failure", task.exception)
                        Toast.makeText(
                            baseContext,
                            "Authentication failed: ${task.exception?.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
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
