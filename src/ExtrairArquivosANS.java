import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ExtrairArquivosANS {

    public static void main(String[] args) {

        // Pasta onde estão os ZIPs
        String pastaZip = "dados/ans/zip/";

        // Pasta onde os arquivos serão extraídos
        String pastaDestino = "dados/ans/extraido/";

        try {
            // Cria a pasta de destino se não existir
            Files.createDirectories(Path.of(pastaDestino));

            // Lista todos os arquivos ZIP da pasta
            Files.list(Path.of(pastaZip)).forEach(caminhoZip -> {

                try {
                    // Abre o ZIP
                    ZipInputStream zipInput =
                            new ZipInputStream(new FileInputStream(caminhoZip.toFile()));

                    ZipEntry entrada;

                    // Percorre os arquivos dentro do ZIP
                    while ((entrada = zipInput.getNextEntry()) != null) {

                        // Caminho do arquivo extraído
                        Path arquivoSaida =
                                Path.of(pastaDestino + entrada.getName());

                        // Se for pasta, cria a pasta
                        if (entrada.isDirectory()) {
                            Files.createDirectories(arquivoSaida);
                        } else {
                            // Cria as pastas pai se necessário
                            Files.createDirectories(arquivoSaida.getParent());

                            // Copia o arquivo
                            FileOutputStream output =
                                    new FileOutputStream(arquivoSaida.toFile());

                            byte[] buffer = new byte[1024];
                            int tamanho;

                            while ((tamanho = zipInput.read(buffer)) > 0) {
                                output.write(buffer, 0, tamanho);
                            }

                            output.close();
                        }

                        zipInput.closeEntry();
                    }

                    zipInput.close();
                    System.out.println("ZIP extraído: " + caminhoZip.getFileName());

                } catch (Exception e) {
                    System.out.println("Erro ao extrair: " + caminhoZip.getFileName());
                    System.out.println(e.getMessage());
                }
            });

            System.out.println("Extração finalizada.");

        } catch (Exception e) {
            System.out.println("Erro geral na extração");
            System.out.println(e.getMessage());
        }
    }
}
