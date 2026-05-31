package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.servlet.DBConnection;
import com.servlet.constants;

public class EmployeeDao {

    public void addemployee(employee emp)
    {
        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(
                            constants.SAVE_EMPLOYEE);

            statement.setString(1,
                    emp.getName());

            statement.setInt(2,
                    emp.getAge());

            statement.setString(3,
                    emp.getEmail());

            statement.setDouble(4,
                    emp.getSalary());

            statement.executeUpdate();

        } catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public List<employee> getAllEmployees()
    {
        List<employee> employees = new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(
                            constants.GET_ALL_EMPLOYEES);

            ResultSet rs = statement.executeQuery();

            while(rs.next())
            {
                employee emp = new employee(
                        rs.getInt("empid"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );

                employees.add(emp);
            }

        } catch(Exception e)
        {
            e.printStackTrace();
        }

        return employees;
    }
    public employee getEmployee(int empid)
    {
    	try {
			Connection connection=DBConnection.getConnection();
			 PreparedStatement statement=connection.prepareStatement(constants.GET_EMPLOYEES);
	    	  statement.setInt(1,empid);
	    	  ResultSet rs=statement.executeQuery();
	    	  employee emp=null;
	    	  while(rs.next())
	            {
	                 emp = new employee(
	                        rs.getInt("empid"),
	                        rs.getString("name"),
	                        rs.getInt("age"),
	                        rs.getString("email"),
	                        rs.getDouble("salary")
	                );

	               return emp;
	            }
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
    	  
    	
    }
    public void deleteEmployee(int id)
    {
    	try {
			Connection connection=DBConnection.getConnection();
			PreparedStatement statement=connection.prepareStatement(constants.DELETE_EMPLOYEE);
			statement.setInt(1,id);
			statement.executeUpdate();
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    public void updateEmployee(employee emp)
    {
        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(constants.UPDATE_EMPLOYEES);

            statement.setString(1, emp.getName());
            statement.setInt(2, emp.getAge());
            statement.setString(3, emp.getEmail());
            statement.setDouble(4, emp.getSalary());

            // VERY IMPORTANT
            statement.setInt(5, emp.getEmpid());

            int rows = statement.executeUpdate();

            System.out.println("Rows Updated = " + rows);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
