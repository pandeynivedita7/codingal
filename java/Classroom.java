/**/public class Classroom
{
    private double[] grades;

    public Classroom()
    {
        grades = new double[5];
    }

    public void setGrade(int index, double grade)
    {
        if (index >= 0 && index < grades.length)
        {
            grades[index] = grade;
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
}