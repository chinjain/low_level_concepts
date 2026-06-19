package core_java;

public class StrongPassword{

    public static void main(String[] args) {
        String password = "Abc@1234";
        int upperCount = 0, lowerCount = 0, specialCount = 0,digitCount = 0;

        for(char ch : password.toCharArray()){
            if(Character.isUpperCase(ch))
                upperCount++;
            else if (Character.isLowerCase(ch))
                lowerCount++;
            else if (Character.isDigit(ch))
                digitCount++;
            else
                specialCount++;
        }

        // Strength check
        if (password.length() >= 8 && upperCount > 0 && lowerCount > 0 && digitCount > 0 && specialCount > 0) {

            System.out.println("Strong password");
        } else {
            System.out.println("Weak password");
        }

    }
}
