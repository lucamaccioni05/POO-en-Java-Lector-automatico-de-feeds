	package main;
	//import java.util.List;
	import parser.feedFeed
	feed.*;httpRequestHttpRequester
	import subscriparserRssParser
	import httpReqparserSubscriptionParser
import subscription.SingleSubscription;
import subscription.Subscription;


	public class FeedReaderMain {

		private static void printHelp(){
			System.out.println("Please, call this program in correct way: FeedReader [-ne]");
		}
		
		public static void main(String[] args) {
			System.out.println("************* FeedReader version 1.0 ********LA PUTA DE TU VIEJA TROLA *****");
			if (args.length == 0) {

				/*
				Leer el archivo de suscription por defecto;
				Llamar al httpRequester para obtenr el feed del servidor
				Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
				Llamar al constructor de Feed
				LLamar al prettyPrint del Feed para ver los articulos del feed en forma legible y amigable para el usuario
				*/
				System.out.println("ENTRE ACA PUTasoxd");
				
				try{
					
					String filepath = "config/subscriptions.json";
					
					
					SubscriptionParser parserSub = new SubscriptionParser();
					
					
					Subscription subscription = parserSub.parser(filepath);

					

					int size = subscription.getSubscrptionsSize();
					
					for(int i = 0; i < size; i++){
						SingleSubscription singlesub = subscription.getSingleSubscription(i);
						
						String url = singlesub.getUrl();
						//List<String> urlparams = singlesub.getUlrParams();

						
						
						


						String urltype = singlesub.getUrlType();


						
						if("rss".equals(urltype)){
							
							for (int j = 0; j < singlesub.getUlrParamsSize(); j++ ){
								String param = singlesub.getUlrParams(j); 	
								HttpRequester httpreq = new HttpRequester();
								
								String feedrssxml = httpreq.getFeedRss(url, param);
								RssParser parserRss = new RssParser();
								Feed feed = parserRss.rssparser(feedrssxml);
								feed.prettyPrint();
								
							}
						}
						else if ("reddit".equals(urltype)) {
							System.out.println("Todavia no implementado jejox"); 
						}
						else {
							System.out.println("pute");
						}




					}

				}catch(Exception e) {
						System.out.println("Error al parsear la suscripción:");
						e.printStackTrace(); 
						return;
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
				System.out.println("TU VIEJA PUTA HEURISTICA");
				
			}else {
				System.out.println("TU VIEJA PUTASA NO TOMA ARGS");
				printHelp();
			}
		}

	}
