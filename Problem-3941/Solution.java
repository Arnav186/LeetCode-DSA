class Solution {
    public int passwordStrength(String password) {
        int points = 0;

        HashSet<Character> set = new HashSet<>();
        for(char c : password.toCharArray()){
            if(set.contains(c)){
                continue;
            } else {
                set.add(c);
                
                if(c>='a' && c <= 'z'){
                    points++;
                } else if(c >= 'A' && c <= 'Z'){
                    points+=2;
                } else if(c >= '0' && c <= '9'){
                    points+=3;
                } else {
                    points+=5;
                }
            }   
        }
        return points;
    }
}
