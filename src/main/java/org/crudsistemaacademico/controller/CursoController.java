package org.crudsistemaacademico.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.crudsistemaacademico.dao.CursoDAO;
import org.crudsistemaacademico.model.Curso;

import java.util.List;

public class CursoController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCargaHoraria;

    @FXML
    private TableView<Curso> tabelaCursos;

    @FXML
    private TableColumn<Curso, Long> colId;

    @FXML
    private TableColumn<Curso, String> colNome;

    @FXML
    private TableColumn<Curso, Integer> colCargaHoraria;

    private final CursoDAO cursoDAO = new CursoDAO();
    private ObservableList<Curso> listaCursos;

    // Chamado automaticamente quando o FXML é carregado
    @FXML
    public void initialize() {
        configurarColunas();
        carregarTabela();
    }

    private void configurarColunas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCargaHoraria.setCellValueFactory(new PropertyValueFactory<>("cargaHoraria"));
    }

    private void carregarTabela() {
        List<Curso> cursos = cursoDAO.findAll();
        listaCursos = FXCollections.observableArrayList(cursos);
        tabelaCursos.setItems(listaCursos);
    }

    @FXML
    private void onNovo() {
        limparCampos();
        tabelaCursos.getSelectionModel().clearSelection();
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText();
        String cargaStr = txtCargaHoraria.getText();

        if (nome == null || nome.isBlank() || cargaStr == null || cargaStr.isBlank()) {
            mostrarAlerta("Validação", "Preencha todos os campos.");
            return;
        }

        Integer carga;
        try {
            carga = Integer.parseInt(cargaStr);
        } catch (NumberFormatException e) {
            mostrarAlerta("Validação", "Carga horária deve ser um número inteiro.");
            return;
        }

        Curso selecionado = tabelaCursos.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            // Cadastro novo
            Curso novo = new Curso();
            novo.setNome(nome);
            novo.setCargaHoraria(carga);
            cursoDAO.create(novo);
        } else {
            // Edição
            selecionado.setNome(nome);
            selecionado.setCargaHoraria(carga);
            cursoDAO.update(selecionado);
        }

        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onExcluir() {
        Curso selecionado = tabelaCursos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            mostrarAlerta("Aviso", "Selecione um curso para excluir.");
            return;
        }
        cursoDAO.delete(selecionado);
        carregarTabela();
        limparCampos();
    }

    @FXML
    private void onAtualizar() {
        carregarTabela();
    }

    @FXML
    private void onTabelaClick() {
        Curso selecionado = tabelaCursos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            txtNome.setText(selecionado.getNome());
            txtCargaHoraria.setText(
                    selecionado.getCargaHoraria() != null
                            ? selecionado.getCargaHoraria().toString()
                            : ""
            );
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtCargaHoraria.clear();
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
