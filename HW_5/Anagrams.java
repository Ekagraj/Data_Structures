/**
 * Name : Ekagra Jain
 * I pledge my honor that I have abided by the Stevens honor System.
 */
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*This code rearranges the letters of a different word or phrase, typically using all the original letters exactly once.*/
public class Anagrams {
    final Integer[] primes =
            {2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
            31, 37, 41, 43, 47, 53, 59, 61, 67,
            71, 73, 79, 83, 89, 97, 101};
    Map<Character, Integer> letterTable;
    Map<Long, ArrayList<String>> anagramTable;

    public Anagrams() {
        buildLetterTable();
        anagramTable = new HashMap<Long, ArrayList<String>>();
    }

    /*This function invoked by the constructor for the class Anagrams and builds
    *the hash table letterTable which consists of the following entries:
    * { a =2 , b =3 , c =5 , d =7 , e =11 , f =13 , g =17 , h =19 , i =23 , j =29 , k =31 , l =37 ,
    * m =41 , n =43 , o =47 , p =53 , q =59 , r =61 , s =67 , t =71 , u =73 , v =79 , w =83 ,
    * x =89 , y =97 , z =101}*/
    public void buildLetterTable() {
        letterTable = new HashMap<>();
        char letter = 'a';
        int num = 0;
        for (int i = 0; i < 26; i++) {
            letterTable.put(letter, primes[num]);
            letter++;
            num++;
        }
    }

    /*This function computes the hash code of the string s passed as argument,
    *and adds this word to the hash table anagramTable
    * */
    public void addWord(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("String is Empty");
        }
        long hash= myHashCode(s.toLowerCase());
        if (!anagramTable.containsKey(hash)) {
            anagramTable.put(hash, new ArrayList<>());
        }
        anagramTable.get(hash).add(s);
    }

    /*This function, given a string s, computes its hash code.
    *A requirement for myHashCode is that all the anagrams of a word should receive the same hash code.
    *With that aim, this function resorts to the fundamental theorem of arithmetic. */
    public long myHashCode(String s) {
        if(s.isEmpty()){
            throw new IllegalArgumentException("String is Empty");
        }
        long hash_code = 1;
        String lower_String = s.toLowerCase();
        for(char i: lower_String.toCharArray()){
            Integer factor = letterTable.get(i);
            hash_code *= factor;
        }
        return hash_code;
    }

    /*This function receives the name of a text file containing words, one per line, and builds the hash table anagramTable*/
    public void processFile(String s) throws IOException {
        FileInputStream fstream = new FileInputStream(s);
        BufferedReader br = new BufferedReader(new InputStreamReader(fstream));
        String strLine;
        while ((strLine = br.readLine()) != null) {
            this.addWord(strLine);
        }
        br.close();
    }

    /*This method returns the entries in the anagramTable that have the largest number of anagrams.
    *It returns a list of them since there may be more than one list of anagrams with a maximal size */
    public ArrayList<Map.Entry<Long, ArrayList<String>>> getMaxEntries() {
        ArrayList<Map.Entry<Long, ArrayList<String>>> array = new ArrayList<>();
        int Max_Entry = 0;
        for (Map.Entry<Long, ArrayList<String>> i : anagramTable.entrySet()) {
            if (i.getValue().size() < Max_Entry) ;
            else if (i.getValue().size() > Max_Entry) {
                array.clear();
                array.add(i);
                Max_Entry = i.getValue().size();
            } else {
                array.add(i);
            }
        }
        return array;
    }

    /* This function reads all the strings in a file, place them in the hash table of anagrams
    *and then iterate over the hash table to report which words have the largest number of anagrams*/
    public static void main(String[] args) {
        Anagrams a = new Anagrams();
        final long startTime = System.nanoTime();
        try {
            a.processFile("words_alpha.txt");
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        ArrayList<Map.Entry<Long, ArrayList<String>>> maxEntries = a.getMaxEntries();
        final long estimatedTime = System.nanoTime() - startTime;
        final double seconds = ((double) estimatedTime / 1000000000);
        System.out.println("Time: " + seconds);
        System.out.println("List of max anagrams: " + maxEntries);
    }
}
