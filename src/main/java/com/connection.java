
package com;

import java.sql.Connection;
import java.sql.DriverManager;

public class connection {
	public static Connection getConnection()
    {
        Connection con = null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/music_event","root","Sandhiya200310");
        }
        catch(Exception d)
        {
            System.out.println(d);
        }
        return con;
    }
}
