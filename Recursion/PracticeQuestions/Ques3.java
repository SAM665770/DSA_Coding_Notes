public class Ques3 {
    public static void main(String args[]){
        String str = "abcde";
        System.out.println("Length of String: "+findLength(str));
    }

    public static int findLength(String str){
        //base case
        if(str.length()==0){
            return 0;
        }

        //kaam
        return findLength(str.substring(1))+1;
    }
}

/* Example:
Let's run through a quick example:

Call: findLength("chat")
findLength("chat")
→ findLength("hat") + 1

findLength("hat")
→ findLength("at") + 1

findLength("at")
→ findLength("t") + 1

findLength("t")
→ findLength("") + 1

findLength("")
→ base case → returns 0

Now stack unwinds:

findLength("t") → 0 + 1 = 1

findLength("at") → 1 + 1 = 2

findLength("hat") → 2 + 1 = 3

findLength("chat") → 3 + 1 = 4

✅ Final Answer: 4 */
