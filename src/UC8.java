import java.util.HashMap;
public class OOPSBannerApp {

    public static void main(String[] args) {
        HashMap<Character, String[]> charMap = createCharacterMap();
        String message = "OOPS";
        displayBanner(message, charMap);
    }
	
    public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
            " OOO ", "O   O", "O   O", "O   O", "O   O", "O   O", " OOO "
        });
        charMap.put('P', new String[]{
            "PPPP ", "P   P", "P   P", "PPPP ", "P    ", "P    ", "P    "
        });
        charMap.put('S', new String[]{
            " SSSS", "S    ", "S    ", " SSS ", "    S", "    S", "SSSS "
        });

        return charMap;
    }
	
    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {
        int patternHeight = 7;

        for (int line = 0; line < patternHeight; line++) {
            StringBuilder sb = new StringBuilder();
            for (char ch : message.toUpperCase().toCharArray()) {
                if (charMap.containsKey(ch)) {
                    sb.append(charMap.get(ch)[line]).append("  ");
                }
            }
             System.out.println(sb.toString());
        }
    }
}