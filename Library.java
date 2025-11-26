import java.io.*;
import java.sql.*;
import java.util.*;

public class Library {
    Scanner sc = new Scanner(System.in);
    String filePath = "books.txt";

    public void addBook() {
        try {
            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            FileWriter fw = new FileWriter(filePath, true);
            fw.write(id + "," + name + "\n");
            fw.close();

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO books VALUES (?,?)");
            ps.setString(1, id);
            ps.setString(2, name);
            ps.executeUpdate();

            System.out.println("Book added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchBook() {
        try {
            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE id=?");
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) System.out.println("Found: " + rs.getString(2));
            else System.out.println("Book not found");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void issueBook() {
        System.out.println("Issuing book feature placeholder.");
    }

    public void returnBook() {
        System.out.println("Returning book feature placeholder.");
    }
}
