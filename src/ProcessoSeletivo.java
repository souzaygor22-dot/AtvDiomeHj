import javax.swing.*;
import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {
    static void main() {
        System.out.println("*****Processo seletivo*****");
        selecaoCanditados();

    }
    static void selecaoCanditados(){
        String nome [] = {"FELIPE","PAULO","AMANDA","BRUNO","HUGO",
                "RENATA","SARAH","REBECA","EMILI", "VITORIA",
                "RICARDO","RODRIGO","MAICON","SANDRO","PIETRO",
                "ENZO","VANESSA","BRUNA","GEONAVE","MATHEUS"};
        int candidatosSelecionados = 0;
        int candidatoAtual = 0;
        double salarioBase = 2000.0;
        while (candidatosSelecionados < 5 && candidatoAtual < nome.length) {
            String candidato = nome[candidatoAtual];
            double salarioPretendido = valorPretendido();
            System.out.println("o candidato " + candidato + ", solicitou esse salario: " + valorPretendido());
            if (salarioBase >=  salarioPretendido) {
                System.out.println("candidato selecionado: " + candidato + " "+ valorPretendido());
                candidatosSelecionados++;
            }
            candidatoAtual++;
        }
    }
    static double valorPretendido(){
        return ThreadLocalRandom.current().nextDouble(1900.0 , 2500.0);
    }

    }

