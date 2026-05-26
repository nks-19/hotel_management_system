import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HotelReservationSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String username = "root";
    private static final String password = "";
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        try {
            Connection conn=DriverManager.getConnection(url,username,password);
            while(true){
                System.out.println();
                System.out.println("HOTEL MANAGEMENT SYSTEM");
                System.out.println("1. Reserve a room");
                System.out.println("2. View Reservation");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. Exit");
                System.out.print("Choose an option:");
                int choice=sc.nextInt();
                switch(choice){
                    case 1:
                        reserveRoom(conn);
                        break;
                    case 2:
                        viewReservation(conn);
                        break;
                    case 3:
                        getRoomNumber(conn);
                        break;
                    case 4:
                        updateReservation(conn);
                        break;
                    case 5:
                        deleteReservation(conn);
                        break;
                    case 0:
                        exit();
                        sc.close();
                        conn.close();
                        return;
                    default:
                        System.out.println("Invalid Input please try again.");
                }
            }

        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }

    // 1. Reserve a room
    private static void reserveRoom(Connection conn){
        try{
            String sql="INSERT INTO reservations(guest_name, room_number, contact_number) VALUES(?,?,?)";
            PreparedStatement pstmt=conn.prepareStatement(sql);

            System.out.print("Enter guest name: ");
            String guestName=sc.next();
            System.out.print("Enter room number: ");
            int roomNumber=sc.nextInt();
            System.out.print("Enter Contact Number: ");
            String contactNumber=sc.next();

            pstmt.setString(1,guestName);
            pstmt.setInt(2,roomNumber);
            pstmt.setString(3,contactNumber);

            int rowsAffected=pstmt.executeUpdate();
            if(rowsAffected>0){
                System.out.println("Reservation Successful.");
            }
            else{
                System.out.println("Reservation failed.");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }


    // 2. View Reservation
    private static void viewReservation(Connection conn){
        try {
            Statement stmt=conn.createStatement();
            String sql="SELECT * FROM reservations";
            ResultSet rs=stmt.executeQuery(sql);

            System.out.println("Current Reservation: ");
            System.out.println();
            System.out.println("Reservation ID\tGuest Name\tRoom Number\tContact Number\tReservation Date");
            System.out.println("--------------------------------------------------------------------------------------------------");
            while(rs.next()){
                int reservationId=rs.getInt("reservation_id");
                String guestName=rs.getString("guest_name");
                int roomNumber=rs.getInt("room_number");
                String contactNumber=rs.getString("contact_number");
                String reservationDate=rs.getTimestamp("reservation_date").toString();
                System.out.println(reservationId+"\t\t"+guestName+"\t\t"+roomNumber+"\t\t"+contactNumber+"\t"+reservationDate);
                System.out.println("----------------------------------------------------------------------------------------------");
            }
            
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //3. Get Room Number
    private static void getRoomNumber(Connection conn){
        try{
            String sql="SELECT room_number FROM reservations WHERE reservation_id=? AND guest_name=?";
            PreparedStatement pstmt=conn.prepareStatement(sql);

            System.out.print("Enter Reservation ID: ");
            int reservationID=sc.nextInt();
            System.out.print("Enter Guest Name: ");
            String guestName=sc.next();

            pstmt.setInt(1,reservationID);
            pstmt.setString(2,guestName);

            ResultSet rs=pstmt.executeQuery();

            if(rs.next()){
                System.out.println("Room Number for reservation ID: "+reservationID+" and guest name: "+guestName+" is: "+rs.getInt("room_number"));
            }
            else{
                System.out.println("No reservation found for the given ID and guest name.");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    //4. Update Reservation
    private static void updateReservation(Connection conn){
        try{
            System.out.print("Enter Reservation ID to update: ");
            int reservationID=sc.nextInt();
            if(!reservationExists(conn,reservationID)){
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            String sql="UPDATE reservations SET guest_name=? , room_number=?, contact_number=? WHERE reservation_id=?";
            PreparedStatement pstmt=conn.prepareStatement(sql);

            System.out.print("Enter new guest name: ");
            String guestName=sc.next();
            System.out.print("Enter new room number: ");
            int roomNumber=sc.nextInt();
            System.out.print("Enter new contact number: ");
            String contactNumber=sc.next();

            pstmt.setString(1,guestName);
            pstmt.setInt(2,roomNumber);
            pstmt.setString(3,contactNumber);
            pstmt.setInt(4,reservationID);

            int rowsAffected=pstmt.executeUpdate();
            if(rowsAffected>0){
                System.out.println("Reservation updated successfully.");
            }
            else{
                System.out.println("Reservation update failed.");
            }

        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    //5. Delete Reservation
    private static void deleteReservation(Connection conn){
        try{
            System.out.print("Enter Reservation ID to delete: ");
            int reservationID=sc.nextInt();
            if(!reservationExists(conn,reservationID)){
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            String sql="DELETE FROM reservations WHERE reservation_id=?";
            PreparedStatement pstmt=conn.prepareStatement(sql);

            pstmt.setInt(1,reservationID);
            int rowsAfftected=pstmt.executeUpdate();
            if(rowsAfftected>0){
                System.out.println("Reservation deleted successfully!");
            }
            else{
                System.out.println("Reservation deletion failed.");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    private static boolean reservationExists(Connection conn,int reservationID){
        try{
            String sql="SELECT reservation_id FROM reservations WHERE reservation_id=?";
            PreparedStatement pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1,reservationID);
            ResultSet rs=pstmt.executeQuery();
            if(rs.next()){
                return true;
            }
            else{
                return false;
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    public static void exit() throws InterruptedException{
        System.out.print("Existing System");
        int i=5;
        while(i!=0){
            System.out.print(".");
            Thread.sleep(1000);
            i--;
        }
        System.out.println();
        System.out.println("!!!THANK YOU FOR USING HOTEL RESERVATION SYSTEM!!!");
    }
}
