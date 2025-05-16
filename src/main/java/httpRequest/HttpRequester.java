package httpRequest;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import  java.net.HttpURLConnection;
import java.net.URL;


/* Esta clase se encarga de realizar efectivamente el pedido de feed al servidor de noticias
 * Leer sobre como hacer una http request en java
 * https://www.baeldung.com/java-http-request
 * */

public class HttpRequester {
	

	public String getFeedRss(String urlFeed, String parameter){
		StringBuilder content = new StringBuilder();
		String feedRssXml = null;
		try{
			String urlWithParam = String.format(urlFeed, parameter);
			System.out.println("esta bien : ? : " + urlWithParam);
			URL url = new URL(urlWithParam);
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
			StringBuffer content2 = new StringBuffer();
			while ((inputLine = in.readLine()) != null) {
    			content2.append(inputLine);
			}
			in.close();
			con.disconnect();
			feedRssXml = content2.toString(); 
			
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
