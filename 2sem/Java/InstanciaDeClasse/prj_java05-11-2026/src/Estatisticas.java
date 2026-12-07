public class Estatisticas {
    int[] voto = new int[2];
    
    void Vencedor(int[] c) {
        
        voto[0] = c[0];
        voto[1] = c[1];
        
        for (int i=0;i<c.length-2;i++){
            if (voto[0] < c[i]){
                voto[1] = voto[0];
                voto[0] = c[i];
            }
        }
        
        for (int i=0;i<c.length-2;i++){
            if (c[i] == voto[0]){
                System.out.printf("Candidato eleito %d: %d\n",i+1,voto[0]);
                break;
            }
        }
    }

    void Segundo(int[] c) {
        for (int i=0;i<c.length-2;i++){
            if (c[i] == voto[1]){
                System.out.printf("segundo Candidato %d: %d\n",i+1,voto[1]);
                break;
            }
        }
    }

    void Brancos(int[] c) {
        System.out.printf("Votos brancos: %d\n",c[c.length-2]);
    }

    void Nulo(int[] c) {
        System.out.printf("Votos nulos: %d\n",c[c.length-1]);
    }

    void Eleitores(Eleitor[] e) {
        for (int i=0;i<e.length;i++){
            System.out.println(e[i].numero);
            System.out.println(e[i].nome);
            System.out.println(e[i].secao);
            System.out.println();
        }
    }
    
    void Apurados(Votos[] v1, Votos[] v2) {
        
        // Uso de < 3 pensando que, em caso de novo candidato, o nulo e branco ficam "colados"
        for (int i=0;i<v1.length;i++){
            if (v1[i].cand < 3) {
                System.out.printf("Votação 1 [%d]: %d %d %d\n",
                    i+1,v1[i].secao,v1[i].cand,v1[i].numero);
            }
            
            if (v2[i].cand < 3) {
                System.out.printf("Votação 2 [%d]: %d %d %d\n",
                    i+1,v2[i].secao,v2[i].cand,v2[i].numero);
            }
        }
    }
}
