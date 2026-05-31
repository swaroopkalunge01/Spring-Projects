package StudentDaoConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import SimpleJDBC.Student;
import StudentDao.StudentDaoimpl;

public class App {
    public static void main(String[] args) {
        System.out.println("My Program started....");

        ApplicationContext context = new AnnotationConfigApplicationContext(StudentDao.JdbcConfig.class); // Fixed import

        StudentDaoimpl studentdao = context.getBean("studentdao", StudentDaoimpl.class);

        // INSERT
        Student student = new Student();
        student.setStudentId(999);
        student.setStudentName("akash");
        student.setStudentAddress("bombay");

        int result = studentdao.insert(student);
        System.out.println("Student added: " + result);
    }
}