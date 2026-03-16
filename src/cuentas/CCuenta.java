package cuentas;

/**
 * Clase que representa una cuenta bancaria con operaciones básicas,
 * como ingresar dinero y consultar saldo.
 * @author Fernado Archiles.
 * @version 1.0
 */

public class CCuenta {
	
	//Métodos getter y setters
	
	/**
	 * 
	 * @return, El nombre del titular
	 */
	public String getNombre() {
		return nombre;
	}
	
	/**
	 * 
	 * @return, El número de cuenta.
	 */
	
	public String getCuenta() {
		return cuenta;
	}

	/**
	 * 
	 * @return, El saldo actual 
	 */
	public double getSaldo() {
		return saldo;
	}

	/**
	 * 
	 * @return, El tipo de interés. 
	 */
	public double getTipoInteres() {
		return tipoInteres;
	}

	/**
	 * 
	 * @param nombre, El nombre a establecer.
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * 
	 * @param cuenta, El número de cuenta a establecer.
	 */
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public void setTipoInterés(double tipoInterés) {
		this.tipoInteres = tipoInterés;
	}

		/** Nombre del titular de la cuenta*/
	    private String nombre;
	    /** Número de la cuenta bancaria*/
	    private String cuenta;
	    /** Saldo actual disponible*/
	    private double saldo;
	    /**Tipo de interés aplicado a la cuenta*/
	    private double tipoInteres;
	    
	    /**Constructor por defecto sin parámetros*/

	    public CCuenta()
	    {
	    }

	    /**
	     * Constructor con parámetros para inicializar la cuenta.
	     * @param nom, Nombre del titular.
	     * @param cue, Número de cuenta.
	     * @param sal, Saldo inicial.
	     * @param tipo, tipo de interés
	     */
	    public CCuenta(String nom, String cue, double sal, double tipo)
	    {
	        nombre =nom;
	        cuenta=cue;
	        saldo=sal;
	        tipoInteres=tipo;
	    }

	    /** Devuelve el estado actualdel saldo.
	     * @return, El saldo disponible en la cuenta.
	    */
	    
	    public double estado()
	    {
	        return saldo;
	    }

	    /**
	     * Permite ingresar una cantidad de dinero en la cuenta.
	     * @param cantidad, Cantidad a ingresar.
	     * @throws Exception, Si la cantidad en negativa.
	     */
	    public void ingresar(double cantidad) throws Exception
	    {
	        if (cantidad<0)
	            throw new Exception("No se puede ingresar una cantidad negativa");
	        saldo = saldo + cantidad;
	    }

	    /**
	     * Permite retirar  una cantidad de dinero de la cuenta.
	     * @param cantidad, Cantidad a retirar.
	     * @throws Exception, Si la cantidad es cero o negativa o no hay cantidadad suficiente
	     */
	    public void retirar(double cantidad) throws Exception
	    {
	        if (cantidad <= 0)
	            throw new Exception ("No se puede retirar una cantidad negativa");
	        if (estado()< cantidad)
	            throw new Exception ("No se hay suficiente saldo");
	        saldo = saldo - cantidad;
	    }

}
