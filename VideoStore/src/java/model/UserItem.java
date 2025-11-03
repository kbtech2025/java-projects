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
public class UserItem implements Serializable
{
    private int rating;
    private boolean madeIt;
    private Item item;

    public UserItem() 
    {
      rating= 0;
      madeIt=false;
      item = new Item();
    }

    public UserItem(Item item, int rating, boolean madeIt) {
        this.rating = rating;
        this.madeIt = madeIt;
        this.item = item;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public boolean isMadeIt() {
        return madeIt;
    }

    public void setMadeIt(boolean madeIt) {
        this.madeIt = madeIt;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
    
    public String getItemCodeOfItem() {
        return this.item.getItemCode();
    }
    
}
