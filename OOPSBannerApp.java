/**
 * OOPS Banner App - UC7
 * Demonstrates Inner Classes, Encapsulation, and OOP Principles
 */
public class OOPSBannerApp {
    
    /**
     * Inner static class that encapsulates character and its pattern
     * Demonstrates ENCAPSULATION and SINGLE RESPONSIBILITY PRINCIPLE
     */
    public static class CharacterPatternMap {
        private char character;
        private String[] pattern;
        
        /**
         * Constructor to initialize character and pattern
         * @param character the character to display
         * @param pattern the ASCII art pattern for the character
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        
        /**
         * Getter method for character
         * @return the character
         */
        public char getCharacter() {
            return character;
        }
        
        /**
         * Getter method for pattern
         * @return the pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }
    
    /**
     * Utility method to create banner for a given character pattern map
     * @param charMap the character pattern map
     * @return the banner string
     */
    public static String createBanner(CharacterPatternMap charMap) {
        StringBuilder banner = new StringBuilder();
        String[] pattern = charMap.getPattern();
        
        for (String line : pattern) {
            banner.append(line).append("\n");
        }
        
        return banner.toString();
    }
    
    /**
     * Main method to demonstrate the banner application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Define patterns for O, O, P, S
        CharacterPatternMap[] characters = {
            new CharacterPatternMap('O', new String[]{
                "  ***  ",
                " *   * ",
                "*     *",
                "*     *",
                " *   * ",
                "  ***  "
            }),
            new CharacterPatternMap('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
            }),
            new CharacterPatternMap('S', new String[]{
                " *** ",
                "*   ",
                " ** ",
                "   *",
                "*   ",
                " *** "
            })
        };
        
        // Display banner
        System.out.println("OOPS Banner:");
        for (CharacterPatternMap charMap : characters) {
            System.out.println("\nCharacter: " + charMap.getCharacter());
            System.out.println(createBanner(charMap));
        }
    }
}