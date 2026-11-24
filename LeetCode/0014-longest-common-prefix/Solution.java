class Solution {
    class TrieNode{
        TrieNode[] children = new TrieNode[26];
        int childCount = 0;
        boolean isEndOfWord = false;

    }

    TrieNode root = new TrieNode();
    public String longestCommonPrefix(String[] strs) {
        
        //Inser all string into tries;
        for(String word : strs){

            TrieNode curr = root;

            for(char ch : word.toCharArray()){
                int index = ch - 'a';

                if(curr.children[index] == null){
                    curr.children[index] = new TrieNode();
                    curr.childCount++;
                }
                curr = curr.children[index];
            }
            curr.isEndOfWord = true;
        }
        // Travers the common path
        StringBuilder prefix = new StringBuilder();
        TrieNode curr = root;

        while(curr.childCount == 1 && !curr.isEndOfWord){
            for(int i = 0 ; i < 26; i++){
                if(curr.children[i] != null){
                    prefix.append((char)(i+'a'));
                    curr = curr.children[i];
                    break;
                }
            }
        }
        return prefix.toString();
    }
}