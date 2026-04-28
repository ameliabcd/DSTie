//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner =new Scanner(System.in);
    // ============================================================
// VARIANT A — array, lowercase a-z only
// ============================================================

    /*
    TrieA ta = new TrieA();
    for (String w : new String[]{"app", "apple", "application", "bat", "batman", "cat"})
        ta.insert(w);
    TrieB tb = new TrieB();
    for (String w : new String[]{"Apple", "apple", "App", "Batman99", "CAT", "cat", "R2D2"})
        tb.insert(w);

//    System.out.println("--- Autocomplete Dictionary Engine ---");
//    System.out.println("Which trie? (A = lowercase only, B = alphanumeric, 0 = exit):");

    int state=0;
    while(state!=-1)
    {
    switch(state) {
        case 0: {
            System.out.println("Which trie? (A = lowercase only, B = alphanumeric, 0 = exit):");
            String input = scanner.next();
            if (input.equals("A")) {
                System.out.println("Words loaded into TrieA");
                System.out.print("1. Search exact word\n" +
                        "2. Search prefix\n" +
                        "0. Back\n");
                state = 1;
            }
            if (input.equals("B")) {
                System.out.println("Words loaded into TrieB");
                System.out.print("1. Search exact word\n" +
                        "2. Search prefix\n" +
                        "0. Back\n");
                state = 2;
            }
            if (input.equals("0")) {
                state = -1;
            }
            break;
        }

        case 1: {
            System.out.println("Choice: ");
            boolean check=true;
            int num=scanner.nextInt();
            if (num == 1) {
                System.out.println("Enter Word: ");
                String word=scanner.next();
                for(int i=0;i<word.length();i++) {
                    if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                        System.out.println("[TrieA] Invalid input — TrieA only accepts lowercase letters a–z.");
                        check=false;
                    }
                }
                if(check)
                {
                    if (ta.search(word)) {
                        System.out.println("[TrieA] " + ta.search(word)+" - " + word + " exists in the dictionary");
                    }
                    if (!ta.search(word)) {
                        System.out.println("[TrieA] " + ta.search(word)+" - " + word + " does not exist");
                    }
                }
            }
            if (num == 2) {
                System.out.println("Enter Prefix: ");
                String prefix=scanner.next();
                boolean check2=true;
                for(int i=0;i<prefix.length();i++) {
                    if (prefix.charAt(i) < 'a' || prefix.charAt(i) > 'z') {
                        System.out.println("[TrieA] Invalid input — TrieA only accepts lowercase letters a–z.");
                        check2=false;
                    }
                }
                if(check2)
                {
                    if (ta.startsWith(prefix)) {
                        System.out.println("[TrieA] " + ta.startsWith(prefix)+" - " + prefix + " is a valid prefix");
                    }
                    if (!ta.startsWith(prefix)) {
                        System.out.println("[TrieA] " + ta.startsWith(prefix)+" - " + prefix + " is not a valid prefix");
                    }
                }

            }
            if (num == 0)
            {
                state = 0;
            }
            break;

        }

        case 2: {
            System.out.println("Choice: ");
            boolean check=true;
            int num=scanner.nextInt();
            if (num == 1) {
                System.out.println("Enter Word: ");
                String word=scanner.next();
                for(int i=0;i<word.length();i++) {
                    if (!Character.isLetterOrDigit(word.charAt(i))) {
                        System.out.println("[TrieB] Invalid input — TrieB only accepts letters and digits (no symbols or spaces).");
                        check=false;
                    }
                }
                if(check)
                {
                    if (tb.search(word)) {
                        System.out.println("[TrieB] " + tb.search(word)+" - " + word + " exists in the dictionary");
                    }
                    if (!tb.search(word)) {
                        System.out.println("[TrieB] " + tb.search(word)+" - " + word + " is not a complete word");
                    }
                }
            }
            if (num == 2) {
                System.out.println("Enter Prefix: ");
                String prefix=scanner.next();
                boolean check2=true;
                for(int i=0;i<prefix.length();i++) {
                    if (!Character.isLetterOrDigit(prefix.charAt(i))) {
                        System.out.println("[TrieB] Invalid input — TrieB only accepts letters and digits (no symbols or spaces).");
                        check2=false;
                    }
                }
                if(check2)
                {
                    if (tb.startsWith(prefix)) {
                        System.out.println("[TrieB] " + tb.startsWith(prefix)+" - " + prefix + " is a valid prefix");
                    }
                    if (!tb.startsWith(prefix)) {
                        System.out.println("[TrieB] " + tb.startsWith(prefix)+" - " + prefix + " is not a valid prefix");
                    }
                }

            }
            if (num == 0)
            {
                state = 0;
            }
            break;

        }
    }
    }
    */


    TrieA ta = new TrieA();
    for (String w : new String[]{"app", "apple", "application", "bat", "batman", "cat"})
        ta.insert(w);
    TrieB tb = new TrieB();
    for (String w : new String[]{"Apple", "apple", "App", "Batman99", "CAT", "cat", "R2D2"})
        tb.insert(w);


    System.out.println("=== TrieA: Exact Word Tests ===");
    System.out.println(ta.search("apple"));        // true
    System.out.println(ta.search("app"));          // true
    System.out.println(ta.search("appl"));         // false — prefix only
    System.out.println(ta.search("bat"));          // true
    System.out.println(ta.search("dog"));          // false

    System.out.println("\n=== TrieA: Prefix Tests ===");
    System.out.println(ta.startsWith("appl"));     // true
    System.out.println(ta.startsWith("batm"));     // true
    System.out.println(ta.startsWith("d"));        // false

    System.out.println("\n=== TrieA: Validation Tests ===");
    try {
        ta.insert("Hello");                         // uppercase H — must be rejected
        System.out.println("ERROR: should have thrown");
    } catch (IllegalArgumentException e) {
        System.out.println("Correctly rejected: " + e.getMessage());
    }
    try {
        ta.insert("hi5");                           // digit — must be rejected
        System.out.println("ERROR: should have thrown");
    } catch (IllegalArgumentException e) {
        System.out.println("Correctly rejected: " + e.getMessage());
    }

// ============================================================
// VARIANT B — HashMap, any alphanumeric character
// ============================================================

    System.out.println("\n=== TrieB: Exact Word Tests ===");
    System.out.println(tb.search("Apple"));        // true
    System.out.println(tb.search("apple"));        // true  (different entry — case-sensitive)
    System.out.println(tb.search("App"));          // true
    System.out.println(tb.search("app"));          // false — was never inserted
    System.out.println(tb.search("Batman99"));     // true
    System.out.println(tb.search("batman99"));     // false — case-sensitive
    System.out.println(tb.search("R2D2"));         // true
    System.out.println(tb.search("R2D"));          // false — prefix only

    System.out.println("\n=== TrieB: Prefix Tests ===");
    System.out.println(tb.startsWith("App"));      // true  (matches "App" and "Apple")
    System.out.println(tb.startsWith("Bat"));      // true
    System.out.println(tb.startsWith("R2"));       // true
    System.out.println(tb.startsWith("dog"));      // false

    System.out.println("\n=== TrieB: Validation Tests ===");
    try {
        tb.insert("hello world");                   // space — must be rejected
        System.out.println("ERROR: should have thrown");
    } catch (IllegalArgumentException e) {
        System.out.println("Correctly rejected: " + e.getMessage());
    }
    try {
        tb.insert("hi!");                           // punctuation — must be rejected
        System.out.println("ERROR: should have thrown");
    } catch (IllegalArgumentException e) {
        System.out.println("Correctly rejected: " + e.getMessage());
    }


}
