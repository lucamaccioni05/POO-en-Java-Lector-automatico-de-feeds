package parser;
import feed.*;
import java.io.File;
import java.io.IOException;
import java.io.StringReader; 
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;


/* Esta clase implementa el parser de feed de tipo rss (xml)
 * https://www.tutorialspoint.com/java_xml/java_dom_parse_document.htm 
 * */

public class RssParser extends GeneralParser {
    public Feed rssparser(String feedRssXml) {
        Feed myfeed = new Feed(null);
        try{

            DocumentBuilderFactory factory =DocumentBuilderFactory.newInstance();
            
            DocumentBuilder docBuilder = factory.newDocumentBuilder();
            Document xmldoc = docBuilder.parse(new InputSource(new StringReader(feedRssXml)));
            xmldoc.getDocumentElement().normalize();

            NodeList items = xmldoc.getElementsByTagName("item");

            for (int i = 0; i < items.getLength() ; i++) {
                Element item = (Element) items.item(i);
                
                

                String title = item.getElementsByTagName("title").item(0).getTextContent();
	            String text = item.getElementsByTagName("description").item(0).getTextContent();
                String link = item.getElementsByTagName("link").item(0).getTextContent();
                String publiDate = item.getElementsByTagName("pubDate").item(0).getTextContent();
                SimpleDateFormat formatter = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", java.util.Locale.ENGLISH);
                Date publicationDate = formatter.parse(publiDate);
                

                //Date publicationDate = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z").parse(publiDate);
                Article article = new Article(title, text, publicationDate, link); 
                myfeed.addArticle(article);
            }
            
        }
        catch (Exception e) {
            System.err.println("Error parsing RSS: " + e.getMessage());
        }

        return myfeed;


    }
    
    public static void main (File filepath) {
        
        try {
            String feedRssXml = Files.readString(filepath.toPath()); 
            Feed rss = new Feed(null);
            RssParser parsero = new RssParser(); 
            rss = parsero.rssparser(feedRssXml);
            rss.prettyPrint();
        
        } catch (IOException e) {
            System.err.println("Error leyendo fileoath" + e.getMessage());

        }


    } 


}
