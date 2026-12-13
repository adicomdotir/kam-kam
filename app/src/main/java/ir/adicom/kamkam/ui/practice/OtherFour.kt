package ir.adicom.kamkam.ui.practice

import android.util.Patterns
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.adicom.kamkam.R
import ir.adicom.kamkam.ui.theme.PurpleDark
import ir.adicom.kamkam.ui.theme.PurpleLight
import java.util.Locale
data class SignUpForm(
    val email: String = "",
    val password: String = "",
    val name: String = "",
    val age: String = ""       // String چون کاربر ممکنه خالی بذاره
)

enum class Step(val title: String) {
    Account("Create account"), Profile("Your profile"), Review("Review")
}

// اعتبارسنجی: توابع خالص. null یعنی معتبر
fun validateEmail(v: String): String? = when {
    v.isBlank() -> "Email is required"
    !Patterns.EMAIL_ADDRESS.matcher(v.trim()).matches() -> "Enter a valid email"
    else -> null
}
fun validatePassword(v: String): String? = if (v.length >= 8) null else "At least 8 characters"
fun validateName(v: String): String? = if (v.isNotBlank()) null else "Name is required"
fun validateAge(v: String): String? {
    val age = v.toIntOrNull() ?: return "Enter your age"
    return if (age >= 18) null else "Must be 18 or older"
}

fun SignUpForm.isValid(step: Step) = when (step) {
    Step.Account -> validateEmail(email) == null && validatePassword(password) == null
    Step.Profile -> validateName(name) == null && validateAge(age) == null
    Step.Review -> true
}

@Composable
fun OtherFour() {
    var step by rememberSaveable { mutableStateOf(Step.Account) }
    var form by remember { mutableStateOf(SignUpForm()) }
    var done by remember { mutableStateOf(false) }

    BackHandler(enabled = step != Step.Account && !done) {
        step = Step.entries[step.ordinal - 1]
    }

    if (done) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Welcome, ${form.name.trim()}!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    } else {
        Column(Modifier.fillMaxSize().imePadding().padding(24.dp)) {
            StepProgress(current = step.ordinal, total = Step.entries.size)
            Spacer(Modifier.height(12.dp))
            Text("Step ${step.ordinal + 1} of ${Step.entries.size}", fontSize = 12.sp, color = Color.Gray)
            Spacer(Modifier.height(4.dp))
            Text(step.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(24.dp))

            Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                when (step) {
                    Step.Account -> AccountStep(form) { form = it }
                    Step.Profile -> ProfileStep(form) { form = it }
                    Step.Review -> ReviewStep(form) { step = it }
                }
            }

            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (step != Step.Account) {
                    OutlinedButton(
                        onClick = { step = Step.entries[step.ordinal - 1] },
                        modifier = Modifier.width(100.dp).height(52.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Back") }
                }
                Button(
                    onClick = {
                        if (step == Step.Review) done = true
                        else step = Step.entries[step.ordinal + 1]
                    },
                    enabled = form.isValid(step),
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp)
                ) { Text(if (step == Step.Review) "Create account" else "Next") }
            }
        }
    }
}

@Composable
fun StepProgress(current: Int, total: Int) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(total) { i ->
            Box(
                Modifier
                    .weight(1f)
                    .height(4.dp)
                    .background(if (i <= current) PurpleDark else Color.LightGray, RoundedCornerShape(2.dp))
            )
        }
    }
}

@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    var hadFocus by remember { mutableStateOf(false) }
    var touched by remember { mutableStateOf(false) }
    val showError = touched && error != null

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = showError,
        supportingText = { if (showError) Text(error!!) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon,
        modifier = Modifier
            .fillMaxWidth()
            .onFocusChanged {
                if (it.isFocused) hadFocus = true
                else if (hadFocus) touched = true
            }
    )
}

@Composable
fun AccountStep(form: SignUpForm, onFormChange: (SignUpForm) -> Unit) {
    var showPassword by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FormField(
            value = form.email,
            onValueChange = { onFormChange(form.copy(email = it)) },
            label = "Email",
            error = validateEmail(form.email),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
        )
        FormField(
            value = form.password,
            onValueChange = { onFormChange(form.copy(password = it)) },
            label = "Password",
            error = validatePassword(form.password),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Default.Email else Icons.Default.Add,
                        if (showPassword) "Hide password" else "Show password"
                    )
                }
            }
        )
    }
}

@Composable
fun ProfileStep(form: SignUpForm, onFormChange: (SignUpForm) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FormField(
            value = form.name,
            onValueChange = { onFormChange(form.copy(name = it)) },
            label = "Full name",
            error = validateName(form.name),
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Next)
        )
        FormField(
            value = form.age,
            onValueChange = { onFormChange(form.copy(age = it.filter(Char::isDigit).take(3))) },
            label = "Age",
            error = validateAge(form.age),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            )
        )
    }
}

@Composable
fun ReviewStep(form: SignUpForm, onEdit: (Step) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ReviewRow("Email", form.email) { onEdit(Step.Account) }
        ReviewRow("Password", "••••••••") { onEdit(Step.Account) }
        ReviewRow("Name", form.name) { onEdit(Step.Profile) }
        ReviewRow("Age", form.age) { onEdit(Step.Profile) }
    }
}

@Composable
fun ReviewRow(label: String, value: String, onEdit: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 16.sp)
        }
        TextButton(onClick = onEdit) { Text("Edit") }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OtherFourPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OtherFour()
    }
}