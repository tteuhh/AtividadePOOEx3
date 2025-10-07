public class App {
    public static void main(String[] args) throws Exception {
        Fornecedor fornecedor1 = new Fornecedor("Matheus Almeida", "Rua Julia, 777", 
                                               "7777-6666", 12000.0, 8000.0);
        
        
        System.out.println("Nome: " + fornecedor1.getNome());
        System.out.println("Endereço: " + fornecedor1.getEndereco());
        System.out.println("Telefone: " + fornecedor1.getTelefone());
        
        
        System.out.println("Crédito: R$ " + fornecedor1.getValorCredito());
        System.out.println("Dívida: R$ " + fornecedor1.getValorDivida());
        System.out.println("Saldo: R$ " + fornecedor1.obterSaldo());
    }
}
