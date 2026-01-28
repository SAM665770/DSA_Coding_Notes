public class MoveXsToTheEnd {
    public static void main(String args[]){
        String str = "axxxbcxxd";
        moveAllXs(str, 0,0,"");
    }

    // Time Complexity => O(n)
    public static void moveAllXs(String str,int idx,int count,String newStr){
        // base case
        if(idx==str.length()){
            for(int i=0;i<count;i++){
                newStr+='x';
            }
            System.out.print(newStr);
            return;
        }

        //kaam
        char currChar = str.charAt(idx);
        if(currChar == 'x'){
            count++;
            moveAllXs(str, idx+1, count, newStr);
        }else{
            newStr += currChar;
            moveAllXs(str, idx+1, count, newStr);
        }       
    }
}
