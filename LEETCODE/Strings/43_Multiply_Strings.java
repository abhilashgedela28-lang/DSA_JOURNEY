class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int n1 = num1.length();
        int n2 = num2.length();
        String[] arr = new String[n2];
        int index = 0;
        int max = 0;
        for(int i = n2-1;i>=0;i--){
            char ch = num2.charAt(i);
            String word = "";
            for(int k = i;k<n2-1;k++){
                word += '0';
            }
            int carry = 0;
            for(int j = n1-1;j >=0;j--){
                char ch2 = num1.charAt(j);
                int v2 = Integer.parseInt(""+ch2);
                int v1 = Integer.parseInt(""+ch);
                int val = v1*v2 + carry;
                carry = val/10;
                val = val %10;
                word = val+word;
            }
            if (carry > 0){
                word = carry + word;
            }
            arr[index++] = word;
            max = Math.max(max,word.length());
        }
        int carry = 0;
        String ans = "";
        for(int i = 0;i <max;i++){
            int sum = carry;
            for(int ind = 0;ind < n2;ind++){
                String word = arr[ind];
                int val = 0;
                if(i < word.length()){
                    char ch = word.charAt(word.length()-(i+1));
                    val = Integer.parseInt(""+ch);
                }
                sum += val;
            }
            carry = sum/10;
            sum = sum%10;
            ans = sum+ans;
        }
        if(carry > 0){
            ans = carry+ans;
        }
        return ans;
    }
}