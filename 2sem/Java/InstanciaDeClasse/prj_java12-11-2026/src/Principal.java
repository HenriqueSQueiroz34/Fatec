import java.io.*;
import javax.swing.*;
public class Principal {
    public static void main(String[] args) throws IOException{
        Contas[] c = new Contas[5];
        Movimento[] mo = new Movimento[10];
        Contas[] a = new Contas[5];
        Metodos me = new Metodos();
        int opc = 0;
        
        for (int i=0;i<c.length;i++){
            c[i] = new Contas();
        }
        for (int i=0;i<mo.length;i++){
            mo[i] = new Movimento();
        }
        for (int i=0;i<a.length;i++){
            a[i] = new Contas();
        }

        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog("Menu Principal\n"
                                                    + "1- Cadastrar Contas Correntes\n"
                                                    + "2- Cadastra Movimento\n"
                                                    + "3- Gera Contas Atualizadas\n"
                                                    + "4- Consultar Cadastros\n"
                                                    + "9- FIM"));
            switch(opc){
                case 1: me.CadastrarConta(c);
                break;
                
                case 2: me.CadastrarMovimento(c,mo);
                break;
                
                case 3: me.AtualizarContas(c,mo,a);
                break;
                
                case 4: me.Consultar(c,mo,a);
                break;
            }
        } while (opc!=9);
    }
}
