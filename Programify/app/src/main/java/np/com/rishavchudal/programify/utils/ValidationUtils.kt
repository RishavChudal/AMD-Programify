package np.com.rishavchudal.programify.utils

import android.util.Patterns

object ValidationUtils {

    /**
     * Validates an email string.
     * Returns a pair: first is a Boolean (isValid), second is the error message if any.
     */
    fun validateEmail(email: String): Pair<Boolean, String?> {
        if (email.isEmpty()) {
            return Pair(false, "Email cannot be empty")
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return Pair(false, "Email is not valid")
        }
        return Pair(true, null)
    }

    /**
     * Validates a password string based on the policy:
     * 8-50 characters, at least 1 uppercase, 1 number, and 1 special character.
     */
    fun validatePassword(password: String): Pair<Boolean, String?> {
        if (password.isEmpty()) {
            return Pair(false, "Password cannot be empty")
        }
        
        val passwordPattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,50}$".toRegex()
        if (!password.matches(passwordPattern)) {
            return Pair(
                false, 
                "Password must be 8-50 characters and include at least one uppercase letter, one number, and one special character"
            )
        }
        
        return Pair(true, null)
    }
}
