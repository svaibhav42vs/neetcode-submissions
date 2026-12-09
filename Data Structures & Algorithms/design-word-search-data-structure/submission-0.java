class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEnd = false;
}
class WordDictionary {

    TrieNode root;

     

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node = root;

        for(char ch : word.toCharArray()){

            int index = ch -'a';

            if(node.children[index] == null){
                node.children[index] =  new TrieNode();
            } 

            node = node.children[index];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
       return dfs(root,word,0);
    }

    private boolean dfs(TrieNode node,String word,int pos){

        if(pos == word.length()){
            return node.isEnd;
        }

        char ch = word.charAt(pos);

        if(ch == '.'){
            for(TrieNode child:node.children){
                if (child != null && dfs(child, word, pos + 1)) {
                    return true;
                }
            }

            return false;
        }


        int index = ch-'a';
        if(node.children[index] == null){
            return false;
        }

        return dfs(node.children[index], word, pos + 1);


    }
}
