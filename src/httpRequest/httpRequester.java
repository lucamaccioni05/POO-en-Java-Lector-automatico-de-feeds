package httpRequest;
import parser.SubscriptionParser;
import subscription.Subscription;
import  subscription.SingleSubscription;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


/* Esta clase se encarga de realizar efectivamente el pedido de feed al servidor de noticias
 * Leer sobre como hacer una http request en java
 * https://www.baeldung.com/java-http-request
 * */

public class httpRequester {
	

	public String getFeedRss(String urlFeed){
		StringBuilder content = new StringBuilder();
		String feedRssXml = null;
		try{
			URL url = new URL(urlFeed);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.setRequestMethod("GET");
			con.setRequestProperty("Content-Type", "application/rss+xml");
			con.setConnectTimeout(5000);
			con.setReadTimeout(5000);
			int status = con.getResponseCode();
			if (status != 200){
				System.err.println("Error: status code = " + status);
                return null;
			}
			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String inputLine;
			StringBuffer content = new StringBuffer();
			while ((inputLine = in.readLine()) != null) {
    			content.append(inputLine);
			}
			in.close();
			con.disconnect();
			feedRssXml = content.toString(); 
			
		}
		catch (Exception e) {
            System.err.println("Error fetching RSS feed: " + e.getMessage());
            e.printStackTrace();
            return null;
		}
		return feedRssXml; 

	}

	/*public String getFeedReedit(String urlFeed) {
		String feedReeditJson = null;
		return feedReeditJson;
	}*/

}
