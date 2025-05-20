package main;
//import java.util.List;

import parser.*;
import feed.*;
import subscription.*;
import httpRequest.*;
import namedEntity.*;
import namedEntity.heuristic.*;

public class FeedReaderMain {

    private static void printHelp() {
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
            try {
                String filepath = "config/subscriptions.json";
                SubscriptionParser parserSub = new SubscriptionParser();
                Subscription subscription = parserSub.parser(filepath);
                int size = subscription.getSubscrptionsSize();

                for (int i = 0; i < size; i++) {
                    SingleSubscription singlesub = subscription.getSingleSubscription(i);
                    String url = singlesub.getUrl();
                    String urltype = singlesub.getUrlType();
                    if ("rss".equals(urltype)) {

                        for (int j = 0; j < singlesub.getUlrParamsSize(); j++) {
                            String param = singlesub.getUlrParams(j);
                            HttpRequester httpreq = new HttpRequester();

                            String feedrssxml = httpreq.getFeedRss(url, param);
                            RssParser parserRss = new RssParser();
                            Feed feed = parserRss.parser(feedrssxml);
                            feed.prettyPrint();
                        }
                    } else if ("reddit".equals(urltype)) {
                        System.out.println("Todavia no implementado jejox");
                    } else {
                        System.out.println("eeee");
                    }
                }
            } catch (Exception e) {
                System.out.println("Error al parsear la suscripción:");
                e.printStackTrace();
                return;
            }

        } else if (args.length == 1) {
            /*
				Leer el archivo de suscription por defecto;
				Llamar al httpRequester para obtenr el feed del servidor
				Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
				Llamar al constructor de Feed
				Llamar a la heuristica para que compute las entidades nombradas de cada articulos del feed
				LLamar al prettyPrint de la tabla de entidades nombradas del feed.
             */
            try {
                String filepath = "config/subscriptions.json";
                SubscriptionParser parserSub = new SubscriptionParser();
                Subscription subscription = parserSub.parser(filepath);
                int size = subscription.getSubscrptionsSize();
                NamedEntity ne = null;
                DumbHeuristic qh = new DumbHeuristic();

                for (int i = 0; i < size; i++) {
                    SingleSubscription singlesub = subscription.getSingleSubscription(i);
                    String url = singlesub.getUrl();
                    String urltype = singlesub.getUrlType();
                    if ("rss".equals(urltype)) {

                        for (int j = 0; j < singlesub.getUlrParamsSize(); j++) {
                            String param = singlesub.getUlrParams(j);
                            HttpRequester httpreq = new HttpRequester();

                            String feedrssxml = httpreq.getFeedRss(url, param);
                            RssParser parserRss = new RssParser();
                            Feed feed = parserRss.parser(feedrssxml);
                            int artSize = feed.getNumberOfArticles();
                            for (int h = 0; h < artSize; h++) {
                                Article article = feed.getArticle(h);
                                article.computeNamedEntities(qh);
                                int sizeNeList = article.getSizeNeList();
                                for (int f = 0; f < sizeNeList; f++) {
                                    ne = article.getNeFromList(f);
                                }
                            }
                        }
                        if (ne != null) {

                            for (String h : ne.timesMentioned.keySet()) {
                                if ("Person".equals(qh.getCategory(h))) {
                                    PersonEntity person = new PersonEntity(h, qh.getCategory(h), ne.timesMentioned.get(h), qh.getPersonsFirstName(h), h, qh.getPersonsTitle(h));
                                    person.prettyPrint();
                                } else if ("Company".equals(qh.getCategory(h))) {
                                    CompanyEntity company = new CompanyEntity(h, qh.getCategory(h), ne.timesMentioned.get(h), h, qh.getCompanyMembers(h), qh.getCompanyKind(h));
                                    company.prettyPrint();
                                } else if ("Country".equals(qh.getCategory(h))) {
                                    CountryEntity country = new CountryEntity(h, qh.getCategory(h), ne.timesMentioned.get(h), qh.getCountryPopulation(h), qh.getCountryLanguage(h));
                                    country.prettyPrint();
                                }

                            }
                        }
                    }

                }
            } catch (Exception e) {
                System.out.println("Error al parsear la suscripción:");
                e.printStackTrace();
                return;

            }

        } else {
            printHelp();
        }
    }

}

/*if ("Person".equals(category)){
    person = new PersonEntity(ne.getName(), ne.getCategory(),ne.getFrequency(),qh.getPersonsFirstName(ne.getName()),ne.getName() ,qh.getPersonsTitle(ne.getName()));
    person.prettyPrint();
}
else if ("Company".equals(ne.getCategory())){
    CompanyEntity company = new CompanyEntity(ne.getName(), ne.getCategory(), ne.getFrequency(), ne.getName(), qh.getCompanyMembers(ne.getName()), qh.getCompanyKind(ne.getName()));
    company.prettyPrint();
    }
else if ("Country".equals(ne.getCategory())){
    CountryEntity country = new CountryEntity(ne.getName(), ne.getCategory(), ne.getFrequency(), qh.getCountryPopulation(ne.getName()) , qh.getCountryLanguage(ne.getName()));
    country.prettyPrint();
     								  	 }*/
