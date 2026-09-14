package view;

public enum Tema {
	
	INTERFAZ1,
	INTERFAZ2,
	INTERFAZ3,
	INTERFAZ4;
	
	public Tema cambiarEstadoTema()
	{
	    if(this == INTERFAZ1)
	        return INTERFAZ2;
	    else if(this == INTERFAZ2)
	        return INTERFAZ3;
	    else if(this == INTERFAZ3)
	        return INTERFAZ4;
	    else
	        return INTERFAZ1;
	}

}
