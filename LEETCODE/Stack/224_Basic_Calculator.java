class Solution {
    public int calculate(String s) {

        Stack<Long> num = new Stack<>();
        Stack<Character> op = new Stack<>();
        int n = s.length();
        int i = 0;
        char prev = 0;   
        while(i < n){
            char ch = s.charAt(i);
            if(ch == ' '){
                i++;
                continue;
            }
            if(Character.isDigit(ch)){
                String val = ""+ch;
                i = i+1;
                while(i < n){
                    char ch2 = s.charAt(i);
                    if(Character.isDigit(ch2)){
                        val += ch2;
                    }
                    else{
                        break;
                    }
                    i++;
                }
                num.push(Long.valueOf(val));
                prev = '0';
                continue;
            }
            else if(ch == '+' || ch == '-'){
                if(prev == 0 || prev == '('){
                    num.push(0L);   
                }
                while(op.size() > 0 && op.peek() != '('){
                    operation(op,num);
                }
                op.push(ch);
            }
            else if(ch == '('){
                op.push('(');
            }
            else{   
                while(op.peek() != '('){
                    operation(op,num);
                }
                op.pop();
            }
            prev = ch;
            i++;
        }
        while(op.size() > 0){
            operation(op,num);
        }
        return (int)(long) (num.peek());
    }

    public void operation(Stack<Character> op, Stack<Long> num){
        long num1 = num.pop();
        long num2 = num.pop();
        char c = op.pop();
        if(c == '+'){
            num.push(num1+num2);
        }
        else{
            num.push(num2-num1);
        }
    }
}