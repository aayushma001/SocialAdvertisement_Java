
/**
 * Write a description of class DisplayRanking here.
DisplayRanking (also used as RRDisplay) is a lightweight console-view 
class that keeps an in-memory, de-duplicated list of Advertisements that 
have been reviewed or rated; it receives items via update(Advertisement) 
calls (typically from LoyaltyCard), and provides simple outputs to show 
all text reviews and each advertisement’s average rating (computed by 
Advertisement#getAvgRanking()), without performing persistence or complex 
logic—serving purely as a presentation component for the prototype. 
 *
 * @author Aayushma Katuwal, Pushpa Basnet, Dipesh Chaudhary
 * @version 2025/09/17
 */

import java.util.ArrayList;

public class RRDisplay implements Observer
{//stub class for Ranking Display
    private ArrayList<Advertisement> reviewedAds;
    
    public RRDisplay (){
        
        reviewedAds = new ArrayList<Advertisement>();
        
      
    }
    
 // Implement the update method from the Observer interface
    @Override
    public void update(Advertisement reviewedAd){
        if (!reviewedAds.contains(reviewedAd)){
          reviewedAds.add(reviewedAd); 
        }
         
    } 
    public void displayReviews(){
        System.out.println("*******************************************");
        System.out.println("Display Reviews");
        System.out.println("*******************************************");
        System.out.println("*******************************************");
        for (Advertisement a:reviewedAds){
            System.out.println("Reviews for " + a.getTitle());
            for (String r:a.getReviews()){
                System.out.println(r + "\n*******************************************");
                
            }
        System.out.println();
        }
    }
    public void displayRatings(){
        System.out.println("*******************************************");
        System.out.println("Display Ratings");
        System.out.println("*******************************************");
        System.out.println("*******************************************");
        for (Advertisement a:reviewedAds){
            System.out.println("Average Rating for " + a.getTitle());
            System.out.println("Average Rating:  " + a.getAvgRanking());
            System.out.println("*******************************************");
            
            
        }
        
        System.out.println();
    } 
}
