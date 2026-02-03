import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ValidarDespesas {

    public static void validar() throws IOException {

        Path entrada = Paths.get("dados/ans/resultado/despesas_consolidadas.csv");
        Path saida = Paths.get("dados/ans/resultado/despesas_validadas.csv");

        List<String> linhas = Files.readAllLines(entrada);
        List<String> resultado = new ArrayList<>();

        // Mantém o cabeçalho
        resultado.add(linhas.get(0));

        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] colunas = linha.split(";");

            if (colunas.length < 3) continue;

            String data = colunas[0];
            String regAns = colunas[1];
            String totalStr = colunas[2];

            if (data.isBlank() || regAns.isBlank()) continue;

            double total;
            try {
                total = Double.parseDouble(totalStr);
            } catch (NumberFormatException e) {
                continue;
            }

            if (total <= 0) continue;

            resultado.add(data + ";" + regAns + ";" + total);
        }

        Files.write(saida, resultado);
        System.out.println("Arquivo despesas_validadas.csv gerado com sucesso!");
    }
}
