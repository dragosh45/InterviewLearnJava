// Basic jdbc database setup, part of team project - first one (cannot find full project path anymore)
//jdbc example: connect to local jdbc database --->   create table / insert values / execute query
//databaseManipulation.DatabaseSetup db = new databaseManipulation.DatabaseSetup();
//db.createTable("table description query");
//db.execQuery("query to execute");

package databaseManipulation;

import java.sql.*;
public class DatabaseSetup {
    private Connection conn = this.makeConnection();
    //private Statement st = conn.createStatement();
    private Connection makeConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "postgres", "postgres"
            );
            System.out.println("Database Connected ..");
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return connection;
    }
    public void createTable(String tableDesc) {
        Statement st = null;
        try {
            st = conn.createStatement();
            st.execute("CREATE TABLE " + tableDesc);
        } catch (SQLException e) {
            System.out.println(e.toString());
            System.out.println(e.getStackTrace());
        } finally {
            try {
                st.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
                System.out.println(e.getStackTrace());
            }
        }
    }
    public void insertIntoTables() {
        Statement st = null;
        try {
            /*String insert = "INSERT INTO cart(cart_id,price,items_number) values('1','35','3')";
            st = conn.createStatement();
            st.executeUpdate(insert);
            insert = "INSERT INTO item(item_id,name,price) values('1','mouse','10'),('2','keyboard','10'),('3','screen','15')";
            st = conn.createStatement();
            st.executeUpdate(insert);*/
            String insert = "INSERT INTO cart_item(item_id,cart_id) values('1','1'),('2','1'),('3','1')";
            st = conn.createStatement();
            st.executeUpdate(insert);
        } catch (SQLException e) {
            System.out.println(e.toString());
            System.out.println(e.getStackTrace());
        }
    }
    public ResultSet execQuery(String query) {
        Statement st = null;
        ResultSet rs = null;
        try {
            st = conn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return rs;
    }
}