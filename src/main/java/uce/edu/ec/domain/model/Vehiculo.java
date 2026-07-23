package uce.edu.ec.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "sec_vehiculo_generador", sequenceName= "sec_ciudadano", allocationSize=1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="sec_ciudadano_generador")
    @Column(name = "ciud_id")
    private Integer id;

    @Column(name = "ciud_placa")
    private String placa;

    @Column(name = "ciud_marca")
    private String marca;

    @Column(name = "ciud_modelo")
    private String modelo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    

}
