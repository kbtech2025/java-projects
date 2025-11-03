/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author Kevin
 */
public class UserProfile {

    private User user;
   private ArrayList<UserItem> userItems;

    public UserProfile() {
        user = new User();
        userItems = new ArrayList<>();
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ArrayList<UserItem> getUserItems() {
        return userItems;
    }

    public void setUserItems(ArrayList<UserItem> userItems) {
        this.userItems = userItems;
    }
    
    public void addItem(Item item, int rating, boolean madeIt) {
        boolean canAddItem = true;

        // Loop through UserItems in list
        for (UserItem ui : userItems) {
            // Compare UserItem itemCodes to itemCode of item being passed in
            if (ui.getItem().getItemCode().equals(item.getItemCode())) {
                canAddItem = false;
            }
        }

        if (canAddItem == true) {
            userItems.add(new UserItem(item, rating, madeIt));
        }
    }

    /**
     * This method will add a Item the user selects unless they already have
     * that item. If that is the case, the item will not be added
     *
     * @param userItem
     */
    public void addItem(UserItem userItem) {
        boolean canAddItem = true;

        // Loop through UserItems in list
        for (UserItem ui : userItems) {
            // Compare UserItem itemCodes to itemCode of item being passed in
            if (ui.getItem().getItemCode().equals(userItem.getItem().getItemCode())) {
                canAddItem = false;
            }
        }

        if (canAddItem == true) {
            userItems.add(userItem);
        }
    }

    public void removeItem(Item item) {
        UserItem toRemove = null;
        for (UserItem ui : userItems) {
            if (ui.getItem().getItemCode().equals(item.getItemCode())) {
                toRemove = ui;
            }
        }
        if (toRemove != null) {
            userItems.remove(toRemove);
        }
    }

    public void updateItem(UserItem userItem) {

//        boolean canUpdate = true;
        for (UserItem ui : userItems) {
            if (ui.getItem().getItemCode().equals(userItem.getItem().getItemCode())) {
                ui.setMadeIt(userItem.isMadeIt());
                ui.setRating(userItem.getRating());
//                canUpdate = false;
            }
        }
    }

    public ArrayList<UserItem> getItems() {
        return userItems;
    }
    
    public UserItem getUserItemByItemCode(String itemCode) {
        for (UserItem ui : userItems)
            if (ui.getItem().getItemCode().equals(itemCode))
                return ui;
        return null;
    }
    
    public int getRatingByItemCode(String itemCode) {
        for (UserItem ui : userItems)
            if (ui.getItem().getItemCode().equals(itemCode))
                return ui.getRating();
        return 0;
    }
    
    public boolean getViewedByItemCode(String itemCode) {
        for (UserItem ui : userItems)
            if (ui.getItem().getItemCode().equals(itemCode))
                return ui.isMadeIt();
        return false;
    }

    public void emptyProfile() {
        userItems.clear();
    }

}
