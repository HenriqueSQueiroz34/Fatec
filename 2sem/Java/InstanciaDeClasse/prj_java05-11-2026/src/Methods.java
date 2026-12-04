import java.util.Random; // temporário
import java.io.*;
import javax.swing.*;
public class Methods {
    int[] candidatos = new int[4];
    
    Votos[] v1 = new Votos[5];
    Votos[] v2 = new Votos[5];
        
    boolean sec=false; // Validador da Seção
    boolean num=false; // Número de Eleitor repetido

    void Candidatos(){
        for (int i=0;i<candidatos.length;i++){
            candidatos[i] = 0;
        }
    }
    
    public Eleitor[] Eleitores(Eleitor[] e){
        Random r = new Random();
        int[] secoes = {1,3,4,5,9,10};
        
        for (int i=0;i<e.length;i++){
            
            e[i].numero = r.nextInt(1,15);
            e[i].nome = JOptionPane.showInputDialog("Informe o nome do Eleitor "+(i+1)+":");
            e[i].numero = r.nextInt(1,5000); // Integer.parseInt(JOptionPane.showInputDialog("Dê o número do Eleitor "+(i+1)+":"));
            e[i].secao = r.nextInt(1,11); // Integer.parseInt(JOptionPane.showInputDialog("Dê a seção do Eleitor "+(i+1)+" entre\n"
                                      //                              + "1,3,4,5,9 ou 10:"));
            
            // Numero Eleitor
            for (int a=0;a<e.length;a++){
                if (e[i].numero == e[a].numero){
                    num=true;
                }
            }
            /*
            if (num){
                do{
                    System.out.print("Número de Eleitor já existe.");
                    e[i].numero = Integer.parseInt(JOptionPane.showInputDialog("Informe um Número de Eleitor válido:"));
                    for (int a=0;a<e.length;a++){
                        if(e[i].numero != e[a].numero && a != 0){
                            num=false;
                        }
                    }
                } while(!num);
            }*/
            
            // Seção
            for (int a=0;a<secoes.length;a++){
                if(e[i].secao == secoes[a]){
                    sec=true;
                }
            }
            
            AreaVotacao(e[i].secao);
            
            if (!sec){
            System.out.println("Informe uma seção válida.");
                do{
                    e[i].secao = Integer.parseInt(JOptionPane.showInputDialog("Dê a seção do Eleitor "+(i+1)+" entre\n"
                                                                        + "1,3,4,5,9 ou 10:"));
                    for (int a=0;a<secoes.length;a++){
                        if(e[i].secao == secoes[a]){
                            sec=true;
                        }
                    }
                    
                    if (sec){
                        AreaVotacao(e[i].secao);
                    }
                    
                } while(!sec);
            }
            
            System.out.printf("Eleitor %d cadastrado.\n",i+1);
        }
        return e;
    }
    
    public void Votacoes(Eleitor[] e) throws IOException{
        Candidatos();
        
        Votacao vota = new Votacao();
        int opc=0;
        
        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog("Cadastro Votação 1 e 2\n"
                                                             + "1- Cadastro Votação 1\n"
                                                             + "2- Cadastro Votação 2\n"
                                                             + "9- Fim"));
            
            switch(opc){
                case 1: vota.V1(e,candidatos);
                break;
                case 2: vota.V2(e,candidatos);
            }
        }while (opc!=9);
        
        System.out.println("Votação 1 e 2 registradas.");
    }
    
    public void Agrupar(Eleitor[] e) throws IOException{
        String agrupado = "Agrupado.txt";
        BufferedWriter grava = new BufferedWriter(new FileWriter(agrupado));
        
        Votos aux = new Votos();
        
        for (int i=0;i<5;i++){
            v1[i] = new Votos();
            v2[i] = new Votos();
            
            // Aplicar lógica para adicionar os valores de cada secão?
        }
        
        // Ordenação
        for (int i=0;i<5;i++){
            for (int a=i+1;a<5;a++){
                if (v1[i].numero > v1[a].numero){

                    aux = v1[i];
                    
                    v1[i] = v1[a];
                    
                    v1[a] = aux;
                }
                
                if (v2[i].numero > v2[a].numero){
                    aux = v2[i];
                    
                    v2[i] = v2[a];
                    
                    v2[a] = aux;
                }
            }
        }
        
        // Inserir no arquivo conjunto com merge sort
        // o vetor ta nulo, corrige
        for (int i=0;i<v1.length-1;i++){
            for (int a=0;a<v1.length-1-i;a++){
                if (v1[i].cand > v2[a].cand){
                    grava.write(Integer.toString(v2[a].numero));
                    grava.newLine();
                    grava.write(Integer.toString(v2[a].cand));
                    grava.newLine();
                    grava.write(Integer.toString(v2[a].secao));
                    grava.newLine();
                }
                else{
                    grava.write(Integer.toString(v1[a].numero));
                    grava.newLine();
                    grava.write(Integer.toString(v1[a].cand));
                    grava.newLine();
                    grava.write(Integer.toString(v1[a].secao));
                    grava.newLine();
                }
            }
        }
        grava.close();
    }
    
    public void Estatistica(Eleitor[] e){
        Estatisticas est = new Estatisticas();
        int opc = 0;
        
        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog("Menu de Estatísticas:"));
            
            switch(opc){
                case 1: est.Vencedor(candidatos);
                    break;
                    
                case 2: est.Segundo(candidatos);
                    break;
                    
                case 3: est.Brancos(candidatos);
                    break;
                    
                case 4: est.Nulo(candidatos);
                    break;
                    
                case 5: est.Eleitores(e);
                    break;
                    
                case 6: est.Apurados(v1,v2);
                    break;
            }
        }while(opc!=9);
    }
    
    public void AreaVotacao(int e,int i){
        switch(e){
            case 1,3,4:
                if(v1 < 5){
                    v1[i]++;
                } else{
                    System.out.println("A Votação 1 não aceita mais Eleitores (1, 3, 4).");
                    sec=false;
                }
            break;

            case 5,9,10: 
                if(v2 < 5){
                    v2++;
                } else{
                    System.out.println("A Votação 2 não aceita mais Eleitores (5, 9, 10).");
                    sec=false;
                }
            break;
            
            default: sec=false;
            break;
        }
    }
}
