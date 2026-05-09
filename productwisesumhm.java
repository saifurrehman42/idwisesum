import java.util.Scanner;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
 
class productwisesumhm {
 
    public static void main(String[] args) {
        
        File f1 = new File("c:\\temp\\SalesEVESession.txt");
        Scanner inp;
        
        HashMap<String, Double> hm = new HashMap<String, Double>();
        
        try
        {
            inp = new Scanner(f1);
            
            String dl = inp.nextLine();
            System.out.println(dl);
            
            while (inp.hasNextLine())
            {
                dl = inp.nextLine();
                
                if (dl.trim().isEmpty()) continue;
                
                String[] parts = dl.split("\t");
                
                String prodName = parts[1];
                double uPrice = Double.parseDouble(parts[2]);
                double qty = Double.parseDouble(parts[3]);
                double currentAmt = qty * uPrice;
                
                if (hm.containsKey(prodName))
                {
                    double prevAmt = hm.get(prodName);
                    currentAmt = currentAmt + prevAmt;
                    hm.put(prodName, currentAmt);
                }
                else
                {
                    hm.put(prodName, currentAmt);
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("---------------");
        
        for (Map.Entry<String, Double> me : hm.entrySet())
        {
            System.out.println(me.getKey() + " --- " + me.getValue());
        }
    }
}