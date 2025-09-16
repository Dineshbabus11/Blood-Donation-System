import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import org.apache.logging.log4j.*;


@WebServlet("/buyBlood")
public class BuyBlood extends HttpServlet{
	private static final Logger logger=LogManager.getLogger(BuyBlood.class);
	static String url="jdbc:postgresql://localhost:5432/BDDB";
	static String user="postgres";
	static String password="1234";

	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		String name=req.getParameter("name");
		int age=Integer.parseInt(req.getParameter("age"));
		String bg=req.getParameter("bg");
		String gender=req.getParameter("gender");
		String contact=req.getParameter("contact");
		String address=req.getParameter("address");
		java.sql.Date date=new java.sql.Date(System.currentTimeMillis());
		int qty=Integer.parseInt(req.getParameter("qty"));

		try{
			logger.info("Request to buy blood received");
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(url,user,password);
			String sql="SELECT TotalQuantity FROM BloodReport WHERE BloodGroup=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1,bg);
			ResultSet rs=ps.executeQuery();
			int avb=0;
			String status;
			int rem=0;
			if(rs.next()){
				avb=rs.getInt("TotalQuantity");
			}
			if(avb>=qty){
				status="Bought";
				rem=0;
				updateBlood(bg,qty,con);
			}
			else if(avb>0){
				status="Partially Bought";
				rem=qty-avb;
				updateBlood(bg,avb,con);
				checkAvailability(bg,rem,con);
			}
			else{
				status="Needed";
				rem=qty;
				checkAvailability(bg,qty,con);
			}
			String insert="INSERT INTO Receiver(Name,Age,BloodGroup,Gender,ContactNumber,Address,Date,Quantity,Status,RemainingBlood) VALUES (?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement ps2=con.prepareStatement(insert);
			ps2.setString(1,name);
			ps2.setInt(2,age);
			ps2.setString(3,bg);
			ps2.setString(4,gender);
			ps2.setString(5,contact);
			ps2.setString(6,address);
			ps2.setDate(7,date);
			ps2.setInt(8,qty);
			ps2.setString(9,status);
			ps2.setInt(10,rem);
			int num=ps2.executeUpdate();
			if(num==1){
				out.println("Buy blood successfully");
				logger.info("Buy was successfull");
			}
			if(status.equals("Needed")||status.equals("Partially Bought")){
    				MessageSend.notifyWillingness(bg);
					logger.info("Message sent to willingness!");
			}
		}
		catch(Exception e){
			logger.error("Error to buy blood",e);;
		}
	}
	
	public void updateBlood(String bg,int qty,Connection con)throws SQLException{
		String query="UPDATE BloodReport SET TotalQuantity=TotalQuantity-? WHERE BloodGroup=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,qty);
		ps.setString(2,bg);
		ps.executeUpdate();
	}

	public void checkAvailability(String bg,int qty,Connection con)throws SQLException{
		System.out.println("Checking availability for "+qty+" units of "+bg);
	}
}
