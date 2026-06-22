import java.util.*;
public class Student
{
    private String studentID;
    private String name;
    private String group;
    private ArrayList<Integer> marks;
    private double avgMark;
    
    public Student(String StudentID, String name, String group, ArrayList<Integer> marksList, double avgMark)
    {
        this.studentID = StudentID;
        this.name = name;
        this.group = group;
        this.marks = marksList;
        this.avgMark = avgMark;
    }
    
    public void setStudentID(String studentID){this.studentID=studentID;}
    public void setName(String name){this.name=name;}
    public void setGroup(String group){this.group=group;}
    public void setMark(int Mark, int index) {marks.set(Mark, index);}
    public void setavgMark(double avgMark){this.avgMark=avgMark;}
    
    public String getStudentID(){return studentID;}
    public String getName(){return name;}
    public String getGroup(){return group;}
    public int getMark(int index) {return marks.get(index);}
    public double getavgMark(){return avgMark;}
    
    public String toString()
    {
         return String.format("| %-10s | %-50s | %-8s | %-13d | %-8d | %-8d | %-8d | %-13.2f |", studentID, name, group,
        marks.get(0),   // Bahasa Melayu
        marks.get(1),   // English
        marks.get(2),   // Science
        marks.get(3),   // History
        avgMark
    );
    }
}