public class OOPSBannerUC6 {

    // Method to create pattern for letter O
    public static String[] getOPattern() {
        return new String[]{
                String.join("", " ", "*", "*", "*", " "),
                String.join("", "*", " ", " ", " ", "*"),
                String.join("", "*", " ", " ", " ", "*"),
                String.join("", "*", " ", " ", " ", "*"),
                String.join("", "*", " ", " ", " ", "*"),
                String.join("", "*", " ", " ", " ", "*"),
                String.join("", " ", "*", "*", "*", " ")
        };
    }

    // Method to create pattern for letter P
    public static String[] getPPattern() {
        return new String[]{
                String.join("", "*", "*", "*", " "),
                String.join("", "*", " ", " ", "*"),
                String.join("", "*", " ", " ", "*"),
                String.join("", "*", "*", "*", " "),
                String.join("", "*", " ", " ", " "),
                String.join("", "*", " ", " ", " "),
                String.join("", "*", " ", " ", " ")
        };
    }

    // Method to create pattern for letter S
    public static String[] getSPattern() {
        return new String[]{
                String.join("", " ", "*", "*", "*"),
                String.join("", "*", " ", " ", " "),
                String.join("", "*", " ", " ", " "),
                String.join("", " ", "*", "*", " "),
                String.join("", " ", " ", " ", "*"),
                String.join("", " ", " ", " ", "*"),
                String.join("", "*", "*", "*", " ")
        };
    }

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        // Build banner lines
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = o[i] + "  " + o[i] + "  " + p[i] + "  " + s[i];
        }

        // Print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}