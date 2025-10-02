package br.com.fiap.model.dao;

import br.com.fiap.model.Consulta;
import br.com.fiap.model.ConsultaStatus;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public List<Consulta> listarAgendadasPorPaciente(Long pacienteId) throws Exception {
        String sql = "SELECT ID, PACIENTE_ID, DATA_HORA, ESPECIALIDADE, LINK, STATUS " +
                "FROM SD_CONSULTA WHERE PACIENTE_ID=? AND STATUS='AGENDADA' ORDER BY DATA_HORA";
        List<Consulta> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, pacienteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public Consulta buscarProximaAgendada(Long pacienteId) throws Exception {
        String sql = "SELECT ID, PACIENTE_ID, DATA_HORA, ESPECIALIDADE, LINK, STATUS " +
                "FROM SD_CONSULTA WHERE PACIENTE_ID=? AND STATUS='AGENDADA' " +
                "ORDER BY DATA_HORA FETCH FIRST 1 ROWS ONLY";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, pacienteId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    private Consulta map(ResultSet rs) throws SQLException {
        LocalDateTime dt = rs.getTimestamp("DATA_HORA").toLocalDateTime();
        return new Consulta(
                rs.getLong("ID"),
                rs.getLong("PACIENTE_ID"),
                dt,
                rs.getString("ESPECIALIDADE"),
                rs.getString("LINK"),
                ConsultaStatus.valueOf(rs.getString("STATUS"))
        );
    }
}

