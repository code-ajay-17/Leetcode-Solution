class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        int n=words.length;
        List<Integer> list= new ArrayList<>();
        String l=Character.toString(x);
        for(int i=0;i<n;i++){
            if(words[i].contains(l)) list.add(i);
        }
        return list;
    }
}