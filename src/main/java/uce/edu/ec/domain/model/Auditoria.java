package uce.edu.ec.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "sec_auditoria_generador", sequenceName= "sec_auditoria", allocationSize=1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="sec_auditoria_generador")
    @Column(name = "audi_id")
    private Integer id;

    @Column(name = "audi_insert")
    private Integer insert;

    @Column(name = "audi_update")
    private Integer update;

    @Column(name = "audi_delete")
    private Integer delete;

    @Column(name = "audi_select")
    private Integer select;

    @Column(name = "audi_placa")
    private Integer placa;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getInsert() {
        return insert;
    }

    public void setInsert(Integer insert) {
        this.insert = insert;
    }

    public Integer getUpdate() {
        return update;
    }

    public void setUpdate(Integer update) {
        this.update = update;
    }

    public Integer getDelete() {
        return delete;
    }

    public void setDelete(Integer delete) {
        this.delete = delete;
    }

    public Integer getSelect() {
        return select;
    }

    public void setSelect(Integer select) {
        this.select = select;
    }

    public Integer getPlaca() {
        return placa;
    }

    public void setPlaca(Integer placa) {
        this.placa = placa;
    }




}
