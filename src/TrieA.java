public class TrieA {
    private TrieNodeA root=new TrieNodeA();

    public void insert(String word)
    {
        TrieNodeA current=new TrieNodeA();
        current=root;

        for(int i=0;i<word.length();i++)
        {
            if(word.charAt(i)<'a'||word.charAt(i)>'z')
            {
                System.out.println("This letter is not lower case: "+word.charAt(i));
                throw new IllegalArgumentException();
            }
            int idx=word.charAt(i)-'a';
            if(current.getChildren()[idx]==null)
            {
                TrieNodeA newNode=new TrieNodeA(false,word.charAt(i));
                current.getChildren()[idx]=newNode;
            }
            current=current.getChildren()[idx];
            if(i==word.length()-1)
            {
                current.setEndOfWord(true);
            }
        }
    }

    public boolean search(String word)
    {
        TrieNodeA current;
        current=root;
        for(int i=0;i<word.length();i++)
        {
            int idx=word.charAt(i)-'a';
            if(current.getChildren()[idx]==null)
            {
                return false;
            }
            else
            {
                current=current.getChildren()[idx];
            }
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix)
    {
        TrieNodeA current=new TrieNodeA();
        current=root;
        for(int i=0;i<prefix.length();i++)
        {
            int idx=prefix.charAt(i)-'a';
            if(current.getChildren()[idx]==null)
            {
                return false;
            }
            else
            {
                current=current.getChildren()[idx];
            }
        }
        return true;
    }
}
