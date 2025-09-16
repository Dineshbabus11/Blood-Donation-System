import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import org.apache.logging.log4j.*;

@WebServlet("/addWillingness")
public class AddWillingness extends HttpServlet{
	private static final Logger logger=LogManager.getLogger(AddWillingness.class);
	static String url="jdbc:postgresql://localhost:5432/BDDB";
	static String user="postgres";
	static String password="1234";

	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		String name=req.getParameter("name");
		int age=Integer.parseInt(req.getParameter("age"));
		String bg=req.getParameter("bg");
		String gender=req.getParameter("gender");
		String contact=req.getParameter("contact");
		String address=req.getParameter("address");
		String date=req.getParameter("date");

		try{
			logger.info("Add willingness request Received!");
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(url,user,password);
			String sql="INSERT INTO Willingness(Name,Age,BloodGroup,Gender,ContactNumber,Address,LastDonated,Status) VALUES (?,?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1,name);
			ps.setInt(2,age);
			ps.setString(3,bg);
			ps.setString(4,gender);
			ps.setString(5,contact);
			ps.setString(6,address);
			ps.setDate(7,java.sql.Date.valueOf(date));
			ps.setString(8,"Yet to donate");
			ps.executeUpdate();
			PrintWriter out=res.getWriter();
			out.println("Willingness Added!");
			logger.info("Add willingness added!");
			MessageSend.notifyReceiver(bg);
			logger.info("Message sent to Receiver!");
		}
		catch(Exception e){
			logger.error("Error in adding in willingness!",e);
		}
	}
}
