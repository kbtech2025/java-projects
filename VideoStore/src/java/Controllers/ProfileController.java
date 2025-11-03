/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controllers;

import Database.ItemDB;
import Database.UserItemDB;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Item;
import model.UserItem;
import model.UserProfile;

/**
 *
 * @author Kevin
 */
public class ProfileController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        UserProfile profile = (UserProfile) session.getAttribute("profile");
        String action = request.getParameter("action");
        
        //System.out.println("useraction: " + action);
       
        String url = "/myItems.jsp";
        
        if (action != null && profile != null) {
            String itemCode = request.getParameter("itemCode");
            switch(action) {
                case "save":
                    profile.addItem(ItemDB.getItemByCode(itemCode), 0, false);
        
                    UserItem ui = UserItemDB.selectUserItem(itemCode);
                    UserItemDB.addUserItem(ui);
                    
                    
                    
                    
                    session.setAttribute("profile", profile);
                   
                    
             
                    
                getServletContext().getRequestDispatcher("/myItems.jsp").forward(request, response);

                    /*
                    Add
                    */
                    break;
                case "delete":
                    //Profile . remove method
                    UserItem useItem = UserItemDB.selectUserItem(itemCode);
                    UserItemDB.addUserItem(useItem);
                    
                        profile.removeItem(ItemDB.getItemByCode(itemCode));
                        session.setAttribute("profile", profile);
                        
                   
                        

                  getServletContext().getRequestDispatcher("/myItems.jsp").forward(request, response);

                    break;
                case "update":
                    //Call update method based on type of update
                    
                  request.setAttribute("item", ItemDB.getItemByCode(itemCode));
        
                  getServletContext().getRequestDispatcher("/feedback.jsp").forward(request, response);
                    break;
                    
                    
                case "confirm":
                    //System.out.println("Item is null: " + Boolean.toString(profile.getUserItemByItemCode(itemCode)==null));
                    String ratingString = request.getParameter("rating");
                    String viewedString = request.getParameter("viewed");
                    int rating = 0;
                    boolean viewed = false;
                    
                    if (ratingString != null && viewedString != null) {
                        rating = Integer.parseInt(ratingString);
                        viewed = Boolean.parseBoolean(viewedString);
                    }
                    
                    profile.updateItem(new UserItem(ItemDB.getItemByCode(itemCode), rating, viewed));
               
            getServletContext().getRequestDispatcher("/myItems.jsp").forward(request, response);

                        break;
               
                default:
                getServletContext().getRequestDispatcher("/myItems.jsp").forward(request, response);
 
                    break;
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
