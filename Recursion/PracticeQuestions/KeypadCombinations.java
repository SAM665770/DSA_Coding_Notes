public class KeypadCombinations {
    public static String[] keypad = { ".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz" };
    public static void main(String args[]) {
        printKeypadCombinations("23", 0, "");
    }

    public static void printKeypadCombinations(String str, int idx, String combination) {
        if(idx == str.length()){
            System.out.println(combination);
            return;
        }

        char currChar = str.charAt(idx);
        String mapping = keypad[currChar-'0'];

        for(int i=0;i<mapping.length();i++){
            printKeypadCombinations(str, idx+1, combination+mapping.charAt(i));
        }
    }
}
