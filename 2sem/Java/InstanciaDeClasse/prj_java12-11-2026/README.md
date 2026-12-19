Em um Banco haver� arquivos de Contas, Movimento e Atualizado
- Criar um sistema que cadastre contas de 5 clientes;
- Gravar tamb�m o cadastro de movimento com 10 registros com c�digo conta,valor do movimento tipo de movimento e statusM;
- Ap�s gera��o dos cadastros(contas e movimento), processar e gerar Contas Atualizadas, 
  assim como suas consultas.  

......................................................................................  
ContasCorrentes  
......................................................................................     
codContaC | nomeClientesC | saldoContaC | LimitecontaC |tipoContaC      
int | String | double| double | int
......................................................................................  

tipoContaC  
- 1 ----------- f�sica
- 2 ----------- conjunta
- 3 ----------- jur�dica
- 4 ----------- especial

MovimentoContas......  
codContaM | ValorMovimentoM | TipoMovimentoM |statusM  
int | double | int | int

TipoMovimento
- 1 ----------- cr�dito  
- 2 ----------- d�bito

Classificar ambos os Arquivos em ordem crescente de CodConta
Gerar CadastroAtualizado a partir do Balance-line dos arquivos    ContasCorrentes e MovimentoContas 

......................................................................................  
ContasAtualizados  
......................................................................................  
codContaA | nomeClientesA | saldoContaA | LimitecontaA |tipoContaA  int | String | double | int | int | int  
...................................................................................... 

- 1 Identificar a partir do codConta seu correspondente no codContaM, caso exista:
  - 1.1 se statusM = 1, gravar no ContasAtualizado, conforme lay-out;   
  - 1.2 se statusM = 2, verificar TipoMovimentoM;
       - 1.2.1  caso saldoContaC < ValorMovimentoM:
                <pre>
                tipoContaC    Valor Limite
                1 .............zero
                2 .............LimitecontaC
                3 .............LimitecontaC + 50%  saldoContaC
                4 .............LimitecontaC + 100% saldoContaC
                </pre>
       
       - 1.2.2 caso saldoContaC > ValorMovimentoM:  
             calcular a subtra��o dos valores, se o resultado for negativo utilizar o
             crit�rio do valor Limite 

- 2 codConta < codContaM, gravar dados no  ContasAtualizados sem altera��o;

<pre>   
...........................................
.                MENU PRINCIPAL           .
...........................................
. 1 - Cadastra Contas Correntes           . 
. 2 - Cadastra movimento                  .
. 3 - Gera Contas Atualizadas             .
. 4 - Consulta cadastros                  .
. 9 - FIM                                 .
...........................................
</pre>

<pre>
................................
.    Consulta Cadastros        .
................................
. 1 - Contas Correntes         .
. 2 - Movimento                .
. 3 - Atualizado               .
. 9 - FIM                      .
................................
</pre>