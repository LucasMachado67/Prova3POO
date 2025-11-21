package com.example.classes;

import java.time.LocalDate;
import java.time.LocalTime;

import com.example.enums.TipoMovimento;

public class Movimento {

    private double valor;
    private TipoMovimento tipoMovimento;
    private LocalDate data;
    private LocalTime hora;

    public Movimento(double valor, TipoMovimento tipo){
        this.setValor(valor);
        this.setTipoMovimento(tipo);
        this.setData(LocalDate.now());
        this.setHora(LocalTime.now());
    }

    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public TipoMovimento getTipoMovimento() {
        return tipoMovimento;
    }
    public void setTipoMovimento(TipoMovimento tipoMovimento) {
        this.tipoMovimento = tipoMovimento;
    }
    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    public LocalTime getHora() {
        return hora;
    }
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    
    

}
