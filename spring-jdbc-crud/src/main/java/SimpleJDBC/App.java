package SimpleJDBC;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class App 
{
    public static void main( String[] args ){
        System.out.println( "My Program started...." );
        //spring jdbc==>jdbcTemplete
        ApplicationContext context=new ClassPathXmlApplicationContext("SimpleJDBC/config.xml");
         JdbcTemplate template=context.getBean("jdbcTemplate",JdbcTemplate.class);
         //INSERT
         String query="insert into Students(id,name,city)values(?,?,?)";
         //fire query
         int result=template.update(query,9,"rk","banglore");
         System.out.println("number of record inserted..."+result);
         }
}