package org.crudsistemaacademico.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.crudsistemaacademico.dao.CursoDAO;
import org.crudsistemaacademico.dao.DisciplinaDAO;
import org.crudsistemaacademico.model.Curso;
import org.crudsistemaacademico.model.Disciplina;

import java.util.List;

public class DisciplinaController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextArea txtDescricao;

    @FXML
    private ComboBox<Curso> comboCurso;

    @FXML
    private TableView<Disciplina> tabelaDisciplinas;

    @FXML
    private TableColumn<Disciplina, Long> colId;

    @FXML
    private TableColumn<Disciplina, String> colNome;

    @FXML
    private TableColumn<Disciplina, String> colCurso;

    private final DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
    private final CursoDAO cursoDAO = new CursoDAO();

    private ObservableList<Disciplina> listaDisciplinas;
    private ObservableList<Curso> listaCursos;

    @FXML
    public void initialize() {
        configurarColunas();
        carregarCursos();
        carregarTabela();
    }

    private void configurarColunas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        colCurso.setCellValueFactory(cellData -> {
            Curso c = cellData.getValue().getCurso();
            String nomeCurso = (c != null) ? c.getNome() : "";
            return new javafx.beans.property.SimpleStringProperty(nomeCurso);
        });
    }

    private void carregarCursos() {
        List<Curso> cursos = cursoDAO.findAll();
        listaCursos = FXCollections.observableArrayList(cursos);
        comboCurso.setItems(listaCursos);
    }

    private void carregarTabela() {
        List<Disciplina> disciplinas = disciplinaDAO.findAll();
        listaDisciplinas = FXCollections.observableArrayList(disciplinas);
        tabelaDisciplinas.setItems(listaDisciplinas);
    }

    @FXML
    private void onNovo() {
        limparCampos();
        tabelaDisciplinas.getSelectionModel().clearSelection();
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText();
        String descricao = txtDescricao.getText();
        Curso cursoSelecionado = comboCurso.getValue();

        if (nome == null || nome.isBlank()
                || descricao == null || descricao.isBlank()
                || cursoSelecionado == null) {

            mostrarAlerta("Validação", "Preencha todos os campos e selecione um curso.");
            return;
        }

        Disciplina selecionada = tabelaDisciplinas.getSelectionModel().getSelectedItem();

        if (selecionada == null) {
            // Nova disciplina
            Disciplina nova = new Disciplina();
            nova.setNome(nome);
            nova.setDescricao(descricao);
            nova.setCurso(cursoSelecionado);
            disciplinaDAO.create(nova);
        } else {
            // Edição
            selecionada.setNome(nome);
            selecionada.setDescricao(descricao);
            selecionada.setCurso(cursoSelecionado);
            disciplinaDAO.update(selecionada);
        }

        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onExcluir() {
        Disciplina selecionada = tabelaDisciplinas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            mostrarAlerta("Aviso", "Selecione uma disciplina para excluir.");
            return;
        }
        disciplinaDAO.delete(selecionada);
        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onAtualizar() {
        carregarCursos();
        carregarTabela();
    }

    @FXML
    private void onTabelaClick() {
        Disciplina selecionada = tabelaDisciplinas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            txtNome.setText(selecionada.getNome());
            txtDescricao.setText(selecionada.getDescricao());
            comboCurso.setValue(selecionada.getCurso());
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtDescricao.clear();
        comboCurso.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
