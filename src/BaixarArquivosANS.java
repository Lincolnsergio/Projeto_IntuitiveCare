import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BaixarArquivosANS {

    public static void main(String[] args) {

        // URLs dos últimos 3 trimestres de 2025
        String[] urls = {
                "https://dadosabertos.ans.gov.br/FTP/PDA/demonstracoes_contabeis/2025/1T2025.zip",
                "https://dadosabertos.ans.gov.br/FTP/PDA/demonstracoes_contabeis/2025/2T2025.zip",
                "https://dadosabertos.ans.gov.br/FTP/PDA/demonstracoes_contabeis/2025/3T2025.zip"
        };

        // Pasta onde os arquivos serão salvos
        String pastaDestino = "dados/ans/zip/";

        for (String urlTexto : urls) {

            try {
                // Cria a URL
                URL url = new URL(urlTexto);

                // Descobre o nome do arquivo (ex: 1T2025.zip)
                String nomeArquivo = urlTexto.substring(urlTexto.lastIndexOf("/") + 1);

                // Caminho completo do arquivo
                Path destino = Path.of(pastaDestino + nomeArquivo);

                // Abre conexão e baixa o arquivo
                InputStream input = url.openStream();
                Files.copy(input, destino, StandardCopyOption.REPLACE_EXISTING);
                input.close();

                System.out.println("Arquivo baixado com sucesso: " + nomeArquivo);

            } catch (Exception e) {
                System.out.println("Erro ao baixar arquivo: " + urlTexto);
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Download finalizado.");
    }
}
