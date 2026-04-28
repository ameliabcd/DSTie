import java.util.HashMap;
import java.util.Map;

public class TrieNodeB {
    Map<Character,TrieNodeB> children;
    boolean isEndOfWord;
    char symbol;

    public TrieNodeB(boolean isEndOfWord, char symbol)
    {
        children=new HashMap<>();
        this.isEndOfWord=isEndOfWord;
        this.symbol=symbol;
    }

    public TrieNodeB()
    {
        children=new HashMap<>();
        isEndOfWord=false;
    }

    public Map<Character, TrieNodeB> getChildren() {
        return children;
    }

    public void setChildren(Map<Character, TrieNodeB> children) {
        this.children = children;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        isEndOfWord = endOfWord;
    }
}
