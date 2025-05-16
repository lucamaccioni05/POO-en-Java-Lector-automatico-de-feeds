package parser;
import org.json.JSONObject;
import org.json.JSONArray;
import org.json.JSONTokener;

import java.io.FileReader;
import java.io.IOException;

import subscription.SingleSubscription;
import subscription.Subscription;


/*
 * Esta clase implementa el parser del  archivo de suscripcion (json)
 * Leer https://www.w3docs.com/snippets/java/how-to-parse-json-in-java.html
 * */

public class SubscriptionParser extends GeneralParser{
    //Paresea y devuelve un objeto Subscription con todas las subscripciones en filepath
    public Subscription parser (String filePath){
        //Creo un objeto de la clase Subscription
        Subscription mySubscription = new Subscription(null);
        
         try (FileReader reader = new FileReader(filePath);){
            //Creo un JSONarray a partir del archivo filepath
            JSONArray array = new JSONArray(new JSONTokener(reader));

            //Itero sobre cada elemento del arreglo creando un obj para cada uno
            for(int i = 0 ; i < array.length() ; i++){
                JSONObject obj = array.getJSONObject(i);

                //Obtengo la info del elemento
                String url = obj.getString("url");
                JSONArray urlParams = obj.getJSONArray("urlParams");
                String urlType = obj.getString("urlType");
                String download = obj.getString("download");

                //Creo una singleSubscription con los parametros
                SingleSubscription single = new SingleSubscription (url , null , urlType);

                //Seteo los URLparams
                for (int j = 0 ; j<urlParams.length() ; j++){
                    single.setUlrParams(urlParams.getString(j));
                }
                //Agreo la subscipcion a la lista
                mySubscription.addSingleSubscription(single);
            }
        
        //Manejo de los posbibles errores
        }
        catch(IOException e){
            System.err.println("Error reading the file: " + e.getMessage());
        }
        catch(Exception e){
            System.err.println("Error parsing the JSON: " + e.getMessage());
        }
        return mySubscription;
    }

}
