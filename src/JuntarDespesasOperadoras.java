import java.io.*;
import java.util.*;

public class JuntarDespesasOperadoras {

    public static void executar() throws Exception {

        // Caminhos dos arquivos
        String caminhoDespesas = "dados/ans/despesas/despesas_validadas.csv";
        String caminhoOperadoras = "dados/ans/operadoras/operadoras.csv";
        String caminhoSaida = "dados/ans/resultado/despesas_com_operadoras.csv";

        // 1. Ler operadoras e guardar em memória
        Map<String, String[]> operadoras = new HashMap<>();

        BufferedReader brOperadoras = new BufferedReader(new FileReader(caminhoOperadoras));
        String linha = brOperadoras.readLine(); // pula o cabeçalho

        while ((linha = brOperadoras.readLine()) != null) {
            String[] colunas = linha.split(";");
            String regAns = colunas[0];
            String razao = colunas[1];
            String uf = colunas[2];

            operadoras.put(regAns, new String[]{razao, uf});
        }

        brOperadoras.close();

        // 2. Ler despesas e juntar com operadoras
        BufferedReader brDespesas = new BufferedReader(new FileReader(caminhoDespesas));
        BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoSaida));

        // escreve cabeçalho do arquivo final
        bw.write("REG_ANS;RAZAO_SOCIAL;UF;DATA;TOTAL_DESPESAS");
        bw.newLine();

        brDespesas.readLine(); // pula cabeçalho

        while ((linha = brDespesas.readLine()) != null) {
            String[] colunas = linha.split(";");
            String data = colunas[0];
            String regAns = colunas[1];
            String total = colunas[2];

            if (operadoras.containsKey(regAns)) {
                String[] dadosOp = operadoras.get(regAns);
                String razao = dadosOp[0];
                String uf = dadosOp[1];

                bw.write(regAns + ";" + razao + ";" + uf + ";" + data + ";" + total);
                bw.newLine();
            }
        }

        brDespesas.close();
        bw.close();

        System.out.println("Arquivo despesas_com_operadoras.csv gerado com sucesso!");
    }
}
