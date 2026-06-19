/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examnpoo.Modelo;

public class Estudiante {
    
    private String cedula;
    private String nombres;
    private String materia;
    private double nota1;
    private double nota2;
    private double promedio;

    // 1. Constructor vacío (siempre es buena práctica tenerlo)
    public Estudiante() {
    }

    // 2. CONSTRUCTOR CON PARÁMETROS (Este es el que te está pidiendo NetBeans y quitará tu error)
    public Estudiante(String cedula, String nombres, String materia, double nota1, double nota2) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.materia = materia;
        this.nota1 = nota1;
        this.nota2 = nota2;
        // El promedio se calcula automáticamente al crear el objeto (Requisito del PDF)
        this.promedio = (nota1 + nota2) / 2.0; 
    }

    // 3. GETTERS Y SETTERS
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
}