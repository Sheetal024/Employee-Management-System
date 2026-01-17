package com.mypackage;
public class Query {
   public static final String showTables = "show tables";
   public  static final String insert ="INSERT INTO employee VALUES (?,?,?,?) " ;
   public  static final String update ="UPDATE employee SET name= ?,emailid=?,salary =? WHERE id =?";
   public  static final String delete = "DELETE FROM employee WHERE ID =?";
   public  static final String read ="SELECT * FROM employee";
   public static final String createTable =
"CREATE TABLE IF NOT EXISTS employee (" +
"id INT, " +
"name VARCHAR(50), " +
"emailid VARCHAR(50), " +
"salary DOUBLE)";
}
