package JDBCTemplete;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        EmployeeDao employeeDao = context.getBean(EmployeeDao.class);
        System.out.println("App started...");

        // Insert
        Employee emp = new Employee();
        emp.setName("ram");
        emp.setSalary(5000);
        employeeDao.insert(emp);
        
        Employee emp1 = new Employee();
        emp1.setName("om");  // Fixed: should be emp1, not emp
        emp1.setSalary(500); // Fixed: should be emp1, not emp
        employeeDao.insert(emp1);

        context.close();
    }
}