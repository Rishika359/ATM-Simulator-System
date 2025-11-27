package bank.management.system;
import java.sql.*;
 

public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
//            Class.forName(com.mysql.cj.jdbc.Driver);//register driver
            c=DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","R@konde#Rish06");//create connection
            s=c.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
    }
   
    
}
