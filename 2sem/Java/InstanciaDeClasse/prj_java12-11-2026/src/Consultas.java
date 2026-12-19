public class Consultas {
    public void Conta(Contas[] c){
        System.out.println("\nContas Cadastradas:");
        
        for (int i=0;i<c.length;i++){
            ImprimirConta(c[i],i);
        }
    }
    
    public void Movimento(Movimento[] m){
        for (int i=0;i<m.length;i++){
            System.out.printf("Movimento %d:\n"
                            + "Conta- %d\n"
                            + "Valor- R$ %.2f\n"
                            + "Tipo- %s\n"
                            + "Status- %d\n\n",
                            i+1, m[i].codConta,
                            m[i].valor,
                            TipoMovimento(m[i].tipo),
                            m[i].status);
        }
    }
    
    public void Atualizados(Contas[] a){
        System.out.println("\nContas Atualizadas:");
        
        for (int i=0;i<a.length;i++){
            ImprimirConta(a[i],i);
        }
    }
    
    String TipoConta(int conta){
        switch (conta){
            case 1: return "Física";
            case 2: return "Conjunta";
            case 3: return "Jurídica";
            case 4: return "Especial";
            default: return "Não encontrado";
        }
    }
    
    String TipoMovimento(int movimento){
        switch(movimento){
            case 1: return "Crédito";
            case 2: return "Débito";
            default: return "Não encontrado";
        }
    }
    
    void ImprimirConta(Contas c, int i){
        System.out.printf("Conta %d:\n"
                        + "ID- %d\n"
                        + "Nome- %s\n"
                        + "Saldo- R$ %.2f\n"
                        + "Limite- R$ %.2f\n"
                        + "Tipo- %s\n\n",
                        i+1, c.cod, c.nomeCli,
                        c.saldo, c.limite,
                        TipoConta(c.tipo));
    }
}
