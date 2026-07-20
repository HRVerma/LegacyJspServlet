document.addEventListener('DOMContentLoaded', () => {
    // Registration Form Validation Elements
    const registerForm = document.getElementById('registerForm');
    const usernameInput = document.getElementById('username');
    const emailInput = document.getElementById('email');
    const passwordInput = document.getElementById('password');
    const confirmPasswordInput = document.getElementById('confirmPassword');
    const fullNameInput = document.getElementById('fullName');

    // Password strength elements
    const strengthIndicator = document.getElementById('strengthIndicator');
    const strengthBar = document.getElementById('strengthBar');
    const strengthText = document.getElementById('strengthText');

    // Real-time email validation pattern
    const emailPattern = /^[A-Za-z0-9+_.-]+@(.+)$/;

    // Password Strength Evaluator
    if (passwordInput) {
        passwordInput.addEventListener('input', () => {
            const val = passwordInput.value;
            if (val.length === 0) {
                strengthIndicator.style.display = 'none';
                return;
            }
            
            strengthIndicator.style.display = 'block';
            
            let score = 0;
            if (val.length >= 6) score++;
            if (val.length >= 10) score++;
            if (/[A-Z]/.test(val)) score++;
            if (/[0-9]/.test(val)) score++;
            if (/[^A-Za-z0-9]/.test(val)) score++;

            let pct = (score / 5) * 100;
            let color = '#ef4444'; // Red (Weak)
            let label = 'Weak';

            if (score >= 4) {
                color = '#10b981'; // Green (Strong)
                label = 'Strong';
            } else if (score >= 2) {
                color = '#f59e0b'; // Amber (Medium)
                label = 'Medium';
            }

            strengthBar.style.width = `${pct}%`;
            strengthBar.style.backgroundColor = color;
            strengthText.innerHTML = `<span>Strength: <strong>${label}</strong></span><span>${val.length} chars</span>`;
        });
    }

    // Input border status helper
    const markInputStatus = (input, isValid) => {
        if (!input) return;
        if (isValid) {
            input.style.borderColor = 'rgba(16, 185, 129, 0.4)'; // Light success green
            input.style.backgroundColor = 'rgba(16, 185, 129, 0.02)';
        } else {
            input.style.borderColor = 'rgba(239, 68, 68, 0.4)'; // Light error red
            input.style.backgroundColor = 'rgba(239, 68, 68, 0.02)';
        }
    };

    // Real-time validations
    if (usernameInput) {
        usernameInput.addEventListener('input', () => {
            const valid = usernameInput.value.trim().length >= 3 && /^[a-zA-Z0-9_]+$/.test(usernameInput.value.trim());
            markInputStatus(usernameInput, valid);
        });
    }

    if (emailInput) {
        emailInput.addEventListener('input', () => {
            const valid = emailPattern.test(emailInput.value.trim());
            markInputStatus(emailInput, valid);
        });
    }

    if (confirmPasswordInput) {
        confirmPasswordInput.addEventListener('input', () => {
            const valid = confirmPasswordInput.value === passwordInput.value && confirmPasswordInput.value.length > 0;
            markInputStatus(confirmPasswordInput, valid);
        });
    }

    if (fullNameInput) {
        fullNameInput.addEventListener('input', () => {
            const valid = fullNameInput.value.trim().length >= 2;
            markInputStatus(fullNameInput, valid);
        });
    }

    // Form Submission check
    if (registerForm) {
        registerForm.addEventListener('submit', (e) => {
            let hasErrors = false;
            let errors = [];

            // 1. Username
            if (usernameInput.value.trim().length < 3) {
                hasErrors = true;
                errors.push("Username must be at least 3 characters long.");
                markInputStatus(usernameInput, false);
            }

            // 2. Email
            if (!emailPattern.test(emailInput.value.trim())) {
                hasErrors = true;
                errors.push("Please enter a valid email address.");
                markInputStatus(emailInput, false);
            }

            // 3. Password Length
            if (passwordInput.value.length < 6) {
                hasErrors = true;
                errors.push("Password must be at least 6 characters long.");
                markInputStatus(passwordInput, false);
            }

            // 4. Passwords Match
            if (passwordInput.value !== confirmPasswordInput.value) {
                hasErrors = true;
                errors.push("Passwords do not match.");
                markInputStatus(confirmPasswordInput, false);
            }

            // 5. Full name
            if (fullNameInput.value.trim().isEmpty) {
                hasErrors = true;
                errors.push("Full Name is required.");
                markInputStatus(fullNameInput, false);
            }

            if (hasErrors) {
                e.preventDefault(); // Stop submission

                // Remove existing alerts first
                const existingAlert = document.querySelector('.alert-danger');
                if (existingAlert) existingAlert.remove();

                // Create alert box
                const alertDiv = document.createElement('div');
                alertDiv.className = 'alert alert-danger';
                
                let errorHtml = '<div style="display:flex; flex-direction:column; gap:4px;">';
                errors.forEach(err => {
                    errorHtml += `<span>• ${err}</span>`;
                });
                errorHtml += '</div>';

                alertDiv.innerHTML = errorHtml;
                registerForm.insertBefore(alertDiv, registerForm.firstChild);
                alertDiv.scrollIntoView({ behavior: 'smooth', block: 'center' });
            }
        });
    }
});
