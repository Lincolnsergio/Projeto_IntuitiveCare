public class Main {
    public static void main(String[] args) throws Exception {

        System.out.println("java esta funcionando!");

        // 1. Valida e gera o arquivo despesas_validadas.csv
        ValidarDespesas.validar();

        // 2. Junta despesas com operadoras (JOIN)
        JuntarDespesasOperadoras.executar();

        // 3. Faz as agregações (total e média por razão social e UF)
        AgregarDespesas.executar();
    }
}

