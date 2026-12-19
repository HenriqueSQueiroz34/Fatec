import java.io.*;
import java.util.Random;
import javax.swing.JOptionPane;
public class Metodos {
    Random r = new Random();
    
    void Atualizados(BufferedWriter g,Contas[] a,int i) throws IOException{
        g.write(Integer.toString(a[i].cod));
        g.newLine();
        g.write(a[i].nomeCli);
        g.newLine();
        g.write(Double.toString(a[i].saldo));
        g.newLine();
        g.write(Double.toString(a[i].limite));
        g.newLine();
        g.write(Integer.toString(a[i].tipo));
        g.newLine();
    }
    
    public Contas[] CadastrarConta(Contas[] c) throws IOException{
        String arq = "Contas.txt";
        BufferedWriter g = new BufferedWriter(new FileWriter(arq));
        Contas aux = new Contas();
        
        for (int i=0;i<c.length;i++){
            c[i].cod = r.nextInt(1,10000);
            c[i].nomeCli = JOptionPane.showInputDialog("Dê o nome do cadastro "+(i+1)+":");
            c[i].saldo = r.nextDouble(1.0,5000);
            c[i].limite = r.nextDouble(5000,10000);
            c[i].tipo = r.nextInt(1,5);
            
            System.out.printf("Cadastrada a conta %d.\n",i+1);
        }
        
        for (int i=0;i<c.length-1;i++){
            for (int a=0;a<c.length-1;a++){
                if (c[i].cod > c[a].cod){
                    aux = c[i];
                    c[i] = c[a];
                    c[a] = aux;
                }
            }
        }
        
        for (int i=0;i<c.length;i++){
            g.write(Integer.toString(c[i].cod));
            g.newLine();
            g.write(c[i].nomeCli);
            g.newLine();
            g.write(Double.toString(c[i].saldo));
            g.newLine();
            g.write(Double.toString(c[i].limite));
            g.newLine();
            g.write(Integer.toString(c[i].tipo));
            g.newLine();
        }
        g.close();
        return c;
    }
    
    public Movimento[] CadastrarMovimento(Contas[] c, Movimento[] m) throws IOException{
        String arq = "Movimentos.txt";
        BufferedWriter g = new BufferedWriter(new FileWriter(arq));
        String contas = "";
        Movimento aux = new Movimento();
        
        for (int i=0;i<c.length;i++){
            contas += "-"+c[i].cod+"\n";
        }
        
        for (int i=0;i<m.length;i++){
            m[i].codConta = c[r.nextInt(0,5)].cod; /*Integer.parseInt(
                    JOptionPane.showInputDialog("Qual conta movimentar?\n"+contas));*/
            
            // Conta existe?
            for (int a=0;a<c.length;a++){
                if (m[i].codConta == c[a].cod) 
                    break;
                else{
                    if (a == c.length-1){
                        System.out.println("Não foi encontrada a conta "+m[i].codConta+".");
                        m[i].codConta = Integer.parseInt(
                            JOptionPane.showInputDialog("Qual conta movimentar?\n"+contas));
                        a=0;
                    }
                }
            }
            
            m[i].valor = r.nextDouble(1.0,3000.0);
            m[i].tipo = r.nextInt(1,3);
            m[i].status = r.nextInt(1,3);
            
            
            
            System.out.println("Movimentação registrada "+(i+1)+".");
        }
        
        for (int i=0;i<m.length-1;i++){
            for (int a=0;a<m.length-1;a++){
                if (m[i].codConta > m[a].codConta){
                    aux = m[i];
                    m[i] = m[a];
                    m[a] = aux;
                }
            }
        }
        
        for (int i=0;i<m.length;i++){
            g.write(Integer.toString(m[i].codConta));
            g.newLine();
            g.write(Double.toString(m[i].valor));
            g.newLine();
            g.write(Integer.toString(m[i].tipo));
            g.newLine();
            g.write(Integer.toString(m[i].status));
            g.newLine();
        }
        g.close();
        return m;
    }
    
    public Contas[] AtualizarContas(Contas[] c, Movimento[] m, Contas[] a) throws IOException{
        String arq = "Atualizadas.txt";
        BufferedWriter g = new BufferedWriter(new FileWriter(arq));
        
        for (int i=0;i<c.length;i++){
            for (int j=i;j<m.length;j++){
                if (c[i].cod == m[j].codConta){
                    // Lógica dos registros de movimentação
                    a[i].cod = c[i].cod;
                    a[i].nomeCli = c[i].nomeCli;
                    a[i].saldo = c[i].saldo;
                    a[i].limite = c[i].limite;
                    a[i].tipo = c[i].tipo;
                    
                    if (m[j].tipo == 1){
                        break;
                    } else{
                        
                        if (m[j].tipo == 2){
                            double lim=0;
                            double sal=0.0;
                            
                            if (c[i].saldo < m[j].valor){
                                switch (c[i].tipo){
                                    // case 1: sem limite
                                    case 2:
                                        lim = c[i].limite;
                                    break;
                                    
                                    case 3:
                                        lim = c[i].limite + (c[i].saldo*0.5);
                                    break;
                                    
                                    case 4:
                                        lim = c[i].limite + c[i].saldo;
                                    break;
                                }
                            }else{
                                switch (m[j].tipo){
                                    case 1:
                                        a[i].saldo += m[j].valor;
                                    break;
                                    
                                    case 2:
                                        sal = a[i].saldo; // recuperação do valor original
                                        a[i].saldo -= m[j].valor;
                                        
                                        if (a[i].saldo < 0.0){
                                            switch (c[i].tipo){
                                                // case 1: sem limite
                                                case 2:
                                                    lim = c[i].limite;
                                                break;

                                                case 3:
                                                    lim = c[i].limite + (c[i].saldo*0.5);
                                                break;

                                                case 4:
                                                    lim = c[i].limite + c[i].saldo;
                                                break;
                                            }
                                        }
                                    break;
                                }
                            }
                            
                            if (lim < m[j].valor && lim != 0){
                                a[i].saldo = sal;
                            }
                        }
                    }
                    Atualizados(g,a,i);
                }
            }
        }
        System.out.println("Contas atualizadas.");
        
        g.close();
        return a;
    }
    
    public void Consultar(Contas[] c, Movimento[] m, Contas[] a){
        Consultas con = new Consultas();
        int opc = 0;
        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog("Consultar Cadastros\n"
                                                    + "1- Contas Correntes\n"
                                                    + "2- Movimentos\n"
                                                    + "3- Contas Atualizadas\n"
                                                    + "9- FIM"));
            switch(opc){
                case 1: con.Conta(c);
                break;
                
                case 2: con.Movimento(m);
                break;
                
                case 3: con.Atualizados(a);
                break;
            }
        } while (opc!=9);
    }
}
