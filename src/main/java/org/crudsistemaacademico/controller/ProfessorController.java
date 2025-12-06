package org.crudsistemaacademico.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.crudsistemaacademico.dao.DisciplinaDAO;
import org.crudsistemaacademico.dao.ProfessorDAO;
import org.crudsistemaacademico.model.Disciplina;
import org.crudsistemaacademico.model.Professor;

import java.util.ArrayList;
import java.util.List;

public class ProfessorController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFormacao;

    // AGORA É COMBOBOX, NÃO MAIS LISTVIEW
    @FXML
    private ComboBox<Disciplina> comboDisciplinas;

    @FXML
    private TableView<Professor> tabelaProfessores;

    @FXML
    private TableColumn<Professor, Long> colId;

    @FXML
    private TableColumn<Professor, String> colNome;

    @FXML
    private TableColumn<Professor, String> colEmail;

    @FXML
    private TableColumn<Professor, String> colFormacao;

    private final ProfessorDAO professorDAO = new ProfessorDAO();
    private final DisciplinaDAO disciplinaDAO = new DisciplinaDAO();

    private ObservableList<Professor> listaProfessores;
    private ObservableList<Disciplina> listaDisciplinas;

    @FXML
    public void initialize() {
        configurarColunas();
        carregarDisciplinas();
        carregarTabela();

        comboDisciplinas.setPromptText("Selecione uma disciplina");
    }

    private void configurarColunas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colFormacao.setCellValueFactory(new PropertyValueFactory<>("formacao"));
    }

    private void carregarDisciplinas() {
        List<Disciplina> disciplinas = disciplinaDAO.findAll();
        listaDisciplinas = FXCollections.observableArrayList(disciplinas);
        comboDisciplinas.setItems(listaDisciplinas);
    }

    private void carregarTabela() {
        List<Professor> professores = professorDAO.findAll();
        listaProfessores = FXCollections.observableArrayList(professores);
        tabelaProfessores.setItems(listaProfessores);
    }

    @FXML
    private void onNovo() {
        limparCampos();
        tabelaProfessores.getSelectionModel().clearSelection();
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String formacao = txtFormacao.getText();
        Disciplina disciplinaSelecionada = comboDisciplinas.getValue();

        if (nome == null || nome.isBlank()
                || email == null || email.isBlank()
                || formacao == null || formacao.isBlank()
                || disciplinaSelecionada == null) {

            mostrarAlerta("Validação", "Preencha nome, e-mail, formação e selecione uma disciplina.");
            return;
        }

        // vamos guardar só uma disciplina na lista
        List<Disciplina> disciplinasDoProfessor = new ArrayList<>();
        disciplinasDoProfessor.add(disciplinaSelecionada);

        Professor selecionado = tabelaProfessores.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            // Novo professor
            Professor novo = new Professor();
            novo.setNome(nome);
            novo.setEmail(email);
            novo.setFormacao(formacao);
            novo.setDisciplinas(disciplinasDoProfessor);
            professorDAO.create(novo);
        } else {
            // Edição
            selecionado.setNome(nome);
            selecionado.setEmail(email);
            selecionado.setFormacao(formacao);
            selecionado.setDisciplinas(disciplinasDoProfessor);
            professorDAO.update(selecionado);
        }

        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onExcluir() {
        Professor selecionado = tabelaProfessores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            mostrarAlerta("Aviso", "Selecione um professor para excluir.");
            return;
        }
        professorDAO.delete(selecionado);
        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onAtualizar() {
        carregarDisciplinas();
        carregarTabela();
    }

    @FXML
    private void onTabelaClick() {
        Professor selecionado = tabelaProfessores.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            txtNome.setText(selecionado.getNome());
            txtEmail.setText(selecionado.getEmail());
            txtFormacao.setText(selecionado.getFormacao());

            comboDisciplinas.getSelectionModel().clearSelection();
            if (selecionado.getDisciplinas() != null && !selecionado.getDisciplinas().isEmpty()) {
                comboDisciplinas.setValue(selecionado.getDisciplinas().get(0)); // primeira disciplina
            }
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtEmail.clear();
        txtFormacao.clear();
        comboDisciplinas.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
