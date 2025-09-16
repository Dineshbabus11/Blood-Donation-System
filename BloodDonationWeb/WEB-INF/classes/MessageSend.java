import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import java.util.*;
import java.sql.*;

public class MessageSend{
	static String url="jdbc:postgresql://localhost:5432/BDDB";
    static String user="postgres";
    static String password="aaaa";
	static String acc_sid="ACxxxxxxxxxxxxxxxxxxxx";
	static String auth_token="xxxxxxxxxxxxxxxxxxxx";
	public static void sendSMS(String to, String s) {
        try{
       		Twilio.init(acc_sid,auth_token);
			Message msg=Message.creator(new PhoneNumber("+91"+to),new PhoneNumber("+XXXXXXXXXX"),s).create();
			System.out.println("The msg is sent to : "+to);
       	} 
		catch(Exception e){
            System.out.println(e);
        }
    }

	public static void notifyReceiver(String bg){
		try{
			Connection con=DriverManager.getConnection(url,user,password);
			String query="SELECT * FROM Receiver WHERE BloodGroup=? AND (Status='Needed' OR Status='Partially Bought')";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,bg);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				String number=rs.getString("ContactNumber");
				String name=rs.getString("Name");
				String msg="Hello, "+name+"! Blood Group "+bg+" is available.";
				sendSMS(number,msg);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
	
	public static void notifyWillingness(String bg){
		try{
			Connection con=DriverManager.getConnection(url,user,password);
			String query="SELECT * FROM Willingness WHERE BloodGroup=? AND (Status='Yet to donate')";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,bg);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				String number=rs.getString("ContactNumber");
				String name=rs.getString("Name");
				String msg="Hello, "+name+"! Blood Group "+bg+" is needed! Are you ok to give?.";
				sendSMS(number,msg);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}