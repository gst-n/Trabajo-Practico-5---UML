/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad10;

/**
 *
 * @author gast-n
 */
public class CuentaBancaria {
    private int cbu;
    private double saldo;
    
    private ClaveSeguridad claveSegu;
    private TitularCuentaBancaria titular;

    public CuentaBancaria(int cbu, double saldo, int codigo, String ultimaModificacion) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.claveSegu = new ClaveSeguridad(codigo, ultimaModificacion);
    }

    public TitularCuentaBancaria getTitular() {
        return titular;
    }

    public void setTitular(TitularCuentaBancaria titular) {
        this.titular = titular;
        if(titular != null && titular.getCuenta() != this){
            titular.setCuenta(this);
        }
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" + "cbu=" + cbu + ", saldo=" + saldo + ", claveSegu=" + claveSegu + ", titular=" + titular + '}';
    }
    
    
    
    
}
