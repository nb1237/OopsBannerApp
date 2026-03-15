/**
 * OOPS Banner App
 * UC7: Store Character Pattern in a Class
 * This program prints the word OOPS in banner format using '*' characters.
 */
public class OOPSBannerApp {

    /**
     * Inner Static Class that encapsulates a character
     * and its corresponding 7-line banner pattern.
     */
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        /**
         * Constructor to initialize character and pattern
         * 
         * @param character the character
         * @param pattern the 7-line banner pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter method to retrieve the character
         * 
         * @return character stored in the object
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter method to retrieve the pattern
         * 
         * @return pattern array for the character
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Utility method to find the pattern for a character
     * 
     * @param patterns array of CharacterPatternMap objects
     * @param ch character whose pattern is required
     * @return pattern for the character
     */
    public static String[] getCharacterPattern(CharacterPatternMap[] patterns, char ch) {
        for (CharacterPatternMap cp : patterns) {
            if (cp.getCharacter() == ch) {
                return cp.getPattern();
            }
        }
        return new String[0];
    }

    /**
     * Utility method to print banner for a word
     * 
     * @param word word to print
     * @param patterns array containing character patterns
     */
    public static void printBanner(String word, CharacterPatternMap[] patterns) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {
                String[] pattern = getCharacterPattern(patterns, word.charAt(i));
                line.append(pattern[row]).append("  ");
            }

            System.out.println(line);
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        CharacterPatternMap[] patterns = {

                new CharacterPatternMap('O', new String[]{
                        " ***** ",
                        "*     *",
                        "*     *",
                        "*     *",
                        "*     *",
                        "*     *",
                        " ***** "
                }),

                new CharacterPatternMap('P', new String[]{
                        "****** ",
                        "*     *",
                        "*     *",
                        "****** ",
                        "*      ",
                        "*      ",
                        "*      "
                }),

                new CharacterPatternMap('S', new String[]{
                        " ***** ",
                        "*      ",
                        "*      ",
                        " ***** ",
                        "      *",
                        "      *",
                        " ***** "
                })
        };

        printBanner("OOPS", patterns);
    }
}