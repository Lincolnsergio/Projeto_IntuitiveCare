import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class LerArquivosDespesas {

    public static void main(String[] args) {

        String pastaExtraido = "dados/ans/extraido";

        try {
            Files.list(Path.of(pastaExtraido))
                    .filter(Files::isRegularFile)
                    .filter(arquivo -> arquivo.toString().endsWith(".csv"))
                    .forEach(arquivo -> {

                        System.out.println("--------------------------------------------------");
                        System.out.println("Lendo arquivo: " + arquivo.getFileName());

                        try {
                            BufferedReader reader =
                                    new BufferedReader(new FileReader(arquivo.toFile()));

                            String linha;
                            int contador = 0;

                            // Lê o cabeçalho + 4 linhas
                            while ((linha = reader.readLine()) != null && contador < 5) {
                                System.out.println(linha);
                                contador++;
                            }

                            reader.close();

                        } catch (Exception e) {
                            System.out.println("Erro ao ler o arquivo: " + arquivo.getFileName());
                            System.out.println(e.getMessage());
                        }
                    });

            System.out.println("Leitura finalizada.");

        } catch (Exception e) {
            System.out.println("Erro geral");
            System.out.println(e.getMessage());
        }
    }
}
