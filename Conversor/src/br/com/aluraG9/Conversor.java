package br.com.aluraG9;


import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.NumberFormat;
import java.util.Locale;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;


import io.github.cdimascio.dotenv.Dotenv;

public class Conversor {
    private String moedaOrigem = "";
    private String moedaDestino = "";
    private BigDecimal valor;

    public Conversor(){}

    public Conversor(String moedaOrigem, String moedaDestino, BigDecimal valor){
        this.moedaOrigem = moedaOrigem.trim().toUpperCase();
        this.moedaDestino = moedaDestino.trim().toUpperCase();
        this.valor = valor;
    }
    
    private JsonObject ObterTaxasConversoes(){
        Dotenv leitorEnv = Dotenv.configure().directory("src/br/com/aluraG9").load();
        HttpClient client = HttpClient.newHttpClient();
        JsonObject taxas = new JsonObject();

        String url = leitorEnv.get("URL").toString() + leitorEnv.get("API_KEY").toString() + "/latest/" + moedaOrigem.trim();

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

        try {
            HttpResponse<String> resposta = client.send(request, HttpResponse.BodyHandlers.ofString());
        
            JsonElement elemento = JsonParser.parseString(resposta.body());
            JsonObject objectRoot = elemento.getAsJsonObject();
            taxas = objectRoot.get("conversion_rates").getAsJsonObject();

        } catch (Exception e) {
            System.out.println(e.toString());
        }

        return taxas;
    }

    public String Converter() {
        JsonObject taxasRetornadas = ObterTaxasConversoes();
        BigDecimal taxaCambio = taxasRetornadas.get(moedaDestino).getAsBigDecimal();
        return formatador(valor.multiply(taxaCambio));
    }

    public String formatador(BigDecimal numero){
        String valorFinal = "";
        NumberFormat fmt;

       switch (this.moedaDestino ) {
        case "BRL":
            fmt = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
            fmt.setMinimumFractionDigits(2);
            fmt.setMaximumFractionDigits(2);
            valorFinal = fmt.format(numero);
            break;
       
        case "USD":
            fmt = NumberFormat.getCurrencyInstance(Locale.US);
            fmt.setMinimumFractionDigits(2);
            fmt.setMaximumFractionDigits(2);
            valorFinal = fmt.format(numero);
            break;

        case "ARS":
            fmt = NumberFormat.getNumberInstance(new Locale("es", "AR"));
            fmt.setMinimumFractionDigits(2);
            fmt.setMaximumFractionDigits(2);
            valorFinal = fmt.format(numero);
            break;

        case "BOB":
            fmt = NumberFormat.getNumberInstance(new Locale("es", "BO"));
            fmt.setMinimumFractionDigits(2);
            fmt.setMaximumFractionDigits(2);
            valorFinal = fmt.format(numero);
            break;

        case "CLP":
            fmt = NumberFormat.getNumberInstance(new Locale("es", "CL"));
            fmt.setMinimumFractionDigits(0);   
            fmt.setMaximumFractionDigits(0);
            valorFinal = fmt.format(numero);
            break;

        case "COP":
            fmt = NumberFormat.getNumberInstance(new Locale("es", "CO"));
            fmt.setMinimumFractionDigits(2);
            fmt.setMaximumFractionDigits(2);
            valorFinal = fmt.format(numero);
            break;

        default:
            break;
        }

        return valorFinal;
    }
}
