package Level1Practice;

public class Marks {
    String studentName;
    int maths;
    int social;
    int science;

    void calculateAverageMarks() {

        int totalMarks = maths + social + science;
        double averageMarks = totalMarks / 3.0;

        System.out.println("Student Mark List");
        System.out.println();
        System.out.println("Student Name: " + studentName);
        System.out.println("Maths Marks: " + maths);
        System.out.println("Social Marks " + social);
        System.out.println("Science: " + science);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);
    }

    public static void main(String[] args) {
        Marks s1 = new Marks();

        s1.studentName = "Gavi";
        s1.maths = 77;
        s1.social = 88;
        s1.science = 98;

        s1.calculateAverageMarks();

    }

}
