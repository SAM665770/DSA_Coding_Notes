package Strings;

public class RemoveDuplicates {
    public static void main(String args[]) {
        String str = "appnnacollege";
        System.out.println("Original String: "+str);
        System.out.println("New String: "+removeDuplicates(str));
    }

    public static String removeDuplicates(String str){
        String newStr="";
        for(int i=0;i<str.length();i++){
            if(newStr.indexOf(str.charAt(i))==-1){
                newStr+=str.charAt(i);
            }
        }
        return newStr;
    }
}
