package org.crudsistemaacademico.dao;

import org.crudsistemaacademico.model.Curso;

// CursoDAO herda tudo de GenericDAO<Curso>
public class CursoDAO extends GenericDAO<Curso> {

    public CursoDAO() {
        super(Curso.class); // fala para o GenericDAO que a entidade é Curso
    }

    // Se quiser consultas específicas, coloca aqui.
    // Ex: buscarCursosPorNome(String nome) { ... }
}
