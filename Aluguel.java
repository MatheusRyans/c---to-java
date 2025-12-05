public class Aluguel {

    private Cliente cliente;
    private Carro carro;
    private String dataInicio;
    private String dataFim;
    private int qtdDias;

    public int getQtdDias() {
        return qtdDias;
    }

    public void setQtdDias(int qtdDias) {
        this.qtdDias = qtdDias;
    }

    private double valor_total;

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public Carro getCarro() {
        return carro;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public double getValor_total() {
        return valor_total;
    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }

    public Aluguel(Cliente cliente, Carro carro, String dataInicio, String dataFim, double valor_total, int qtdDias) {
        this.cliente = cliente;
        this.carro = carro;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valor_total = valor_total;
        this.qtdDias = qtdDias;
    }

    public void menuAluguel() {
        System.out.println("----------- M E N U   A L U G U E L ----------");
        System.out.println("1. Adicionar Aluguel");
        System.out.println("2. Remover aluguel");
        System.out.println("3. Concluir aluguel");
        System.out.println("4. Mostrar alugueis");
        System.out.println("5. Sair");
    }

    

    public double totalALuguel(){
        double diaria = this.carro.getValor();
        int dias = this.getQtdDias();

       return  diaria * dias;
    }
}