# XML Layout Guidelines for Forms

This skill documents the standard practices for creating XML layouts for form-based pages in the Programify project.

## 1. ID Naming Convention

All view IDs must follow the format: `{short_form}_{view_purpose}`.

### Common Short Forms:
- `MaterialButton`: `mb` (e.g., `mb_login`, `mb_submit`)
- `TextInputLayout`: `til` (e.g., `til_email`, `til_password`)
- `TextInputEditText`: `tiet` (e.g., `tiet_email`, `tiet_password`)
- `TextView`: `tv` (e.g., `tv_header`, `tv_error`)
- `ImageView`: `iv` (e.g., `iv_logo`, `iv_profile`)
- `ConstraintLayout`: `cl` or `main` (if root)
- `RecyclerView`: `rv`
- `ProgressBar`: `pb`

## 2. Input Field Standards

All text input fields must use `TextInputLayout` containing a `TextInputEditText`.

### Requirements:
- **Style**: Use `style="@style/Widget.MaterialComponents.TextInputLayout.OutlinedBox"` for the `TextInputLayout`.
- **Structure**:
    - The `TextInputLayout` holds the ID, hint, and layout constraints.
    - The `TextInputEditText` holds the specific ID for text retrieval.

### Example Snippet:
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/til_email"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Enter Email"
    style="@style/Widget.MaterialComponents.TextInputLayout.OutlinedBox">

    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/tiet_email"
        android:layout_width="match_parent"
        android:layout_height="wrap_content" />

</com.google.android.material.textfield.TextInputLayout>
```

## 3. Button Standards

- Use `com.google.android.material.button.MaterialButton`.
- ID should reflect the action (e.g., `mb_login`).
