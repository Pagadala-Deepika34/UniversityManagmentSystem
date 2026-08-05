
package university.managment.system;

import java.sql.*;
public class Conn {
    Connection c;
    Statement s;
            Conn(){
                try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                c = DriverManager.getConnection("jdbc:mysql:///universitymanagmentsystem","root","3434");
                s = c.createStatement();
                }
                catch(Exception e){
                    e.printStackTrace();
                
                }
    
             }
    
}
    

