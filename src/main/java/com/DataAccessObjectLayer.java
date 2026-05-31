package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.servlet.DBConnection;
import com.servlet.constants;

public class DataAccessObjectLayer {

    public DataAccessObjectLayer()
    {

    }

    public void saveUser(User user)
            throws SQLException, ClassNotFoundException
    {
        Connection connection =
                DBConnection.getConnection();

        PreparedStatement statement =
                connection.prepareStatement(constants.InsertUser);

        statement.setString(1,user.getUsername());

        statement.setString(2,user.getPassword());

        statement.executeUpdate();
    }

    public boolean validateUser(User user)
    {
        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(constants.GET_USER);

            statement.setString(1,user.getUsername());

            ResultSet resultset =
                    statement.executeQuery();

            while(resultset.next())
            {
                String username =
                        resultset.getString("username");

                String password =
                        resultset.getString("password");

                if(user.getUsername().equals(username)
                        &&
                   user.getPassword().equals(password))
                {
                    return true;
                }
            }

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
}