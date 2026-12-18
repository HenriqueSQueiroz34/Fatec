import java.io.*;
import javax.swing.*;
import java.util.*;
public class Votacao {
    int cont;
    
    public Votos[] Vota1(Votos[] v, Eleitor[] e, int[] c, String arq) throws IOException{
        cont=0;
        BufferedWriter grava = new BufferedWriter(new FileWriter(arq));
        Votos aux = new Votos();
        Random r = new Random();
        
        for (int i=0;i<e.length;i++){
            
            switch (e[i].secao){
                case 1,3,4:
                    if (cont < 5){
                        do{
                            v[cont].cand = r.nextInt(1,5);/*Integer.parseInt(JOptionPane.showInputDialog(
                                                        "Eleitor "+e[i].numero+". Selecione o candidato:\n"
                                                        + "1- José\n"
                                                        + "2- Maria\n"
                                                        + "3- Branco\n"
                                                        + "4- Nulo"));
                                                        */
                        } while (v[cont].cand < 1 || v[cont].cand > c.length);

                        v[cont].numero = e[i].numero;
                        v[cont].secao = e[i].secao;
                        c[v[cont].cand-1]++;
                        
                        cont++;
                    } else {break;}
                break;
            }
            
        }
        
        for (int i=0;i<v.length;i++){
            for (int a=0;a<v.length-1;a++){
                if (v[i].cand > v[a].cand){
                    aux = v[i];
                    v[i] = v[a];
                    v[a] = aux;
                }
            }
        }
        
        for (int i=0;i<v.length;i++){
            grava.write(Integer.toString(v[i].numero));
            grava.newLine();
            grava.write(e[i].nome);
            grava.newLine();
            grava.write(Integer.toString(v[i].cand));
            grava.newLine();
            grava.write(Integer.toString(v[i].secao));
            grava.newLine();
        }        
        
        grava.close();
        return v;
    }
    
    public Votos[] Vota2(Votos[] v, Eleitor[] e, int[] c, String arq) throws IOException{
        cont=0;
        BufferedWriter grava = new BufferedWriter(new FileWriter(arq));
        Votos aux = new Votos();
        Random r = new Random();
        
        for (int i=0;i<e.length;i++){
            switch (e[i].secao){
                case 5,9,10:
                    if (cont < 5){
                        do{
                            v[cont].cand = r.nextInt(1,5);/*Integer.parseInt(JOptionPane.showInputDialog(
                                                        "Eleitor "+e[i].numero+". Selecione o candidato:\n"
                                                        + "1- José\n"
                                                        + "2- Maria\n"
                                                        + "3- Branco\n"
                                                        + "4- Nulo"));
                                                        */
                        } while (v[cont].cand < 1 || v[cont].cand > c.length);

                        v[cont].numero = e[i].numero;
                        v[cont].secao = e[i].secao;
                        c[v[cont].cand-1]++;
                        
                        cont++;
                    } else {break;}
                break;
            }
        }
        
        for (int i=0;i<v.length;i++){
            for (int a=0;a<v.length-1;a++){
                if (v[i].cand > v[a].cand){
                    aux = v[i];
                    v[i] = v[a];
                    v[a] = aux;
                }
            }
        }
        
        for (int i=0;i<v.length;i++){
            grava.write(Integer.toString(v[i].numero));
            grava.newLine();
            grava.write(e[i].nome);
            grava.newLine();
            grava.write(Integer.toString(v[i].cand));
            grava.newLine();
            grava.write(Integer.toString(v[i].secao));
            grava.newLine();
        }        
        
        grava.close();
        return v;
    }
}
