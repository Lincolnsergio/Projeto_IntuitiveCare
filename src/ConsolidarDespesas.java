import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class ConsolidarDespesas {

    public static void main(String[] args) {

        String pastaExtraido = "dados/ans/extraido";

        // Mapa para guardar a soma das despesas
        // Chave: DATA|ANS
        // Valor: soma das despesas
        Map<String, Double> totais = new HashMap<>();

        try {
            Files.list(Path.of(pastaExtraido))
                    .filter(Files::isRegularFile)
                    .forEach(arquivo -> {

                        try {
                            BufferedReader reader =
                                    new BufferedReader(new FileReader(arquivo.toFile()));

                            String linha;
                            boolean primeiraLinha = true;

                            while ((linha = reader.readLine()) != null) {

                                // Pula o cabeçalho
                                if (primeiraLinha) {
                                    primeiraLinha = false;
                                    continue;
                                }

                                // Remove aspas
                                linha = linha.replace("\"", "");

                                // Separa colunas
                                String[] colunas = linha.split(";");

                                String data = colunas[0];
                                String regANS = colunas[1];
                                String descricao = colunas[3];
                                String valorTexto = colunas[5];

                                // Converte vírgula para ponto
                                valorTexto = valorTexto.replace(",", ".");
                                double valor = Double.parseDouble(valorTexto);

                                // Filtros simples (ETAPA 7)
                                if (valor == 0) continue;
                                if (descricao.toUpperCase().contains("RECEITA")) continue;
                                if (descricao.toUpperCase().contains("RECUPERA")) continue;
                                if (descricao.contains("(-)")) continue;

                                // Monta a chave
                                String chave = data + "|" + regANS;

                                // Soma os valores
                                double totalAtual = totais.getOrDefault(chave, 0.0);
                                totais.put(chave, totalAtual + valor);
                            }

                            reader.close();

                        } catch (Exception e) {
                            System.out.println("Erro ao processar arquivo: " + arquivo.getFileName());
                        }
                    });

            // Formatação para dinheiro
            DecimalFormat formato = new DecimalFormat("#,##0.00");

            System.out.println("==============================================");
            System.out.println("DESPESAS CONSOLIDADAS");
            System.out.println("==============================================");

            for (Map.Entry<String, Double> entry : totais.entrySet()) {

                String[] partes = entry.getKey().split("\\|");
                String data = partes[0];
                String ans = partes[1];
                double total = entry.getValue();

                System.out.println(
                        "Data: " + data +
                                " | ANS: " + ans +
                                " | Total de Despesas: R$ " + formato.format(total)
                );
            }

            System.out.println("Consolidação finalizada.");

        } catch (Exception e) {
            System.out.println("Erro geral");
        }
    }
}
