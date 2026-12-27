
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;

public class WordAnalyzer implements Runnable {

    private String file;
    private HashSet<String> withoutRepeat;
    private String longest;
    private String shortest;
    private int longestLength;
    private int shortestLength;
    private int total;
    private int count;

    public WordAnalyzer(String file) {
        this.file=file;
        withoutRepeat=new HashSet<>();
        longest="";
        shortest="";
        longestLength=0;
        shortestLength=0;
        total=0;
        count=0;
    }

    @Override
    public void run() {
        try {
            File f=new File(file);
            Scanner scanner=new Scanner(f);

            while (scanner.hasNextLine()) {
                String word=scanner.nextLine();

                if (!word.isEmpty()) {
                    int length=word.length();

                    if (count==0) {
                        longest=word;
                        shortest=word;
                        longestLength=length;
                        shortestLength=length;
                    } else {
                        if (length>longestLength) {
                            longest=word;
                            longestLength=length;
                        }

                        if (length<shortestLength) {
                            shortest=word;
                            shortestLength=length;
                        }
                    }

                    total+=length;
                    count++;
                    withoutRepeat.add(word);
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: "+file);
        }
    }

    public HashSet<String> getWithoutRepeat() {
        return withoutRepeat;
    }

    public String getLongest() {
        return longest;
    }

    public String getShortest() {
        return shortest;
    }

    public int getLongestLength() {
        return longestLength;
    }

    public int getShortestLength() {
        return shortestLength;
    }

    public int getTotal() {
        return total;
    }

    public int getCount() {
        return count;
    }
}
