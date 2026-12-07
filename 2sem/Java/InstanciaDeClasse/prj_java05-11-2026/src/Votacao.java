import java.io.*;
import javax.swing.*;
public class Votacao {
    Votos[] v = new Votos[10];
    
    void Reset(){
        for (int i=0;i<v.length;i++){
            v[i] = new Votos();
        }
    }
    
    public Votos[] Vota(Eleitor[] e, int[] c, String arq) throws IOException{
        Reset();
        BufferedWriter grava = new BufferedWriter(new FileWriter(arq));
        
        for (int i=0;i<10;i++){
            switch(e[i].secao){
                case 1,3,4:
                    do{
                        v[i].cand = Integer.parseInt(JOptionPane.showInputDialog(
                                                    "Eleitor "+e[i].numero+". Selecione o candidato:\n"
                                                    + "1- José\n"
                                                    + "2- Maria\n"
                                                    + "3- Branco\n"
                                                    + "4- Nulo"));
                    } while (v[i].cand < 1 || v[i].cand > 4);
                    
                    grava.write(Integer.toString(e[i].numero));
                    grava.newLine();
                    grava.write(e[i].nome);
                    grava.newLine();
                    grava.write(Integer.toString(v[i].cand));
                    grava.newLine();
                    grava.write(Integer.toString(e[i].secao));
                    grava.newLine();
                    
                    c[v[i].cand-1]++;
                break;
                
                default:
                break;
            }
        }
        grava.close();
        return v;
    }
}
