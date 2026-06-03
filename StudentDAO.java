import java.sql.*;
import java.util.*;
public class StudentDAO{
    //create 
    public void addStudent(Student student){
        String sql="insert into students values(?,?,?,?,?)";
        try(
            Connection con=DBconnection.getConnection();
            PreparedStatement pst=con.prepareStatement(sql)
        ){
            pst.setInt(1,student.getId());
            pst.setString(2,student.getName());
            pst.setInt(3,student.getAge());
            pst.setString(4,student.getCourse());
            pst.setDouble(5,student.getMarks());
            int rows=pst.executeUpdate();
            if(rows>0){
                System.out.println("Student added successfully");
            }
        }
        catch(Exception e){
            System.out.println("Database Error : "+ e.getMessage());
        }
            
    }
    //select
    public List<Student> getAllStudents(){
        List<Student> students=new ArrayList<>();
        String sql="select * from students";
        try(
            Connection con=DBconnection.getConnection();
            PreparedStatement pst=con.prepareStatement(sql);
            ResultSet rs=pst.executeQuery();
        )
        {
            while(rs.next()){
                Student student =new Student(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("course"),rs.getDouble("marks"));
                students.add(student);
            }
        }
        catch(Exception e){
            System.out.println("Database Error : "+e.getMessage());
        }
        
        return students;
    }
    //select students by id
    public Student findStudentById(int id){
        String sql="select * from students where id=?";
        try(
            Connection con=DBconnection.getConnection();
            PreparedStatement pst =con.prepareStatement(sql);
        ){
            pst.setInt(1,id);
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
                    return new Student(rs.getInt("id"),
                                rs.getString("name"),
                                rs.getInt("age"),
                                rs.getString("course"),
                                rs.getDouble("marks")
                );
            }
        }
        catch(Exception e){
            System.out.println("Database Error : "+e.getMessage());
        } 
        return null;   
    }

    //update student
    public void updateStudent(Student student){
        String sql="update students set name=?,age=?,course=?,marks=? where id =?";
        try(
            Connection con=DBconnection.getConnection();
            PreparedStatement pst=con.prepareStatement(sql);
        ){
            pst.setString(1,student.getName());
            pst.setInt(2,student.getAge());
            pst.setString(3, student.getCourse());
            pst.setDouble(4,student.getMarks());
            pst.setInt(5,student.getId());
            int rows=pst.executeUpdate();
            if(rows>0){
                System.out.println("Student Update Successful");
            }
            else{
                System.out.println("Student not found");
            }
        }
        catch(Exception e){
            System.out.println("Database Error : "+e.getMessage());
        }
    }

    //delete student
    public void deleteStudent(int id){
        String sql="delete from students where id=?";
        try(
            Connection con=DBconnection.getConnection();
            PreparedStatement pst=con.prepareStatement(sql);
        ){
            pst.setInt(1,id);
            int rows=pst.executeUpdate();
            if(rows>0){
                System.out.println("Student Deleted Successfully");
            }
            else{
                System.out.println("Student not found");
            }
        }
        catch(Exception e){
            System.out.println("Database Error : "+e.getMessage());
        }
    }
}


