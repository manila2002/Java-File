import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class marksCalculator{
    public static void main(String[] args){
    BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
    try{
        System.out.print("Enter the number of subjects = ");
        int numSubjects=Integer.parseInt(reader.readLine());
        double marks[]=new double[numSubjects];
        double total=0;
        for(int i=0;i<numSubjects;i++){
            System.out.println("Enter the marks of subjects "+(i+1)+" (out of 100)");
            marks[i]=Double.parseDouble(reader.readLine());
            total=total+marks[i];
        }
        double average=total/numSubjects;
        String Grade;
        if(average>=90){
            Grade="A+";
        }
        else if(average>=80){
            Grade="A";
        }
        else if(average>=70){
            Grade="B";
        }
        else if(average>=60){
            Grade="B";
        }
        else if(average>=50){
            Grade="C";
        }
        else if(average>=40){
            Grade="D";
        }
        else{
            Grade="F";
        }
        System.out.println("~~~~~Result~~~~~");
        System.out.println("Total marks = "+total+"/"+(numSubjects*100));
        System.out.println("Average percentae = "+average+"%");
        System.out.println("Grade is = "+Grade);
    }
    catch(IOException e){
        System.out.println("An error occured while reading output");
    }
    catch(NumberFormatException e){
        System.out.println("Invalid Input,Please enter numeric value");
    }

    }
}