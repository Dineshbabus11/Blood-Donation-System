import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import org.apache.logging.log4j.*;
public class PrinterClass{
	public static void print(String tbname,String url,String user,String password,HttpServletResponse res){
		try{
			
            Class.forName("org.postgresql.Driver");
            Connection con=DriverManager.getConnection(url,user,password);
            String sql="SELECT * FROM "+tbname;
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            PrintWriter out=res.getWriter();
            ResultSetMetaData rsmd=rs.getMetaData();
            int cols=rsmd.getColumnCount();
            out.println("<table style='border:1px solid black;border-collapse:collapse;'>");
            out.println("<tr>");
            for(int i=1;i<=cols;i++){
                out.println("<th style='border:1px solid black;padding:5px;'>"+rsmd.getColumnName(i)+"</th>");
            }
            out.println("</tr>");
            while(rs.next()){
                out.println("<tr>");
                for(int i=1;i<=cols;i++){
                    out.println("<td style='border:1px solid black;padding:5px;'>"+rs.getString(i)+"</td>");
                }
                out.println("</tr>");
            }
            out.println("</table>");
        }
        catch(Exception e){
            System.out.println(e);
        }
	}
}