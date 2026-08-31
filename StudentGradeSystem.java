import java.util.*;

public class StudentGradeSystem {
    void StudentDetails(){
        String Name;
        long RollNo;
        byte Java, Python, C;
        short Total;
        float Per;

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Name:");
        Name=sc.nextLine();

        System.out.println("Enter Roll No:");
        RollNo=sc.nextLong();

        System.out.println("Enter marks of Java,Python,C:");
        Java=sc.nextByte();
        Python=sc.nextByte();
        C=sc.nextByte();

        Total=(short)(Java+Python+C);
        Per=(Total*100.0f)/300;

        if(Per>=90){
            System.out.println("Grade A");
        }
        else if(80<=Per && Per<90){
            System.out.println("Grade B");
        }
        else if(60<=Per && Per<80){
            System.out.println("Grade C");
        }
        else{
            System.out.println("Grade D");
        }

        System.out.printf("Total is:%d%n",Total);
        System.out.printf("Percentage is:%.2f",Per);
    }

    public static void main(String[] args){
        StudentGradeSystem obj=new StudentGradeSystem();
        obj.StudentDetails();
    }
}