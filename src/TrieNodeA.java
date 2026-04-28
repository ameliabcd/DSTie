public class TrieNodeA {
    TrieNodeA[] children;
    boolean isEndOfWord;
    private char symbol;

//    for(int i=0;i<26;i++)
//    {
//        children[i]= (char)i;
//    }

    public TrieNodeA(boolean isEndOfWord, char symbol)
    {
        children=new TrieNodeA[26];
        this.isEndOfWord=isEndOfWord;
        this.symbol=symbol;
    }

    public TrieNodeA()
    {
        children=new TrieNodeA[26];
        isEndOfWord=false;
    }

    public TrieNodeA[] getChildren() {
        return children;
    }

    public void setChildren(TrieNodeA[] children) {
        this.children = children;
    }

    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        isEndOfWord = endOfWord;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }
}
