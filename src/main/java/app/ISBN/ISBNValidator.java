package app.ISBN;

public class ISBNValidator {

    public static boolean isValidISBN(String isbn) {
        if (isbn == null) {
            return false;
        }

        isbn = isbn.replace("-", "").replace(" ", ""); // Remove hyphens and spaces

        if (isbn.length() == 10) {
            return isValidISBN10(isbn);
        } else if (isbn.length() == 13) {
            return isValidISBN13(isbn);
        } else {
            return false; // Invalid length
        }
    }

    private static boolean isValidISBN10(String isbn) {
        if (!isbn.matches("\\d{9}[\\dX]")) {
            return false; // Must be 9 digits + 1 digit/X
        }

        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += (isbn.charAt(i) - '0') * (i + 1);
        }

        char lastChar = isbn.charAt(9);
        int lastDigit = (lastChar == 'X') ? 10 : (lastChar - '0');

        sum += lastDigit * 10;

        return sum % 11 == 0;
    }

    private static boolean isValidISBN13(String isbn) {
        if (!isbn.matches("\\d{13}")) {
            return false; // Must be exactly 13 digits
        }

        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = isbn.charAt(i) - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }

        int checksum = (10 - (sum % 10)) % 10;

        return checksum == (isbn.charAt(12) - '0');
    }
    public static String generateValidISBN13(String first12Digits) {
        if (first12Digits.length() != 12 || !first12Digits.matches("\\d{12}")) {
            throw new IllegalArgumentException("Must provide exactly 12 digits");
        }

        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = first12Digits.charAt(i) - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }

        int checksum = (10 - (sum % 10)) % 10;
        return first12Digits + checksum;
    }

    public static void main(String[] args) {
        System.out.println(generateValidISBN13("978014118506")); //9780141185063 (valid!)
        System.out.println(isValidISBN("0-306-40615-2")); // true (valid ISBN-10)
        System.out.println(isValidISBN("978-3-16-148410-0")); // true (valid ISBN-13)
        System.out.println(isValidISBN("123456789X")); // true (valid ISBN-10)
        System.out.println(isValidISBN("9783161484100")); // true (valid ISBN-13)
        System.out.println(isValidISBN("1234567890")); // false (invalid ISBN-10)
        System.out.println(isValidISBN("9783161484105")); // false (invalid ISBN-13)
    }
}
