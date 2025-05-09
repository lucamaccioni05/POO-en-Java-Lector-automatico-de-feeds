import parser.*; 
import feed.*;
import subscription.*;
import httpRequest.*;


public class FeedReaderMain {

	private static void printHelp(){
		System.out.println("Please, call this program in correct way: FeedReader [-ne]");
	}
	
	public static void main(String[] args) {
		System.out.println("************* FeedReader version 1.0 *************");
		if (args.length == 0) {

			/*
			Leer el archivo de suscription por defecto;
			Llamar al httpRequester para obtenr el feed del servidor
			Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
			Llamar al constructor de Feed
			LLamar al prettyPrint del Feed para ver los articulos del feed en forma legible y amigable para el usuario
			*/
			String filepath = "config/subscriptions.json";
			SubscriptionParser parserSub;
			Subscription subscription = parserSub.parser(filePath);
			for(int i = 0; i < subscription.length(); i++){
				SingleSubscription singlesub = subscription.getSingleSubscription(i);
				String url = singlesub.getUrl();
				if(singlesub.getUrlType() == "rss"){
					HttpRequester httpreq;
					String feedrssxml = httpreq.getFeedRss(url);
					RssParser parserRss;
					Feed feed = parserRss.rssparser(feedrssxml);
					feed.prettyPrint();
				}
				else if (singlesub.getUrlType() == "reddit") {
					System.out.println("Todavia no implementado jejox"); 
				}




			}


			
		} else if (args.length == 1){
			
			/*
			Leer el archivo de suscription por defecto;
			Llamar al httpRequester para obtenr el feed del servidor
			Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
			Llamar al constructor de Feed
			Llamar a la heuristica para que compute las entidades nombradas de cada articulos del feed
			LLamar al prettyPrint de la tabla de entidades nombradas del feed.
			 */
			
		}else {
			printHelp();
		}
	}

}
