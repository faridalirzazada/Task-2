public class Student {
    private String name;
    private int studentId;
    private double grade;

    public Student(String name, int studentId, double grade) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void displayInfo(){
        System.out.println(getName() + " " + getStudentId() + " " + getGrade());
    }

    public void updateGrade(double newGrade){
        setGrade(newGrade);
    }

    public boolean isPassed(){
        if(getGrade() > 50){
            return true;
        }
        else {
            return false;
        }
    }

    public char getGradeLetter(){
        if(getGrade() >= 90) return 'A';
        else if(getGrade() >= 80) return 'B';
        else if(getGrade() >= 70) return 'C';
        else if(getGrade() >= 60) return 'D';
        else return 'F';
    }


}
