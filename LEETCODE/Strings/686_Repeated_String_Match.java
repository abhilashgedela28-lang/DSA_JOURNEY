class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder str = new StringBuilder(a);
        int count = 1;
        while(str.length() < b.length()){
            count++;
            str.append(a);
        }
        if(str.toString().contains(b)){
            return count;
        }
        str.append(a);
        if(str.toString().contains(b)){
            return count+1;
        }
        return -1;
    }
}