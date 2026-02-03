import java.io.*;
import java.util.*;

public class AgregarDespesas {

    public static void executar() throws Exception {

        String arquivoEntrada = "dados/ans/resultado/despesas_com_operadoras.csv";
        String arquivoSaida = "dados/ans/resultado/despesas_agregadas.csv";

        BufferedReader reader = new BufferedReader(new FileReader(arquivoEntrada));
        BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoSaida));

        // chave = RAZAO_SOCIAL|UF
        Map<String, List<Double>> mapa = new HashMap<>();

        String linha = reader.readLine(); // pula cabeçalho

        while ((linha = reader.readLine()) != null) {
            String[] partes = linha.split(";");

            String razao = partes[1];
            String uf = partes[2];
            double valor = Double.parseDouble(partes[4]);

            String chave = razao + "|" + uf;

            mapa.putIfAbsent(chave, new ArrayList<>());
            mapa.get(chave).add(valor);
        }

        reader.close();

        writer.write("RAZAO_SOCIAL;UF;TOTAL_DESPESAS;MEDIA_DESPESAS");
        writer.newLine();

        for (String chave : mapa.keySet()) {
            String[] dados = chave.split("\\|");
            String razao = dados[0];
            String uf = dados[1];

            List<Double> valores = mapa.get(chave);

            double total = 0;
            for (double v : valores) {
                total += v;
            }

            double media = total / valores.size();

            writer.write(razao + ";" + uf + ";" + total + ";" + media);
            writer.newLine();
        }

        writer.close();

        System.out.println("Arquivo despesas_agregadas.csv gerado com sucesso!");
    }
}
