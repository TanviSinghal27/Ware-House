package warehouse_model;
import java.sql.*;

public class MyLib 
{
    public Connection create_connection()
    {
        Connection cn=null;
        try
        {
            //load the driver
            Class.forName("com.mysql.jdbc.Driver");

            //Create Connection between java and mysql server
            String dbpath="jdbc:mysql://localhost:3306/tanvi";
            String dbuser="root";
            String dbpass="";
            cn= DriverManager.getConnection(dbpath,dbuser,dbpass);
        }
        catch(Exception e)
        {
            System.out.println("MyLib : create_connection - "+e.getMessage());
        }
        return cn;
    }
    public String checkLogin(String email, String password)
    {
        String ut=null;
        try
        {
            Connection cn=create_connection();
            String sql="select * from logindata where email=? and pass=?";
            PreparedStatement p1=cn.prepareStatement(sql);
            p1.setString(1, email);
            p1.setString(2, password);
            ResultSet r1=p1.executeQuery();
            if(r1.next())
            {
                ut=r1.getString("usertype");
            }
        }
        catch(Exception e)
        {
            javax.swing.JOptionPane.showMessageDialog(null, ""+e);
        }
        return ut;
    }
}
    
   