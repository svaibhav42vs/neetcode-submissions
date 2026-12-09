class TrieNode{
    TrieNode[] childrean = new TrieNode[26];
    boolean isEnd = false;
}

class PrefixTree {

    TrieNode root;
    public PrefixTree() {
         root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;


        for(char ch : word.toCharArray()){
            int index = ch - 'a';

            if(node.childrean[index] == null){
                node.childrean[index] = new TrieNode();
            }


            node = node.childrean[index];
        }

        node.isEnd = true;

    }

    public boolean search(String word) {

        TrieNode node = root;

        for(char ch : word.toCharArray()){

            int index = ch-'a';

            if(node.childrean[index] == null){
                return false;
            }

            node = node.childrean[index];
        }

        return node.isEnd;
        
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;

        for(char ch : prefix.toCharArray()){
            int index = ch-'a';

            if(node.childrean[index] == null){
                return false;
            }

            node = node.childrean[index];
        }

        return true;
    }
}
