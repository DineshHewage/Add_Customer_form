package togakade;
import com.mysql.cj.xdevapi.Result;
import java.sql.*;
public class Togakade {
    public static void main(String[] args) {
        try {
            String SQL="Select * from customer";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost/thogaKade", "root", "Dinesh@12345");          
            Statement stm= conn.createStatement();
            ResultSet rst = stm.executeQuery(SQL);
            //stm.execute(SQL);
            
            while (rst.next()){
                String id = rst.getString("id");
                String name = rst.getString("name");
                String address = rst.getString("Address");
                double salary = rst.getDouble("Salary");
                System.out.println(id + "\t" + name + "\t" + address + "\t"  + salary);
            };//return type of next() is boolen
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver not found...");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    } 
}
