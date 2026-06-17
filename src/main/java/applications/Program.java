package applications;

import entities.Desenvolvedor;
import entities.Designer;
import entities.Participante;
import entities.enums.SystemOutputs;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ArrayList<Participante> participantes= new ArrayList<>();
        ArrayList<String> erros= new ArrayList<>();

        try (BufferedReader br= new BufferedReader(new FileReader("src\\main\\inscricoes_brutas.txt"))){
            String line;

            while ((line = br.readLine()) != null) {
                String[] vectLine= line.split(";");

                try {
                    Integer idade = Integer.parseInt(vectLine[2]);

                    if (vectLine[0].equalsIgnoreCase("DEV")) {
                        participantes.add(new Desenvolvedor(vectLine[1], idade, vectLine[3], vectLine[4]));
                    }
                    else if (vectLine[0].equalsIgnoreCase("DESIGN")) {
                        participantes.add(new Designer(vectLine[1], idade, vectLine[3], vectLine[4]));
                    }
                    else
                        erros.add(line);
                }
                catch (Exception e) {
                    erros.add(line);
                }
            }
        }
        catch (IOException e) {
            System.out.println(SystemOutputs.ERRO_LEITURA);
        }

        System.out.println("Digite o caminho que deseja criar os 2 arquivos:");
        String path= sc.nextLine();

        String pathAprovados= path+"\\aprovados_hackathon.txt";
        String pathPendencias= path+"\\pendencias_inscricao.txt";

        try (BufferedWriter bw= new BufferedWriter(new FileWriter(pathAprovados))) {
            for (Participante participante : participantes) {
                bw.write(participante.toString());
                bw.newLine();
            }
        }
        catch (IOException e) {
            System.out.println(SystemOutputs.ERRO_APROVADOS);
        }

        try (BufferedWriter bw= new BufferedWriter(new FileWriter(pathPendencias))) {
            for (String erro : erros) {
                bw.write(erro);
                bw.newLine();
            }
        }
        catch (IOException e) {
            System.out.println(SystemOutputs.ERRO_PENDENCIAS);
        }

        sc.close();
    }
}
