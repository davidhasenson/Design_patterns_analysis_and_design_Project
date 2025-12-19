package exercise5;

public class StudentController {
    private Student student;
    private StudentView view;

    public StudentController(){
        student = new Student();
        view = new StudentView();
    }

    public void setStudentName(String name) {
        student.setName(name);
    }

    public String getStudentName() {
        return student.getName();
    }

    public void setStudentRollNo(String rollNo) {
        student.setRollNo(rollNo);
    }

    public String getStudentRollNo() {
        return student.getRollNo();
    }

    public void updateView() {
        view.printStudentDetails(student.getRollNo(), student.getName());
    }
}
