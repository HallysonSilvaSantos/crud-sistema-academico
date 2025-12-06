package org.crudsistemaacademico.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuPrincipalController {

    @FXML
    private void abrirTelaCurso() {
        abrirJanela("/view/curso.fxml", "Cadastro de Curso");
    }

    @FXML
    private void abrirTelaDisciplina() {
        abrirJanela("/view/disciplina.fxml", "Cadastro de Disciplinas");
    }

    @FXML
    private void abrirTelaProfessor() {
        abrirJanela("/view/professor.fxml", "Cadastro de Professores");
    }

    @FXML
    private void abrirTelaTurma() {
        abrirJanela("/view/turma.fxml", "Cadastro de Turmas");
    }

    private void abrirJanela(String caminhoFxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFxml));
            Scene scene = new Scene(loader.load(), 900, 600); // mesmo tamanho inicial das outras

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(scene);

            // mesmo padrão em TODAS as janelas
            stage.setMinWidth(900);
            stage.setMinHeight(600);
            stage.setResizable(true); // pode expandir/maximizar

            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
