package com.mycompany.examnpoo;


import com.mycompany.examnpoo.Controlador.ControlEstudiante;
import com.mycompany.examnpoo.Modelo.EstudianteDAO;
import com.mycompany.examnpoo.Vista.FrmEstudiante;

public class ExamnPoo {

    public static void main(String[] args) {
        EstudianteDAO dao = new EstudianteDAO();
        FrmEstudiante vista = new FrmEstudiante();
        ControlEstudiante controlador = new ControlEstudiante(dao, vista);
        controlador.iniciar();
    }
}