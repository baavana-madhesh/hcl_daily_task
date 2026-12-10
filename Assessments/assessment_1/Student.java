public class Student{
    private int studentid;
    private String studentName;
    private String department;
    private int semester;
    private double subject_1;
    private double subject_2;
    private double subject_3;
    public Student( int studentid,String studentName,String department,int semester, double subject_1,double subject_2,double subject_3)
    {
        this.studentid=studentid;
        this.studentName=studentName;
        this.department=department;
        this.semester=semester;
        this.subject_1=subject_1;
        this.subject_2=subject_2;
        this.subject_3=subject_3;
    }
    public  String getName()
    {
        return this.studentName;
    }
    public  int getId()
    {
        return this.studentid;
    }
    public  String getDepartment()
    {
        return this.department;
    }
    public  int getSemester()
    {
        return this.semester;
    }
    public  double getSub_1()
    {
        return this.subject_1;
    }
    public  double getSub_2()
    {
        return this.subject_2;
    }

    public double getSub_3()
    {
        return this.subject_3;
    }
    public  double getTotal()
    {
        return subject_1+subject_2+subject_3;
    }
    public double getPercentage()
{
    return (getTotal() / 300) * 100;
}


}