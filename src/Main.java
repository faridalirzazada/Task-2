//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Student student1 = new Student("Ali", 101, 75);
    Student student2 = new Student("Sara", 102, 45);


    student1.displayInfo();
    student2.displayInfo();

    student2.updateGrade(65);

    System.out.println(student1.isPassed());
    System.out.println(student2.isPassed());

    System.out.println(student1.getGradeLetter());
    System.out.println(student2.getGradeLetter());

}
