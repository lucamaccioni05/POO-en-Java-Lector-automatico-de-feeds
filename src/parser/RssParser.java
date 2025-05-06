package parser;
import java.io.File;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;


/* Esta clase implementa el parser de feed de tipo rss (xml)
 * https://www.tutorialspoint.com/java_xml/java_dom_parse_document.htm 
 * */

public class RssParser extends GeneralParser {
    public Feed rssparser(String feedRssXml) {
        Feed myfeed = new Feed(null);
        try{

            DocumentBuilderFactory factory =DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = factory.newDocumentBuilder();
            Document xmldoc = docBuilder.parse(new InputSource(newStringReader(feedRssXml)));
            xmldoc.getDocumentElement().normalize();

            NodeList items = document.getElementsByTagName("item");

            for (int i = 0; i < items.length() ; i++) {
                Element item = (Element) items.item(i);

                String title = item.getElementsByTagName("title").item(0).getTextContent();
	            String text = item.getElementsByTagName("description").item(0).getTextContent();
                String link = item.getElementsByTagName("link").item(0).getTextContent();
                Date publicationDate = item.getElementsByTagName("pubDate").item(0).getTextContent();
                
                Article article = new Article(title, text, publicationDate, link); 
                myfeed.addArticle(article);
            }
        }
        catch (Exception e) {
            System.err.println("Error parsing RSS: " + e.getMessage());
        }

        return myfeed;


    }

}
