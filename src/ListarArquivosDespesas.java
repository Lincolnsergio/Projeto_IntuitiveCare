import java.nio.file.Files;
import java.nio.file.Path;

public class ListarArquivosDespesas {

    public static void main(String[] args) {

        String pastaExtraido = "dados/ans/extraido";

        try {
            Files.list(Path.of(pastaExtraido))
                    .filter(Files::isRegularFile)
                    .forEach(arquivo -> {
                        System.out.println("Arquivo encontrado: " + arquivo);
                    });

            System.out.println("Busca finalizada.");

        } catch (Exception e) {
            System.out.println("Erro ao listar arquivos");
            System.out.println(e.getMessage());
        }
    }
}
