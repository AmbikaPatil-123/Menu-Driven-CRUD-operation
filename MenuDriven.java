import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class MenuDriven {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Type 1 to insert into table");
        System.out.println("Type 2 to update into table");
        System.out.println("Type 3 to delete from table");
        System.out.println("Type 4 to view Student table");
        System.out.print("Enter your choice : ");
        int choice = scan.nextInt();
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521","system","ambika123");
            switch(choice){
                case 1:
                    System.out.print("Enter Student id :");
                    int idi = scan.nextInt();
                    System.out.print("Enter Student name :");
                    String namei = scan.next();
                    System.out.print("Enter Student course :");
                    String coursei = scan.next();
                    System.out.print("Enter Student age :");
                    int agei = scan.nextInt();
                    PreparedStatement insert = con.prepareStatement("Insert into Student1 values(?,?,?,?)");
                    insert.setInt(1,idi);
                    insert.setString(2,namei);
                    insert.setString(3,coursei);
                    insert.setInt(4,agei);
                    int I = insert.executeUpdate();
                    System.out.println(I+":Data inserted successfully");
                    break;
                case 2:
                    System.out.println("Enter course:");
                    String courseu = scan.next();
                    System.out.println("Enter id that you want to update :");
                    int idu= scan.nextInt();
                    PreparedStatement update = con.prepareStatement("Update  Student1 set course=? where id=?");
                    update.setString(1,courseu);
                    update.setInt(2,idu);
                    int U = update.executeUpdate();
                    System.out.println(U + ":Data updated successfully");
                    break;
                case 3:
                    System.out.println("Enter id that you want to delete :");
                    int idd= scan.nextInt();
                    PreparedStatement delete = con.prepareStatement("Delete from Student1 where id = ?");
                    delete.setInt(1,idd);
                    int D = delete.executeUpdate();
                    System.out.println(D + ":Data deleted successfully");
                    break;
                case 4:
                    PreparedStatement select = con.prepareStatement("Select * from Student1");
                    ResultSet S = select.executeQuery();
                    while(S.next()) {
                        System.out.print(S.getInt("id")+ "\t");
                        System.out.print(S.getString("name")+ "\t");
                        System.out.print(S.getString("course")+ "\t");
                        System.out.print(S.getInt("age") + "\n");
                    }
                    System.out.println("Table displayed Successfully");
                    break;
            }
            con.close();
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception has occured");
        }


    }
}
