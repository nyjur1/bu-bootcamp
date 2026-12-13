import java.io.*;
import java.util.ArrayList;
//import java.util.stream.Gatherer.Integrator;
 
public class GradeAnalyzer {

    static int invalidlines = 0;
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        // Step 2: calculate statistics
        // Step 3: write and print report


        ArrayList<Integer> scores = readScores("scores.txt");
        double avg = calculateAverage(scores);

        if(scores.isEmpty()){
            System.out.println("No scores found");
            return;
        }

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;


        for(int score: scores) {
            if(score>highest){
                highest=score;
            }

            if(score<lowest){
                lowest=score;
            }
            
        }
        writeReport(scores, avg, highest, lowest, "report.txt");

    
    } 
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here
        invalidlines = 0;
        ArrayList<Integer> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if(line.isEmpty()){
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);
                    if (score>= 0 && score<=100){
                        scores.add(score);
                    }else{
                        System.out.println("Warning: Invalid Score: " + line);
                    }
                    
                } catch (NumberFormatException e) {
                    invalidlines++;
                     System.out.println("Warning: Invalid Score: " + line);
                }
               
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return scores; 
    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here
        if(scores.isEmpty()){
            return 0.0;
        }

        double total = 0.0;
        for(int score: scores){
            total+=score;
        }

        return total/scores.size();
    } 
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {

        // your code here

        int countA = 0; 
        int countB = 0; 
        int countC = 0; 
        int countD = 0; 
        int countF = 0;


        for(int score: scores){
            if(score>=90){
                countA++;
            } else if (score>=80) {
                countB++;
            } else if (score>=70){
                countC++;
            } else if (score>=60){
                countD++;
            }
            else{
                countF++;
            }
        }

        String report = "=== Grade Analysis Report ===\n";

        report += String.format("Total scores processed: %d%n", scores.size());
        report+= String.format("Invalid lines skipped: %d%n", invalidlines);

        report += String.format("Average score: %.2f%n", avg);
        report += String.format("Highest score: %d%n", high);
        report += String.format("Lowest score: %d%n", low);

        report += "\nGrade distribution:\n";

        report += String.format("A (90-100):   %d%n", countA);
        report += String.format("B (80-89):    %d%n", countB);
        report += String.format("C (70-79):    %d%n", countC);
        report += String.format("D (60-69):    %d%n", countD);
        report += String.format("F (below 60): %d%n", countF);

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))){
            writer.write(report);
        }catch(IOException e){
            System.out.println("Could not write file: " + e.getMessage());
        }

        System.out.println(report);


    }
} 
