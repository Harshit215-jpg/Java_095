

abstract class student {
    String name;
    int rollno;
    student(String name , int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
    abstract void attend_class();
    abstract void give_exam();
}
