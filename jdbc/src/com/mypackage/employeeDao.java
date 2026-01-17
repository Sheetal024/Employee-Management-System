package com.mypackage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class employeeDao {
    public void createTable() {
        try{

            Connection con = db.connect();
            Statement st = con.createStatement();
            st.execute(Query.createTable);
            System.out.println("Table created successfully!!");
        }catch(SQLException e){
            e.printStackTrace();
        }
    } 
    public  void insert(Employee emp) {
        try{
            Connection con = db.connect();
            PreparedStatement ps = con.prepareStatement(Query.insert);
            ps.setInt(1,emp.getId());
            ps.setString(2,emp.getName());
            ps.setString(3,emp.getEmail());
            ps.setDouble(4,emp.getSalary());
            ps.executeUpdate();
            System.out.println("Inserted data in table successfully!!");
        }catch(SQLException sql){
            System.out.println(sql.getMessage());
        }

    }
    public void update(Employee emp){
        try{

            Connection con = db.connect();
            PreparedStatement ps = con.prepareStatement(Query.update); 

            ps.setString(1,emp.getName());
            ps.setString(2,emp.getEmail());
            ps.setDouble(3,emp.getSalary());
            ps.setInt(4,emp.getId());
            ps.executeUpdate();
            System.out.println("Successfully Updated!! ");

        }catch(SQLException sql){
            sql.getStackTrace();
        }
    }
    public void delete(int id){
        try{
            Connection con = db.connect();
            PreparedStatement ps = con.prepareStatement(Query.delete);
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Deleted data from table Successfullly!!");
        }catch(SQLException sql){
            sql.getStackTrace();
        }
    }
    public void readAll(){
        try{
            Connection con = db.connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(Query.read);
            while(rs.next()){
                System.out.println("You can now read whole data present in the table");
                System.out.println("ID =" +rs.getInt(1) +"|"+
                "NAME = " +rs.getString(2)+"|"+
                "EMAIL_ID = "+rs.getString(3)+"|"+
                "SALARY = "+rs.getDouble(4)
            );
        }
        }catch(SQLException sql){
            sql.getStackTrace();
        }
    }

}
