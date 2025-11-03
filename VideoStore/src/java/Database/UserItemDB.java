/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.User;
import model.UserItem;

/**
 *
 * @author Kevin
 */
public class UserItemDB 
{
    
      public static int addUserItem(UserItem userItem) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
         User user = new User();
        String query
                = "INSERT INTO useritems (rating, made_it, itemCode, userID) "
                + "VALUES (?, ?, ?, ?)";
        try {
            ps = connection.prepareStatement(query);
            ps.setInt(1, userItem.getRating());
            ps.setBoolean(2, userItem.isMadeIt());
            ps.setString(3, userItem.getItemCodeOfItem());
            ps.setString(4,user.getUserID());

            //ps.setString(3, userItem.getLastName());
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

    public static int updateRating(UserItem userItem) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
                 User user = new User();

        
        String query = "UPDATE UserItem SET "
                + "rating = ?, "
                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setInt(1, userItem.getRating());
           ps.setBoolean(2, userItem.isMadeIt());
            ps.setString(3, userItem.getItemCodeOfItem());
            ps.setString(4,user.getUserID());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

    public static int deleteUserItem(UserItem userItem) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;

        String query = "DELETE FROM useritems "
                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, userItem.getItemCodeOfItem());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

    public static boolean hasItem(String itemCode) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT User FROM useritem "
                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, itemCode);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

    public static UserItem selectUserItem(String itemCode) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT * FROM useritems "
                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, itemCode);
            rs = ps.executeQuery();
              UserItem userItem = null;
            if (rs.next()) {
                userItem = new UserItem();
                userItem.setRating(rs.getInt("rating"));
               userItem.setMadeIt(rs.getBoolean("made_it"));
               userItem.setItem(ItemDB.getItemByCode(rs.getString("itemCode")));
                           // ps.setString(4,user.getUserID());

//userItem.setEmail(rs.getString("Email"));
            }
            return userItem;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }
    
    public static ArrayList<UserItem> getUserItems() {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<UserItem> userItems = new ArrayList<>();
        
        String query = "SELECT * FROM useritems";
        try {
            ps = connection.prepareStatement(query);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                UserItem userItem = new UserItem();
                userItem.setRating(rs.getInt("rating"));
                userItem.setMadeIt(rs.getBoolean("made_it"));
                userItem.setItem(ItemDB.getItemByCode(rs.getString("itemCode")));
                userItems.add(userItem);
            }
            return userItems;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    } 
    
    
    
    
    
    
    
}
