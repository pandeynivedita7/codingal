//Problem: Create a Classroom class that tracks 5 student grades using an array instance variable.
public class Classroom
{
    private double[] grades;// Declaring array accessible to all methods in the class

    public Classroom()
    {
        grades = new double[5];// Initialize the array with a size of 5 default value 0.0
    }

    public void setGrade(int index, double grade)
    {
        if (index >= 0 && index < grades.length)
        {
            grades[index] = grade;//grade[3]=5;
        }
    }

    public double getGrade(int index)
    {
        if (index >= 0 && index < grades.length)
        {
            return grades[index];
        }

        return -1;
    }

    public void displayGrades()
    {
        for (int i = 0; i < grades.length; i++)
        {
            System.out.println("Grade " + i + ": " + grades[i]);
        }
    }

    public static void main(String[] args)
    {
        Classroom c = new Classroom();

        c.setGrade(0, 85.5);
        c.setGrade(1, 90.0);
        c.setGrade(2, 78.5);
        c.setGrade(3, 92.0);
        c.setGrade(4, 88.5);

        c.displayGrades();

        System.out.println("Grade at index 2: " + c.getGrade(2));
    }
}
