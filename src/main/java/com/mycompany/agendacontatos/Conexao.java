package com.mycompany.agendacontatos;

import java.sql.Connection;
import java.sql.SQLException;
import loginsystem.database.BancoDados;

/** A Agenda compartilha a base local do HorizonSoftware, sem configurar MySQL. */
public final class Conexao {

    private Conexao() {
    }

    public static Connection conectar() throws SQLException {
        return BancoDados.conectar();
    }
}
