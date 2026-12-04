public class Votos {
    int numero;
    int cand;
    int secao;
    
    void Votacao(){
        this.numero = 0;
        this.cand = 0;
        this.secao = 0;
    }
    
    void Votacao(int n, int c, int s){
        this.numero = n;
        this.cand = c;
        this.secao = s;
    }
}
