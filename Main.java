import java.sql.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        StudentDAO dao=new StudentDAO();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println();
            System.out.println("=====STUDENT MANAGEMENT SYSTEM=====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Statistics");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1: {
                    try{
                        System.out.print("Enter ID : ");
                        int id=sc.nextInt();
                        sc.nextLine();
                        Student existing = dao.findStudentById(id);
                        if(existing != null){
                            System.out.println("ID already exists!");
                            break;
                        }
                        System.out.print("Enter Name : ");
                        String name=sc.nextLine();
                        if(name.trim().isEmpty()){
                            System.out.println("Name cannot be empty!");
                            break;
                        }
                        System.out.print("Enter Age : ");
                        int age=sc.nextInt();
                        if(age<=0){
                            System.out.println("Invalid Age!");
                            break;
                        }
                        sc.nextLine();
                        System.out.print("Enter Course : ");
                        String course=sc.nextLine();
                        if(course.trim().isEmpty()){
                            System.out.println("Course cannot be empty!");
                            break;
                        }
                        System.out.print("Enter Marks : ");
                        double marks=sc.nextDouble();
                        if(marks<0 || marks>100){
                            System.out.println("Invalid Marks");
                            break;
                        }

                        Student stu=new Student(id,name,age,course,marks);
                        dao.addStudent(stu);
                    }
                    catch(Exception e){
                        System.out.println("Invalid Input");
                        sc.nextLine();
                    }
                    break;
                }
                
                case 2:
                    List<Student> stud=new ArrayList<>();
                    stud=dao.getAllStudents();
                    for(Student s: stud){
                        System.out.println(s);
                    }
                    break;

                case 3: {
                    System.out.print("Enter ID : ");
                    int id=sc.nextInt();
                    Student s=dao.findStudentById(id);
                    if(s!=null){
                        System.out.println(s);
                    }
                    else{
                        System.out.println("Student not found!");
                    }
                    break;
                }

                case 4 : {
                    System.out.print("Enter Student ID : ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    Student existingStudent=dao.findStudentById(id);
                    if(existingStudent==null){
                        System.out.println("Student not found ");
                        break;
                    }
                    else{
                        System.out.print("Enter new name : ");
                        String name=sc.nextLine();

                        System.out.print("Enter new age : ");
                        int age=sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new course : ");
                        String course=sc.nextLine();

                        System.out.print("Enter new marks : ");
                        Double marks=sc.nextDouble();

                        Student s=new Student(id,name,age,course,marks);
                        dao.updateStudent(s);
                        break;
                    }
                }
                case 5 : {
                    System.out.print("Enter Student ID to Delete : ");
                    int id=sc.nextInt();
                    dao.deleteStudent(id);
                    break;
                }

                case 6 : {
                    List<Student> students=dao.getAllStudents();
                    if(students.isEmpty()){
                        System.out.println("No Students Found");
                        break;
                    }
                    //number of total students
                    System.out.println("\nTotal Number of Students : "+ students.size());
                    System.out.println();
                    //average marks of students
                    double averageMarks=students.stream().
                            mapToDouble(Student::getMarks)        //converts student object to marks only
                            .average()
                            .orElse(0);
                    System.out.println("Average Marks : "+averageMarks);
                    System.out.println();

                    //highest marks student

                    Student topper =students.stream()
                    .max((s1,s2)->Double.compare(s1.getMarks(),s2.getMarks()))
                    .orElse(null);

                    System.out.println("Top Student : \n"+topper);
                    System.out.println();
                    //students above 80 marks

                    System.out.println("\nStudents above 80 Marks");
                    System.out.println();
                    students.stream()
                    .filter(s->s.getMarks()>80)
                    .forEach(System.out::println);

                }

                case 7 :{
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
                }

                default:{
                    System.out.println("Invalid choice! ");
                }
            }
        }
    }
}
