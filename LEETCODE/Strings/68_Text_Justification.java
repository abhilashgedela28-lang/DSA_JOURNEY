class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> ans = new ArrayList<>();
        StringBuilder temp = new StringBuilder(words[0]);
        int start = 1; 
        int count = 1;
        for(int i = 1;i < words.length;i++){
            String word = words[i];
            if(temp.length() + word.length() +1 > maxWidth){
                System.out.println(temp.toString());
                if(temp.length() == maxWidth){
                    ans.add(temp.toString());
                }
                else{
                    int spaces = maxWidth - temp.length();
                    int n = count-1;
                    if(n == 0){
                        while(spaces-->0){
                            temp.append(" ");
                        }
                    }
                    else{
                        int each = spaces / n;
                        int extra = spaces % n;

                        int pos = 0;

                        for (int j = 0; j < n; j++) {
                            pos = temp.indexOf(" ", pos);

                            int add = each + (j < extra ? 1 : 0);

                            for (int k = 0; k < add; k++) {
                                temp.insert(pos, " ");
                            }

                            pos += add + 1;
                        }
                    }
                    ans.add(temp.toString());
                    start = i;
                }
                temp.setLength(0);
                temp.append(word);
                count = 1;
            }
            else{
                temp.append(" "+word);
                count++;
            }
        }

        if(temp.length() > 0){
            while(temp.length() < maxWidth){
                temp.append(" ");
            }
            ans.add(temp.toString());
        }
        return ans;
    }
}