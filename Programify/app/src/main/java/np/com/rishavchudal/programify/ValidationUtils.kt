package np.com.rishavchudal.programify

import android.util.Patterns

object ValidationUtils {
    fun validateEmail(email: String): String? {
        if (email.isEmpty()) return "Email cannot be empty"
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) return "Email is not valid"
        return null
    }

    fun validatePassword(password: String): String? {
        if (password.isEmpty()) return "Password cannot be empty"
        // Password policy: 8-50 chars, 1 uppercase, 1 number, 1 special char
        val passwordPattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,50}$".toRegex()
        if (!password.matches(passwordPattern)) {
            return "Password must be 8-50 characters and include at least one uppercase letter, one number, and one special character"
        }
        return null
    }
}
