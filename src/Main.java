import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        HashMap<String,WordAnalyzer> results=new HashMap<>();

        ExecutorService executor=Executors.newFixedThreadPool(20);

        for (int i=1;i<=20;i++) {
            String file="assets/file_"+i+".txt";

            WordAnalyzer analyzer=new WordAnalyzer(file);

            results.put(file,analyzer);

            executor.execute(analyzer);
        }

        executor.shutdown();

        try {
            executor.awaitTermination(Long.MAX_VALUE,TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            System.out.println("Program interrupted!");
            return;
        }

        HashSet<String> withoutRepeat=new HashSet<>();

        String longest="";
        String shortest="";

        int longestLength=0;
        int shortestLength=0;

        int total=0;
        int count=0;

        for (WordAnalyzer analyzer : results.values()) {

            withoutRepeat.addAll(analyzer.getWithoutRepeat());

            if (analyzer.getCount()>0) {

                if (count==0) {
                    longest=analyzer.getLongest();
                    shortest=analyzer.getShortest();

                    longestLength=analyzer.getLongestLength();
                    shortestLength=analyzer.getShortestLength();
                } else {

                    if (analyzer.getLongestLength()>longestLength) {
                        longest=analyzer.getLongest();
                        longestLength=analyzer.getLongestLength();
                    }

                    if (analyzer.getShortestLength()<shortestLength) {
                        shortest=analyzer.getShortest();
                        shortestLength=analyzer.getShortestLength();
                    }
                }
            }

            total+=analyzer.getTotal();
            count+=analyzer.getCount();
        }

        System.out.println("Number of unique words: "+withoutRepeat.size());

        System.out.println("Longest word: "+longest);
        System.out.println("Longest length: "+longestLength);

        System.out.println("Shortest word: "+shortest);
        System.out.println("Shortest length: "+shortestLength);

        double average=(double)total/count;

        System.out.println("Average length: "+average);
    }
}