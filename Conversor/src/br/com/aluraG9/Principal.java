package br.com.aluraG9;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Principal {

    private static final Map<Integer,String> listaMoedas = new HashMap<Integer,String>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        CriacaoListaMoedas();
        SelecaoMoedaOrigem();
    }

    private static void CriacaoListaMoedas(){
        listaMoedas.put(1, " BRL - Real Brasileiro");
        listaMoedas.put(2, " USD - Dólar Americano");
        listaMoedas.put(3, " ARS - Peso Argentino");
        listaMoedas.put(4, " BOB - Boliviano boliviano");
        listaMoedas.put(5, " CLP - Peso Chileno");
        listaMoedas.put(6, " COP - Peso Colombiano");
    }

    public static void SelecaoMoedaOrigem(){
        System.out.println("=================================================");
        System.out.println("===           CONVERSOR DE MOEDAS             ===");
        System.out.println("=================================================");
        System.out.println("          Bem vindo ao conversor :)              ");
        
        System.out.println("Informe o código da moeda que você tem:");
        for (Map.Entry<Integer, String> moeda: listaMoedas.entrySet()) {
            System.out.println(moeda.getKey().toString() + moeda.getValue());
        }
        
        
        String inputUsuario = sc.next();
        sc.nextLine();

        while(!verificacaoOpcaoSelecionada(inputUsuario)){
            System.out.println(" Opção Inválida !! Digite novamente com base nas opções informadas.");
            System.out.println();
            SelecaoMoedaOrigem();
        };

        int codigoMoedaOrigem = Integer.parseInt(inputUsuario);
        System.out.println();
        SelecaoMoedaDestino(codigoMoedaOrigem);
    }

    public static void SelecaoMoedaDestino(int codigoMoedaOrigem){
        System.out.println("Informe o código da moeda que você quer converter:");
        for (Map.Entry<Integer, String> moeda: listaMoedas.entrySet()) {
            if(moeda.getKey() != codigoMoedaOrigem){
                System.out.println(moeda.getKey().toString() + moeda.getValue());
            }
        }
        
        String inputUsuario = sc.next();
        sc.nextLine();

         while(!verificacaoOpcaoSelecionada(inputUsuario)){
            System.out.println(" Opção Inválida !! Digite novamente com base nas opções informadas.");
            System.out.println();
            SelecaoMoedaDestino(codigoMoedaOrigem);
        };

        int codigoMoedaDestino = Integer.parseInt(inputUsuario);
        InformarValor(codigoMoedaOrigem, codigoMoedaDestino);
    }

    public static void InformarValor(int codigoMoedaOrigem, int codigoMoedaDestino){
        System.out.println();
        System.out.println("Quanto deseja converter ?");
        String inputUsuario = sc.next();
        if(!inputUsuario.matches("^(\\d{1,3}(\\.\\d{3})*|\\d+)(,\\d{2})?$")){
            sc.nextLine();
            System.out.println("Valor inválido, informe novamente.");
            InformarValor(codigoMoedaOrigem, codigoMoedaDestino);
        }
        
        String valorNormalizado = inputUsuario.replace(".", "");
        valorNormalizado = valorNormalizado.replace(",", ".");
        BigDecimal valorFinal = new BigDecimal(valorNormalizado);

        Conversao(codigoMoedaOrigem, codigoMoedaDestino,valorFinal);
    }

    public static boolean verificacaoOpcaoSelecionada(String input){
        if(input.matches("^[1-6]$") && listaMoedas.containsKey(Integer.parseInt(input))){
            return true;
        }else{
            return false;
        }
    }

    public static void Conversao(int moedaOrigem, int moedaDestino, BigDecimal valor){
        String siglaMoedaOrigem = "";
        String siglaMoedaDestino = "";

        for (Map.Entry<Integer,String> elemento : listaMoedas.entrySet()) {
            siglaMoedaOrigem = elemento.getKey() != moedaOrigem ? siglaMoedaOrigem : elemento.getValue();
            siglaMoedaDestino = elemento.getKey() != moedaDestino ? siglaMoedaDestino : elemento.getValue();
        }

        siglaMoedaOrigem = siglaMoedaOrigem.trim().substring(0, 4).trim().toUpperCase();
        siglaMoedaDestino = siglaMoedaDestino.trim().substring(0, 4).trim().toUpperCase();

        sc.close();
        Conversor conversor = new Conversor(siglaMoedaOrigem,siglaMoedaDestino, valor);
        String valorConvertido = conversor.Converter();

        System.out.println("O valor de "+valor+ " em "+siglaMoedaOrigem+" é "+valorConvertido+ " " +siglaMoedaDestino);
    }



}
