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
import model.Item;

/**
 *
 * @author Kevin
 */
public class ItemDB {
    
     public static int addItem(Item item) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;

        String query
                = "INSERT INTO item (itemCode, itemName, category, description, imageURL, rating) "
                + "VALUES (?, ?, ?, ?, ? ,?)";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, item.getItemCode());
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getDescription());
            ps.setString(5, item.getImageURL());
            ps.setInt(6, item.getRating());
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

   /* public static int update(Item item) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;

        String query = "UPDATE Item SET "
                + "itemCode = ?, "
                + "itemName = ? "
                + "itemName = ? "
                + "itemName = ? "

                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, item.getFirstName());
            ps.setString(2, item.getLastName());
            ps.setString(3, item.getEmail());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }*/

    public static int delete(Item item) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;

        String query = "DELETE FROM item "
                + "WHERE itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, item.getItemCode());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        } finally {
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }

    /*public static boolean emailExists(String email) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT Email FROM Item "
                + "WHERE Email = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, email);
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
    }*/

    /**
     *
     * @param itemCode
     * @return
     */
    public static Item getItemByCode(String itemCode) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Item> items = new ArrayList<>();

        String query = "SELECT * FROM item "
                + "WHERE  itemCode = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, itemCode);
            rs = ps.executeQuery();
            Item item = null;
            if (rs.next()) {
                item = new Item();
                item.setItemCode(rs.getString("itemCode"));
                item.setItemName(rs.getString("itemName"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setImageURL(rs.getString("imageURL"));
                item.setRating(rs.getInt("rating"));
                items.add(item);
            }
            return item;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }
    
    public static ArrayList<Item> getAllItems() {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Item> items = new ArrayList<>();
        String query;
         query = "SELECT * FROM item ";

        try {
            ps = connection.prepareStatement(query);
              
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Item item = new Item();
                item.setItemCode(rs.getString("itemCode"));
                item.setItemName(rs.getString("itemName"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setImageURL(rs.getString("imageURL"));
                //Rating is an Integer
                item.setRating(rs.getInt("rating"));

                items.add(item);
            }
            System.out.println("//=== Items.length: " + items.size());
            return items;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    
   /* public static ArrayList<Item> getAllItems() {
        ArrayList<Item> items = new ArrayList<>();
        
        // TODO: Fill out the rest of the items
        items.add(new Item("movRide2", "Ride Along 2", Item.MOVIE, "Two cops got to Atlanta to catch a drug lord","images/RideAlong2.jpg", 0));
        items.add(new Item("movFF7", "Furious 7",  Item.MOVIE, "Racers go fight high crime in the Middle East","images/Furious7.jpg", 0));
        items.add(new Item("movHangover3", "The Hangover Part 3",  Item.MOVIE, "A person with ADD takes his friends on to Las Vegas one last time","images/The_Hangover_3.JPG", 0));
        items.add(new Item('vgWatchdog2', 'WatchDogs 2',  Item.VIDEO_GAME, 'An supected terrorist goes find suspected killers through hacking', 'images/WatchDogs2.jpg', 0));
        items.add(new Item('vgGTSport', 'Grand Torismo Sport',  Item.VIDEO_GAME, 'This new series simulates professional game racing', 'images/GTSport.jpg', 0));
        items.add(new Item('vgGTA5', 'Gramd Theft Auto 5',  Item.VIDEO_GAME, 'ex criminal is on the move finding the killer of his mother','images/GTA5.png', 0));
        
        return items;
    }*/
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*public static Item getItemByCode(String itemCode) {
        Item item = null;
        
        for (Item i : getAllItems())
            if (i.getItemCode().equals(itemCode))
                item = i;
        
        return item;
    }*/
    
}
