# Form Validation Pattern

This skill documents the pattern for form validation in the Programify project.

## Pattern Description

Validation logic is extracted into a `ValidationUtils` object to keep Activities clean and the logic reusable across different forms.

### 1. Utility Structure (`ValidationUtils.kt`)

Create an `object` that contains static validation methods. Each method should:
- Take the input string as an argument.
- Return a `String?` which is the error message if validation fails, or `null` if the input is valid.

```kotlin
object ValidationUtils {
    fun validateEmail(email: String): String? {
        if (email.isEmpty()) return "Email cannot be empty"
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) return "Email is not valid"
        return null
    }

    fun validatePassword(password: String): String? {
        if (password.isEmpty()) return "Password cannot be empty"
        val passwordPattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,50}$".toRegex()
        if (!password.matches(passwordPattern)) {
            return "Password must be 8-50 characters and include at least one uppercase letter, one number, and one special character"
        }
        return null
    }
}
```

### 2. Activity Implementation

In the Activity (using ViewBinding):
- Get the input text.
- Call the utility method.
- Use `?.let` to handle the error: show a `Toast` and `return@setOnClickListener` to stop execution.

```kotlin
viewBinding.mbSubmit.setOnClickListener {
    val email = viewBinding.tietEmail.text.toString().trim()
    
    ValidationUtils.validateEmail(email)?.let { error ->
        Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        return@setOnClickListener
    }
    
    // Proceed with logic if all validations pass
}
```
