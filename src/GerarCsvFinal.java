import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class GerarCsvFinal {

    public static void main(String[] args) {

        String pastaExtraido = "dados/ans/extraido";
        String pastaResultado = "dados/ans/resultado";
        String arquivoFinal = pastaResultado + "/despesas_consolidadas.csv";

        Map<String, Double> totais = new HashMap<>();

        try {
            // Garante que a pasta de resultado exista
            Files.createDirectories(Path.of(pastaResultado));

            // Lê os arquivos CSV extraídos
            Files.list(Path.of(pastaExtraido))
                    .filter(Files::isRegularFile)
                    .forEach(arquivo -> {

                        try {
                            BufferedReader reader =
                                    new BufferedReader(new FileReader(arquivo.toFile()));

                            String linha;
                            boolean primeiraLinha = true;

                            while ((linha = reader.readLine()) != null) {

                                // Pula cabeçalho
                                if (primeiraLinha) {
                                    primeiraLinha = false;
                                    continue;
                                }

                                linha = linha.replace("\"", "");
                                String[] colunas = linha.split(";");

                                String data = colunas[0];
                                String regANS = colunas[1];
                                String descricao = colunas[3];
                                String valorTexto = colunas[5];

                                valorTexto = valorTexto.replace(",", ".");
                                double valor = Double.parseDouble(valorTexto);

                                // Filtros de despesa (ETAPA 7)
                                if (valor == 0) continue;
                                if (descricao.toUpperCase().contains("RECEITA")) continue;
                                if (descricao.toUpperCase().contains("RECUPERA")) continue;
                                if (descricao.contains("(-)")) continue;

                                String chave = data + ";" + regANS;

                                double totalAtual = totais.getOrDefault(chave, 0.0);
                                totais.put(chave, totalAtual + valor);
                            }

                            reader.close();

                        } catch (Exception e) {
                            System.out.println("Erro ao ler arquivo: " + arquivo.getFileName());
                        }
                    });

            // Cria o CSV final
            FileWriter writer = new FileWriter(arquivoFinal);

            // Cabeçalho
            writer.write("DATA;REG_ANS;TOTAL_DESPESAS\n");

            // Conteúdo
            for (Map.Entry<String, Double> entry : totais.entrySet()) {
                writer.write(entry.getKey() + ";" + entry.getValue() + "\n");
            }

            writer.close();

            System.out.println("Arquivo CSV final gerado com sucesso!");
            System.out.println("Local: " + arquivoFinal);

        } catch (Exception e) {
            System.out.println("Erro geral ao gerar o CSV final");
            System.out.println(e.getMessage());
        }
    }
}
