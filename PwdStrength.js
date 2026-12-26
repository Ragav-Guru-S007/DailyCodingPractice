const fs = require('fs');

function checkPasswordStrength(password){
    const minimumLength = password.length >= 8;
    const hasUpperChar = /[A-Z]/.test(password);
    const hasLowerChar = /[a-z]/.test(password);
    const hasDigit = /[0-9]/.test(password);
    const specialCharacter = /[!@#$%^&*()-_=+{};:,<.>]/.test(password);

    if(minimumLength && hasUpperChar && hasLowerChar && hasDigit && specialCharacter){
        console.log("Passoword Strength : Strong");
    }
    else{
        console.log("Password strength : weak");
    }
}

const input = fs.readFileSync(0,'utf-8');
checkPasswordStrength(input);
