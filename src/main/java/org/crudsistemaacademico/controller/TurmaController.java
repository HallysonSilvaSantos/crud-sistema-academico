package org.crudsistemaacademico.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.crudsistemaacademico.dao.CursoDAO;
import org.crudsistemaacademico.dao.ProfessorDAO;
import org.crudsistemaacademico.dao.TurmaDAO;
import org.crudsistemaacademico.model.Curso;
import org.crudsistemaacademico.model.Professor;
import org.crudsistemaacademico.model.Turma;

import java.util.List;

public class TurmaController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtSemestre;

    @FXML
    private ComboBox<Curso> comboCurso;

    @FXML
    private ComboBox<Professor> comboProfessor;

    @FXML
    private TableView<Turma> tabelaTurmas;

    @FXML
    private TableColumn<Turma, Long> colId;

    @FXML
    private TableColumn<Turma, String> colNome;

    @FXML
    private TableColumn<Turma, String> colSemestre;

    @FXML
    private TableColumn<Turma, String> colCurso;

    @FXML
    private TableColumn<Turma, String> colProfessor;

    private final TurmaDAO turmaDAO = new TurmaDAO();
    private final CursoDAO cursoDAO = new CursoDAO();
    private final ProfessorDAO professorDAO = new ProfessorDAO();

    private ObservableList<Turma> listaTurmas;
    private ObservableList<Curso> listaCursos;
    private ObservableList<Professor> listaProfessores;

    @FXML
    public void initialize() {
        configurarColunas();
        carregarCursos();
        carregarProfessores();
        carregarTabela();

        comboCurso.setPromptText("Selecione um curso");
        comboProfessor.setPromptText("Selecione um professor");
    }

    private void configurarColunas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colSemestre.setCellValueFactory(new PropertyValueFactory<>("semestre"));

        // Curso na coluna
        colCurso.setCellValueFactory(cellData -> {
            Curso c = cellData.getValue().getCurso();
            String nomeCurso = (c != null) ? c.getNome() : "";
            return new javafx.beans.property.SimpleStringProperty(nomeCurso);
        });

        // Professor na coluna
        colProfessor.setCellValueFactory(cellData -> {
            Professor p = cellData.getValue().getProfessor();
            String nomeProf = (p != null) ? p.getNome() : "";
            return new javafx.beans.property.SimpleStringProperty(nomeProf);
        });
    }

    private void carregarCursos() {
        List<Curso> cursos = cursoDAO.findAll();
        listaCursos = FXCollections.observableArrayList(cursos);
        comboCurso.setItems(listaCursos);
    }

    private void carregarProfessores() {
        List<Professor> professores = professorDAO.findAll();
        listaProfessores = FXCollections.observableArrayList(professores);
        comboProfessor.setItems(listaProfessores);
    }

    private void carregarTabela() {
        List<Turma> turmas = turmaDAO.findAll();
        listaTurmas = FXCollections.observableArrayList(turmas);
        tabelaTurmas.setItems(listaTurmas);
    }

    @FXML
    private void onNovo() {
        limparCampos();
        tabelaTurmas.getSelectionModel().clearSelection();
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText();
        String semestre = txtSemestre.getText();
        Curso curso = comboCurso.getValue();
        Professor professor = comboProfessor.getValue();

        if (nome == null || nome.isBlank()
                || semestre == null || semestre.isBlank()
                || curso == null || professor == null) {

            mostrarAlerta("Validação", "Preencha nome, semestre, curso e professor.");
            return;
        }

        Turma selecionada = tabelaTurmas.getSelectionModel().getSelectedItem();

        if (selecionada == null) {
            Turma nova = new Turma();
            nova.setNome(nome);
            nova.setSemestre(semestre);
            nova.setCurso(curso);
            nova.setProfessor(professor);
            turmaDAO.create(nova);
        } else {
            selecionada.setNome(nome);
            selecionada.setSemestre(semestre);
            selecionada.setCurso(curso);
            selecionada.setProfessor(professor);
            turmaDAO.update(selecionada);
        }

        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onExcluir() {
        Turma selecionada = tabelaTurmas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            mostrarAlerta("Aviso", "Selecione uma turma para excluir.");
            return;
        }
        turmaDAO.delete(selecionada);
        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onAtualizar() {
        carregarCursos();
        carregarProfessores();
        carregarTabela();
    }

    @FXML
    private void onTabelaClick() {
        Turma selecionada = tabelaTurmas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            txtNome.setText(selecionada.getNome());
            txtSemestre.setText(selecionada.getSemestre());
            comboCurso.setValue(selecionada.getCurso());
            comboProfessor.setValue(selecionada.getProfessor());
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtSemestre.clear();
        comboCurso.getSelectionModel().clearSelection();
        comboProfessor.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
