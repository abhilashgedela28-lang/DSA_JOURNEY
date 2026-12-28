class Solution {
    public String addStrings(String num1, String num2) {
        int n1 = num1.length()-1;
        int n2 = num2.length()-1;
        int carry = 0;
        int sum = 0;
        String ans = "";
        char ch,ch2;
        int v1,v2;
        v1 = v2 = 0;
        ch = ch2 = '0';
        while( n1 >=0 || n2 >= 0){
            if(n1 <0){
                ch2 = num2.charAt(n2);
                v2 = Integer.parseInt(""+ch2);
                sum = v2+carry;
                ans = sum%10+ans;
                carry = sum/10;
                n2--;
                continue;
            }
            if(n2 <0){
                ch = num1.charAt(n1);
                v1 = Integer.parseInt(""+ch);
                sum = v1+carry;
                ans = sum%10+ans;
                carry = sum/10;
                n1--;
                continue;
            }
            ch = num1.charAt(n1);
            ch2 = num2.charAt(n2);
            v1 = Integer.parseInt(""+ch);
            v2 = Integer.parseInt(""+ch2);

            sum = v1+v2+carry;
            carry = sum/10;
            ans = sum%10+ans;
            n1--;
            n2--;
        }
        if(carry > 0){
            ans = carry+ans;
        }
        return ans;
    }
}