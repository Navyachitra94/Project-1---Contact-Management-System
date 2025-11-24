package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // ---------- LOGIN DATA PROVIDERS ----------
    
    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() {
        return new Object[][] {
            // expected string can be used to verify presence of contact list or landing page
            { "sarah@gmail.com", "Pass@123", "CONTACT_LIST_PAGE" }
        };
    }

    /**
     * Incorrect password for an existing user
     * Data shape: { email, wrongPassword, expectedErrorSubstring }
     */
    @DataProvider(name = "incorrectPasswordData")
    public static Object[][] incorrectPasswordData() {
        return new Object[][] {
            { "karim@gmail.com", "123", "Incorrect email or password" },
          
        };
    }

    /**
     * Empty login fields (both blank)
     * Data shape: { email, password, expectedValidationMarker }
     * Tests should check browser validation or inline messages.
     */
    @DataProvider(name = "emptyLoginData")
    public static Object[][] emptyLoginData() {
        return new Object[][] {
            { "", "", "FIELD_REQUIRED" }
        };
    }

    /**
     * Invalid email format in login
     * Data shape: { email, password, expectedValidationMarkerOrMessage }
     */
    @DataProvider(name = "invalidEmailFormatLogin")
    public static Object[][] invalidEmailFormatLogin() {
        return new Object[][] {
            { "234/com", "8777", "INVALID_EMAIL_FORMAT" },
           
        };
    }

    /**
     * Password-mask test data (single-case): pass a sample password to type and then assert field type
     * Data shape: { passwordToType }
     */
    @DataProvider(name = "passwordMaskData")
    public static Object[][] passwordMaskData() {
        return new Object[][] {
            { "Pass@123" }
        };
    }

    // ---------- SIGN UP / REGISTRATION DATA PROVIDERS ----------

    /**
     * Unique sign up data (generates a unique email per run using timestamp).
     * Data shape: { email, password, confirmPassword, expectedResult }
     * expectedResult = "SUCCESS" (test should assert redirect to login)
     */
    @DataProvider(name = "uniqueSignUpData")
    public static Object[][] uniqueSignUpData() {
        String uniqueEmail = "sarah+" + System.currentTimeMillis() + "@gmail.com";
        String pw = "Pass@123";
        return new Object[][] {
            { uniqueEmail, pw, pw, "SUCCESS" }
        };
    }

    /**
     * Existing / already registered email case
     * Data shape: { existingEmail, password, confirmPassword, expectedErrorSubstring }
     * Replace existing.email@example.com with a real account present in your test environment.
     */
    @DataProvider(name = "existingEmailSignUpData")
    public static Object[][] existingEmailSignUpData() {
        return new Object[][] {
            { "sarah@gmail.com", "Pass@123", "Pass@123", "Email already exists" },          
        };
    }

    /**
     * Blank sign-up fields
     * Data shape: { email, password, confirmPassword, expectedValidationMarker }
     */
    @DataProvider(name = "blankSignUpData")
    public static Object[][] blankSignUpData() {
        return new Object[][] {
            { "", "", "", "FIELD_REQUIRED" }
        };
    }

    /**
     * Password and confirm-password mismatch
     * Data shape: { email, password, confirmPassword, expectedErrorSubstring }
     */
    @DataProvider(name = "passwordMismatchSignUpData")
    public static Object[][] passwordMismatchSignUpData() {
        return new Object[][] {
            { "sarah@gmail.com", "PasswordA@1", "PasswordB@1", "Passwords do not match" },
          
        };
    }

    /**
     * Invalid email format for sign-up
     * Data shape: { email, password, confirmPassword, expectedValidationMarker }
     */
    @DataProvider(name = "invalidEmailFormatSignUpData")
    public static Object[][] invalidEmailFormatSignUpData() {
        return new Object[][] {
            { "sarah@sarah", "Pass@123", "Pass@123", "INVALID_EMAIL_FORMAT" },
           
        };
    }
 // ---------- ADD CONTACT DATA PROVIDERS ----------


    @DataProvider(name = "validContactData")
    public static Object[][] validContactData() {
        return new Object[][] {
            {
                "Karim", "bhai", "1995-07-20",
                "sarah" + System.currentTimeMillis() + "@gmail.com",
                "9876543210",
                "Street 1", "Street 2", "Hyderabad",
                "Telangana", "500001", "India",
                "SUCCESS"
            }
        };
    }

    @DataProvider(name = "missingRequiredFieldsContact")
    public static Object[][] missingRequiredFieldsContact() {
        return new Object[][] {
            {
                "", "", "1990-01-01",
                "test@gmail.com",
                "9876543210",
                "Street 1", "Street 2", "Hyd",
                "TS", "500001", "India",
                "FIELD_REQUIRED"
            }
        };
    }

    @DataProvider(name = "invalidPhoneContact")
    public static Object[][] invalidPhoneContact() {
        return new Object[][] {
            {
                "Lathika", "shah", "1995-07-20",
                "test@gmail.com",
                "abcd12345",            // INVALID PHONE
                "Street 1", "Street 2", "Hyderabad",
                "Telangana", "500001", "India",
                "INVALID_PHONE"
            }
        };
    }

    @DataProvider(name = "duplicateContactData")
    public static Object[][] duplicateContactData() {
        String email = "rick" + System.currentTimeMillis() + "@gmail.com";
        return new Object[][] {
            {
                "Sangi", "Jones", "1985-09-09",
                email,
                "8888888888",
                "Street A", "Street B", "Chennai",
                "TN", "600001", "India",
                "DUPLICATE"
            }
        };
    }
    
}
