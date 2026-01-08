
/**
 * Stub class for Displaying Search Results
 * 
 *  LoyaltyCard records advertisements that a consumer 
 *  has actually used and coordinates reviewing/rating 
 *  them: it keeps a map of used ads keyed by title, 
 *  supports registerUse(Advertisement) and displayUsed(), 
 *  and when reviewAd(String) or rateAd(String) is invoked 
 *  it collects input via the Advertisement (addReview()/addRating()), 
 *  updates both RRDisplay and RRDatabase directly, and also broadcasts 
 *  the updated Advertisement to any extra listeners through its Subject 
 *  hooks attach(Observer), detach(Observer), and notifyObservers(Advertisement); 
 *  the class prints concise console messages, enforces the rule that only used 
 *  ads can be reviewed or rated, and performs no persistence beyond the current run. 
 * 
 * 
 * @author Aayushma Katuwal, Pushpa Basnet, Dipesh Chaudhary
 * @version 2025/09/17

 */
import java.util.ArrayList;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

public class LoyaltyCard implements Subject
{
    private HashMap<String, Advertisement> usedAds;
    private RRDisplay rrDisplay;
    private RRDatabase  rrDatabase;
    
 // NEW: observer list (adds observer capability without removing original design)
    private ArrayList<Observer> observers = new ArrayList<>();

    public LoyaltyCard (RRDisplay rrDisplay, RRDatabase rrDatabase){
        usedAds = new HashMap<String,Advertisement>();
        this.rrDisplay = rrDisplay;
        this.rrDatabase = rrDatabase;

        // NEW: attach both components as observers via lightweight adapters.
        // (No need to modify RRDisplay/RRDatabase to "implements Observer")
        attach(new Observer(){
            @Override public void update(Advertisement ad){ LoyaltyCard.this.rrDisplay.update(ad); }
        });
        attach(new Observer(){
            @Override public void update(Advertisement ad){ LoyaltyCard.this.rrDatabase.update(ad); }
        });
    }

    
    public LoyaltyCard (){
        usedAds = new HashMap<String,Advertisement>(); 
        this.rrDisplay = rrDisplay;
        this.rrDatabase =rrDatabase;
        
    }
 // NEW: Subject methods (names match your “implementation code” example)
    @Override
    public void attach(Observer o) { if (o != null && !observers.contains(o)) observers.add(o); }

    @Override
    public void detach(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers(Advertisement ad) {
        for (Observer o : observers) { o.update(ad); }
    }
    
    public void registerUse(Advertisement used){
        System.out.println("*******************************************");
        System.out.println("Register a Used Advertisement on the Loyalty Card" );
        System.out.println("*******************************************");
        if (used != null){
            System.out.println("*******************************************");
            System.out.println(used.getTitle() + "  Registered as Used Advertisement");
            System.out.println("*******************************************");
            usedAds.put(used.getTitle(),used);}
        else { System.out.println("Sorry you have not used that Advertisement");
        }
        System.out.println();
    }
    public void displayUsed(){
        System.out.println("*******************************************");
        System.out.println("Results of Search for Used Advertisements");
        System.out.println("*******************************************");
        
        Set set = usedAds.entrySet();
        Iterator i = set.iterator();
        
        while (i.hasNext())
        {
            Map.Entry me = (Map.Entry)i.next();
            usedAds.get(me.getKey()).display();
            
        }
        System.out.println();
        
        }
    public void rateAd(String title){
        
        
        if (usedAds.containsKey(title)){
            Advertisement ratedAd = usedAds.get(title);
            ratedAd.addRating();
            rrDisplay.update(ratedAd);
            rrDatabase.update(ratedAd);
            
         // NEW: also notify any extra observers
            notifyObservers(ratedAd);
        }
        else {
            System.out.println("Sorry you cannot rate this advertisement as not used: " + title);
            
        
        }    
       System.out.println();
    }    
    public void reviewAd(String title){
        
        if (usedAds.containsKey(title)){
            Advertisement reviewedAd = usedAds.get(title);
            reviewedAd.addReview();
            rrDisplay.update(reviewedAd);
            rrDatabase.update(reviewedAd);
         // NEW: also notify any extra observers
            notifyObservers(reviewedAd);
        }
        else {
            System.out.println("Sorry you cannot review this advertisement as not used: " + title);
            
        }
        System.out.println();
    }   

}