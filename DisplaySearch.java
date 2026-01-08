
/**
 * Stub class for Displaying Search Results
 * DisplaySearch is a simple console-view helper that prints 
 * advertisement search results: showRecentSearch(ArrayList<Advertisement>) 
 * outputs each result by invoking Advertisement.display(), and 
 * displayAllActivity(HashMap<String, Advertisement>) iterates through the 
 * stored activity (typically keyed by title) to print every advertisement; 
 * it performs no sorting, filtering, or persistence and exists purely to 
 * format and present results to standard output, including a friendly 
 * “Sorry No Adverts Found” message when a search returns nothing. 
 * 
 * 
 * 
 * @author Aayushma Katuwal, Pushpa Basnet, Dipesh Chaudhary
 * @version 2025/09/17
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

public class DisplaySearch
{
    public DisplaySearch (){
       
    }
    
    public void showRecentSearch(ArrayList<Advertisement> results){
        
        
        if (!results.isEmpty()){
            for (Advertisement a:results){
                a.display();
           
            }
        }
        else {System.out.println("Sorry No Adverts Found");}
        
        System.out.println();
        
        }
     public void displayAllActivity(HashMap<String, Advertisement> activity){ 
        System.out.println("All Search Results");
        System.out.println("*******************************************" + "\n*******************************************");
        Set set = activity.entrySet();
        Iterator i = set.iterator();
        
        while (i.hasNext())
        {
            Map.Entry me = (Map.Entry)i.next();
            activity.get(me.getKey()).display();
            
    }
        System.out.println();
        
        }   
}
