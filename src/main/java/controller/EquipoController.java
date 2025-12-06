package controller;

import model.Equipo;
import service.EquipoDAO;

import java.util.List;

public class EquipoController {

    private final EquipoDAO dao = new EquipoDAO();

    public boolean registrar(Equipo e) {
        return dao.insertar(e);
    }

    public List<Equipo> listar() {
        return dao.listar();
    }

    public boolean actualizar(Equipo e) {
        return dao.actualizar(e);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}