import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtrairColunasCSV {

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

                                // pula o cabeçalho
                                if (primeiraLinha) {
                                    primeiraLinha = false;
                                    continue;
                                }

                                // remove aspas
                                linha = linha.replace("\"", "");

                                // separa colunas pelo ;
                                String[] colunas = linha.split(";");

                                String data = colunas[0];
                                String regANS = colunas[1];
                                String descricao = colunas[3];
                                String valorFinalTexto = colunas[5];

                                // troca vírgula por ponto
                                valorFinalTexto = valorFinalTexto.replace(",", ".");

                                double valorFinal = Double.parseDouble(valorFinalTexto);

                                System.out.println(
                                        "Data: " + data +
                                                " | ANS: " + regANS +
                                                " | Descrição: " + descricao +
                                                " | Valor Final: " + valorFinal
                                );
                            }

                            reader.close();

                        } catch (Exception e) {
                            System.out.println("Erro ao ler arquivo: " + arquivo.getFileName());
                        }
                    });

            System.out.println("Extração finalizada.");

        } catch (Exception e) {
            System.out.println("Erro geral");
        }
    }
}
