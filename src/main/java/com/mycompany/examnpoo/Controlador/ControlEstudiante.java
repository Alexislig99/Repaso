/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examnpoo.Controlador;
// Rutas completas corregidas
import com.mycompany.examnpoo.Modelo.Estudiante;
import com.mycompany.examnpoo.Modelo.EstudianteDAO;
import com.mycompany.examnpoo.Vista.FrmEstudiante; // Sin la "s" al final

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;

public class ControlEstudiante implements ActionListener {
    
    private EstudianteDAO dao;
    private FrmEstudiante vista; // Sin la "s"
    private DefaultTableModel modeloTabla;

    public ControlEstudiante(EstudianteDAO dao, FrmEstudiante vista) { // Sin la "s"
        this.dao = dao;
        this.vista = vista;
        
        // Evento 1: ActionListeners para los botones
        this.vista.getBtnAgregar().addActionListener(this);
        this.vista.getBtnActualizar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);
        this.vista.getBtnLimpiar().addActionListener(this);
        
        // Evento 2: MouseListener para seleccionar datos de la tabla
        this.vista.getTblEstudiantes().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarFila();
            }
        });
        
        iniciarTabla();
        cargarDatos();
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnAgregar()) {
            agregarEstudiante();
        } else if (e.getSource() == vista.getBtnActualizar()) {
            actualizarEstudiante();
        } else if (e.getSource() == vista.getBtnEliminar()) {
            eliminarEstudiante();
        } else if (e.getSource() == vista.getBtnLimpiar()) {
            limpiarCampos();
        }
    }

    private void agregarEstudiante() {
        try {
            double n1 = Double.parseDouble(vista.getTxtNota1().getText());
            double n2 = Double.parseDouble(vista.getTxtNota2().getText());
            
            // Requisito: Excepción para controlar que las notas no sean negativas
            if (n1 < 0 || n2 < 0) {
                throw new Exception("Las notas ingresadas no pueden ser negativas.");
            }

            Estudiante est = new Estudiante(
                    vista.getTxtCedula().getText(),
                    vista.getTxtNombres().getText(),
                    vista.getTxtMateria().getText(),
                    n1, n2
            );
            
            dao.insertar(est);
            vista.getTxtPromedio().setText(String.valueOf(est.getPromedio()));
            JOptionPane.showMessageDialog(vista, "Estudiante agregado con éxito.");
            cargarDatos();
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Error: Las notas deben ser valores numéricos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarEstudiante() {
        if (vista.getTxtId().getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Seleccione un estudiante de la tabla para actualizar.");
            return;
        }
        try {
            double n1 = Double.parseDouble(vista.getTxtNota1().getText());
            double n2 = Double.parseDouble(vista.getTxtNota2().getText());
            
            if (n1 < 0 || n2 < 0) {
                throw new Exception("Las notas ingresadas no pueden ser negativas.");
            }

            Estudiante est = new Estudiante(
                    vista.getTxtCedula().getText(),
                    vista.getTxtNombres().getText(),
                    vista.getTxtMateria().getText(),
                    n1, n2
            );
            
            dao.actualizar(vista.getTxtId().getText(), est);
            JOptionPane.showMessageDialog(vista, "Registro actualizado correctamente.");
            cargarDatos();
            limpiarCampos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarEstudiante() {
        if (vista.getTxtId().getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Seleccione un estudiante de la tabla para eliminar.");
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(vista, "¿Está seguro de eliminar este registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            dao.eliminar(vista.getTxtId().getText());
            JOptionPane.showMessageDialog(vista, "Registro eliminado.");
            cargarDatos();
            limpiarCampos();
        }
    }

    private void iniciarTabla() {
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Cédula", "Nombres", "Materia", "Nota 1", "Nota 2", "Promedio"}, 0);
        vista.getTblEstudiantes().setModel(modeloTabla);
    }

    private void cargarDatos() {
        modeloTabla.setRowCount(0); // Limpia la tabla
        for (Document d : dao.listar()) {
            modeloTabla.addRow(new Object[]{
                d.getObjectId("_id").toString(),
                d.getString("cedula"),
                d.getString("nombres"),
                d.getString("materia"),
                d.getDouble("nota1"),
                d.getDouble("nota2"),
                d.getDouble("promedio")
            });
        }
    }

    private void seleccionarFila() {
        int fila = vista.getTblEstudiantes().getSelectedRow();
        if (fila >= 0) {
            vista.getTxtId().setText(modeloTabla.getValueAt(fila, 0).toString());
            vista.getTxtCedula().setText(modeloTabla.getValueAt(fila, 1).toString());
            vista.getTxtNombres().setText(modeloTabla.getValueAt(fila, 2).toString());
            vista.getTxtMateria().setText(modeloTabla.getValueAt(fila, 3).toString());
            vista.getTxtNota1().setText(modeloTabla.getValueAt(fila, 4).toString());
            vista.getTxtNota2().setText(modeloTabla.getValueAt(fila, 5).toString());
            vista.getTxtPromedio().setText(modeloTabla.getValueAt(fila, 6).toString());
        }
    }

    private void limpiarCampos() {
        vista.getTxtId().setText("");
        vista.getTxtCedula().setText("");
        vista.getTxtNombres().setText("");
        vista.getTxtMateria().setText("");
        vista.getTxtNota1().setText("");
        vista.getTxtNota2().setText("");
        vista.getTxtPromedio().setText("");
    }
}