class Solution {
    public List<List<String>> partition(String s) {
        List<String> temp = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();

        backTrack(s,temp,result,0);

        return result;
    }

    public void backTrack(String s,List<String> temp,List<List<String>> result,int start){

        if(start == s.length()){
            result.add(new ArrayList<>(temp));
        }

        for(int i=start;i<s.length();i++){
            String substring = s.substring(start,i+1);
            if(isPalindrome(substring)){
                temp.add(substring);
                backTrack(s,temp,result,i+1);
                temp.remove(temp.size()-1);
            }
        }
    }
    public boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
