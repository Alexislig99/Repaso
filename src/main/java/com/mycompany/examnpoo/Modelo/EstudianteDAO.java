/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examnpoo.Modelo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

public class EstudianteDAO {
    private MongoCollection<Document> coleccion;

    public EstudianteDAO() {
        MongoDatabase db = ConexionMongo.getDatabase();
        // Colección solicitada en el requerimiento
        coleccion = db.getCollection("Estudiantes"); 
    }

    // Operación: Crear (Insert)
    public void insertar(Estudiante est) {
        Document doc = new Document("cedula", est.getCedula())
                .append("nombres", est.getNombres())
                .append("materia", est.getMateria())
                .append("nota1", est.getNota1())
                .append("nota2", est.getNota2())
                .append("promedio", est.getPromedio());
        coleccion.insertOne(doc);
    }

    // Operación: Leer (Read)
    public Iterable<Document> listar() {
        return coleccion.find();
    }

    // Operación: Actualizar (Update)
    public void actualizar(String id, Estudiante est) {
        coleccion.updateOne(
                new Document("_id", new ObjectId(id)),
                new Document("$set", new Document("cedula", est.getCedula())
                        .append("nombres", est.getNombres())
                        .append("materia", est.getMateria())
                        .append("nota1", est.getNota1())
                        .append("nota2", est.getNota2())
                        .append("promedio", est.getPromedio()))
        );
    }

    // Operación: Eliminar (Delete)
    public void eliminar(String id) {
        coleccion.deleteOne(new Document("_id", new ObjectId(id)));
    }
}