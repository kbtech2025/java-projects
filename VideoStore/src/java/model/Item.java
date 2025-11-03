/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Kevin
 */
public class Item implements Serializable {
    
    public static final String MOVIE = "Movie";
    public static final String VIDEO_GAME = "Video Game";

    private String itemCode, itemName, category, description, imageURL;
    int rating; //Scalar value on how much user likes product

    public Item() {
        itemCode = "";
        itemName = "";
        category = "";
        description = "";
        imageURL = "";
        rating = 0;
    }

    public Item(String itemCode, String itemName, String category, String description, String imageURL, int rating) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.imageURL = imageURL;
        this.rating = rating;
    }
    
    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    

}
