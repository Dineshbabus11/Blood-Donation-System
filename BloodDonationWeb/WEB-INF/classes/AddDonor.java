import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import org.apache.logging.log4j.*;
@WebServlet("/addDonor")
public class AddDonor extends HttpServlet{
	private static final Logger logger=LogManager.getLogger(AddDonor.class);
    static String url="jdbc:postgresql://localhost:5432/BDDB";
    static String user="postgres";
    static String password="1234";

    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        String fromWillingness=req.getParameter("fromWillingness");
        PrintWriter out=res.getWriter();
        try{
			logger.info("AddDonor request received, fromWillingness={}", fromWillingness);
            Class.forName("org.postgresql.Driver");
            Connection con=DriverManager.getConnection(url,user,password);
            if("Y".equalsIgnoreCase(fromWillingness)){
                int wid=Integer.parseInt(req.getParameter("wid"));
                int qty=Integer.parseInt(req.getParameter("qty"));
                java.sql.Date date=new java.sql.Date(System.currentTimeMillis());

                String fetch="SELECT * FROM Willingness WHERE ID=? AND Status='Yet to donate'";
                PreparedStatement ps=con.prepareStatement(fetch);
                ps.setInt(1,wid);
                ResultSet rs=ps.executeQuery();

                if(rs.next()){
                    String name=rs.getString("Name");
                    int age=rs.getInt("Age");
                    String bg=rs.getString("BloodGroup");
                    String gender=rs.getString("Gender");
                    String contact=rs.getString("ContactNumber");
                    String address=rs.getString("Address");

                    String insert="INSERT INTO Donor(Name,Age,BloodGroup,Gender,ContactNumber,Address,DonationDate,Quantity) VALUES(?,?,?,?,?,?,?,?)";
                    PreparedStatement ps2=con.prepareStatement(insert);
                    ps2.setString(1,name);
                    ps2.setInt(2,age);
                    ps2.setString(3,bg);
                    ps2.setString(4,gender);
                    ps2.setString(5,contact);
                    ps2.setString(6,address);
                    ps2.setDate(7,date);
                    ps2.setInt(8,qty);
                    ps2.executeUpdate();

                    String update="UPDATE Willingness SET Status='Donated',LastDonated=? WHERE ID=?";
                    PreparedStatement ps3=con.prepareStatement(update);
                    ps3.setDate(1,date);
                    ps3.setInt(2,wid);
                    ps3.executeUpdate();

                    updateBlood(bg,qty,con);

                    out.println("Donor added from Willingness!");
                }
				else{
                    out.println("No matching Willingness!");
                }
            }
			else{
                String name=req.getParameter("name");
                int age=Integer.parseInt(req.getParameter("age"));
                String bg=req.getParameter("bg");
                String gender=req.getParameter("gender");
                String contact=req.getParameter("contact");
                String address=req.getParameter("address");
                String date=req.getParameter("date");
                int qty=Integer.parseInt(req.getParameter("qty"));

                String insert="INSERT INTO Donor(Name,Age,BloodGroup,Gender,ContactNumber,Address,DonationDate,Quantity) VALUES (?,?,?,?,?,?,?,?)";
                PreparedStatement ps=con.prepareStatement(insert);
                ps.setString(1,name);
                ps.setInt(2,age);
                ps.setString(3,bg);
                ps.setString(4,gender);
                ps.setString(5,contact);
                ps.setString(6,address);
                ps.setDate(7,java.sql.Date.valueOf(date));
                ps.setInt(8,qty);
                ps.executeUpdate();

                updateBlood(bg,qty,con);
                out.println("Donor added successfully!");
				logger.info("Donor successfully added.");
            }
        }
		catch(Exception e){
            logger.error("Error while adding donor", e);
        }
    }

    private void updateBlood(String bg,int qty,Connection con) throws SQLException{
        String update="UPDATE BloodReport SET TotalQuantity=TotalQuantity+? WHERE BloodGroup=?";
        PreparedStatement ps=con.prepareStatement(update);
        ps.setInt(1,qty);
        ps.setString(2,bg);
        int num=ps.executeUpdate();
        if(num==0){
            String insert="INSERT INTO BloodReport(BloodGroup,TotalQuantity) VALUES(?,?)";
            PreparedStatement ps2=con.prepareStatement(insert);
            ps2.setString(1,bg);
            ps2.setInt(2,qty);
            ps2.executeUpdate();
        }
		MessageSend.notifyReceiver(bg);
    }
}
