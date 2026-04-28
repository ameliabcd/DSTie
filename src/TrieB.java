public class TrieB {
    private TrieNodeB root=new TrieNodeB();

    public void insert(String word)
    {
        TrieNodeB current=new TrieNodeB();
        current=root;

        for(int i=0;i<word.length();i++)
        {
            if(!Character.isLetterOrDigit(word.charAt(i)))
            {
                System.out.println("This letter is not a character: "+word.charAt(i));
                throw new IllegalArgumentException();
                //System.out.println("");
            }
//            if(word.charAt(i)<'a'||word.charAt(i)>'z')
//            {
//                System.out.println("This letter is not lower case: "+word.charAt(i));
//                throw new IllegalArgumentException();
//            }
            //int idx=word.charAt(i)-'a';
            //putIfAbsent(word.charAt(i),new TrieNodeB());
            if(!current.getChildren().containsKey(word.charAt(i)))
            {
                TrieNodeB newNode=new TrieNodeB(false,word.charAt(i));
                current.getChildren().put(word.charAt(i),newNode);
            }
            current=current.getChildren().get(word.charAt(i));
            if(i==word.length()-1)
            {
                current.setEndOfWord(true);
            }
        }
    }

    public boolean search(String word)
    {
        TrieNodeB current=new TrieNodeB();
        current=root;
        for(int i=0;i<word.length();i++)
        {
            int idx=word.charAt(i)-'a';
            if(!current.getChildren().containsKey(word.charAt(i)))
            {
                return false;
            }
            else
            {
                current=current.getChildren().get(word.charAt(i));
            }
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix)
    {
        TrieNodeB current=new TrieNodeB();
        current=root;
        for(int i=0;i<prefix.length();i++)
        {
            int idx=prefix.charAt(i)-'a';
            if(!current.getChildren().containsKey(prefix.charAt(i)))
            {
                return false;
            }
            else
            {
                current=current.getChildren().get(prefix.charAt(i));
            }
        }
        return true;
    }
}
