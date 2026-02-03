import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class FiltrarDespesas {

    public static void main(String[] args) {

        String pastaExtraido = "dados/ans/extraido";

        try {
            Files.list(Path.of(pastaExtraido))
                    .filter(Files::isRegularFile)
                    .forEach(arquivo -> {

                        System.out.println("==============================================");
                        System.out.println("Arquivo: " + arquivo.getFileName());

                        try {
                            BufferedReader reader =
                                    new BufferedReader(new FileReader(arquivo.toFile()));

                            String linha;
                            boolean primeiraLinha = true;

                            while ((linha = reader.readLine()) != null) {

                                // pula cabeçalho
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

                                // regras simples de filtro
                                if (valor == 0) continue;
                                if (descricao.toUpperCase().contains("RECEITA")) continue;
                                if (descricao.toUpperCase().contains("RECUPERA")) continue;
                                if (descricao.contains("(-)")) continue;

                                System.out.println(
                                        "Data: " + data +
                                                " | ANS: " + regANS +
                                                " | Despesa: " + descricao +
                                                " | Valor: " + valor
                                );
                            }

                            reader.close();

                        } catch (Exception e) {
                            System.out.println("Erro ao processar arquivo: " + arquivo.getFileName());
                        }
                    });

            System.out.println("Filtragem finalizada.");

        } catch (Exception e) {
            System.out.println("Erro geral");
        }
    }
}
