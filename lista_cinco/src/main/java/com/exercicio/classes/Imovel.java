package com.exercicio.classes;

public class Imovel {

    private String endereco;
    private int area;
    private Bairro bairro;
    private Finalidade finalidade;

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public int getArea() {
        return area;
    }
    public void setArea(int area) {
        if(area <= 0){
            throw new IllegalArgumentException("Não pode cadastrar uma área negativa");
        }
        this.area = area;
    }

    public Bairro getBairro(){
        return this.bairro;
    }
    public void setBairro(Bairro bairro){
        this.bairro = bairro;
    }

    public Finalidade getFinalidade(){
        return this.finalidade;
    }

    public void setFinalidade(Finalidade finalidade){
        this.finalidade = finalidade;
    }

    public Double calcularIPTU(Imovel imovel){
        if(imovel.getArea() == 0){
            throw new IllegalArgumentException("ERRO: Area não cadastrada");
        }
        if(imovel.getBairro() == null){
            throw new IllegalArgumentException("ERRO: Bairro não cadastrado para o ímovel");
        }
        if(imovel.getBairro().getCoeficienteIptu() <= 0){
            throw new IllegalArgumentException("ERRO: coeficiente do IPTU menor ou igual a 0");
        }
        if(imovel.getFinalidade() == null){
            throw new IllegalArgumentException("Finalidade do imovel não cadastrado");
        }
        //Cálculos
        if(imovel.getFinalidade().equals(Finalidade.RESIDENCIAL)){
            return (imovel.getArea() * 1.0) * imovel.getBairro().getCoeficienteIptu();
        }else if(imovel.getFinalidade().equals(Finalidade.COMERCIAL)){

            if(imovel.getArea() <= 100){
                return 500 * imovel.getBairro().getCoeficienteIptu();
            }else if(imovel.getArea() > 100 && imovel.getArea() <= 400){
                return 1000 * imovel.getBairro().getCoeficienteIptu();
            }else{
                return (imovel.getArea() * 2.55) * imovel.getBairro().getCoeficienteIptu();
            }
        }else{

            if(imovel.getArea() <= 2000){
                return 1000 * imovel.getBairro().getCoeficienteIptu();
            }else{
                return (imovel.getArea() * 0.55) * imovel.getBairro().getCoeficienteIptu();
            }
        }
    }
    
}
