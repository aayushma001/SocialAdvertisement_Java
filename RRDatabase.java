import java.util.ArrayList;

class RRDatabase implements Observer
 // Rate and Reviewstub class for Database
{
	private static RRDatabase instance;
    private ArrayList<Advertisement> reviewedAds;
  
    // private constructor restricted to this class itself
    public RRDatabase()
    {
       reviewedAds = new ArrayList<Advertisement>(); 
    }
    // Singleton pattern: provide the instance
    public static RRDatabase getInstance() {
        if (instance == null) {
            instance = new RRDatabase();
        }
        return instance;
    }
  
 // Observer: receive updates from LoyaltyCard when an ad is reviewed/rated
    @Override
    public void update(Advertisement reviewedAd) {
        if (reviewedAd == null) return;
        if (!reviewedAds.contains(reviewedAd)) {
            reviewedAds.add(reviewedAd);
        }
    }
    
    public void displayAdverts(){
        //stub for database activites
        System.out.println("*******************************************");
        System.out.println("Display Reviewed and Rated Advertisements");
        System.out.println("*******************************************");
        
        for (Advertisement a:reviewedAds){
            System.out.println("Information  for " + a.getTitle());
            a.display();
            for (String r:a.getReviews()){
                System.out.println("Review: " + r + "\n*******************************************");
                
            }
            
            System.out.println("Average Rating:  " + a.getAvgRanking());
            System.out.println("*******************************************" +  "\n");
            
           
            
        }
    }
        
        
     
}
  