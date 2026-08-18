/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author arthu
 */
public class Treino {

    private String nomeTreino;
    private String exercicio1;
    private String exercicio2;
    private String exercicio3;
    private String exercicio4;
    private String exercicio5;
    private String exercicio6;

    public Treino(String nomeTreino,
                  String exercicio1,
                  String exercicio2,
                  String exercicio3,
                  String exercicio4,
                  String exercicio5,
                  String exercicio6) {

        this.nomeTreino = nomeTreino;
        this.exercicio1 = exercicio1;
        this.exercicio2 = exercicio2;
        this.exercicio3 = exercicio3;
        this.exercicio4 = exercicio4;
        this.exercicio5 = exercicio5;
        this.exercicio6 = exercicio6;
    }

    public String getNomeTreino() {
        return nomeTreino;
    }

    public String getExercicio1() {
        return exercicio1;
    }

    public String getExercicio2() {
        return exercicio2;
    }

    public String getExercicio3() {
        return exercicio3;
    }

    public String getExercicio4() {
        return exercicio4;
    }

    public String getExercicio5() {
        return exercicio5;
    }

    public String getExercicio6() {
        return exercicio6;
    }
}