package util;

public class Util {
    /**
     * turns any string that has a space to title case, so "yi wang"
     * becomes "Yi wang"
     * @param str string inputted
     * @return the string to title case
     */
    public static String toTitleCase(String str) {
        String result = "";
        for (String word : str.split(" ")) {
            result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
        }
        return result.trim();
    }
}
