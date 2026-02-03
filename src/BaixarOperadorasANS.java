import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BaixarOperadorasANS {

    public static void baixar() throws Exception {

        String urlArquivo = "https://dadosabertos.ans.gov.br/FTP/PDA/operadoras_de_planos_de_saude/Relacao_de_Operadoras_Ativas.csv";


        Path pastaDestino = Path.of("dados/ans/operadoras");
        Files.createDirectories(pastaDestino);

        Path arquivoDestino = pastaDestino.resolve("operadoras.csv");

        try (InputStream in = new URL(urlArquivo).openStream()) {
            Files.copy(in, arquivoDestino, StandardCopyOption.REPLACE_EXISTING);
        }

        System.out.println("Arquivo de operadoras baixado com sucesso!");
    }
}
