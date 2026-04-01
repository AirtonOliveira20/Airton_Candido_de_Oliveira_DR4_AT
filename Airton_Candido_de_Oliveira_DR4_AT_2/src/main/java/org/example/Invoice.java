package org.example;

public class Invoice {

    public String clientName;
    public String clientEmail;
    public double amount;
    public int type;

    public Invoice(String clientName, String clientEmail, double amount, int type) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.amount = amount;
        this.type = type;
    }

    public void processarNota() {
        verificarValidadeDoEmail(clientEmail);
        exibirDescricaoDoTipoDeNota();
        imprimirNotaFiscal();

    }

    public void enviarPorEmail(String email, String conteudo) {
        System.out.println("Enviado email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }

    public void imprimirNotaFiscal(){
        System.out.println("--- NOTA FISCAL ---");
        gerarNotaFiscal();

    }

    private void gerarNotaFiscal() {
        System.out.println("Enviando nota fiscal para: " + clientEmail);
        String nota = "--- NOTA FISCAL ---\n" +
                "Cliente: " + clientName + "\n" +
                "Valor: R$ " + amount + "\n" +
                "Tipo: " + classificarTipoDeNota(type) + "\n" +
                "---------------------";
        enviarPorEmail(clientEmail, nota);
    }

    private void exibirDescricaoDoTipoDeNota() {
        if (type == 1) {
            System.out.println("Nota fiscal simples");
        } else if (type == 2) {
            System.out.println("Nota fiscal com imposto");
        } else if (type == -1) {

            System.out.println("Nota fiscal fantasma");
        } else {
            System.out.println("Tipo desconhecido");
        }
    }

    private boolean verificarValidadeDoEmail(String email) {
        if (email == null || !email.contains("@")){
            return false;
        }
        return true;
    }

    private String classificarTipoDeNota(int type) {
        if (type == 1) {
            return "Simples";
        } else if (type == 2) {
            return "Com imposto";
        } else {
            return "Desconhecido";
        }
    }
}

































