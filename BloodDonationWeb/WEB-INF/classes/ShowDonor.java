import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;

@WebServlet("/showDonor")
public class ShowDonor extends HttpServlet{
    static String url="jdbc:postgresql://localhost:5432/BDDB";
    static String user="postgres";
    static String password="1234";

    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        PrinterClass.print("Donor",url,user,password,res);
    }
}
