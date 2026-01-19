package org.cuatrovientos.ed;

public class ListaCompra {

	private String[] productos;
	private static final int MAX_PRODUCTS=100;
	
	public ListaCompra() {
		this.productos=new String[this.MAX_PRODUCTS];
	}
	
	public boolean addProducto(String elemento) {
		
		if(productos[this.productos.length-1]==null) {
			for(int i =0 ;i<productos.length;i++) {
				if(productos[i]==null) {
					this.productos[i]=elemento;
					return true;
				}
			}
			
		}return false;
	}
		
		
		
		public boolean removeProducto(String elemento) {
			
	if(productos[this.productos.length-1]==null) {
		for(int i =0 ;i<productos.length;i++) {
			if(productos[i]==elemento) {
				this.productos[i]=null;
				return true;
			}
		}
		
	}
	return false;
	}
	
		public String getAll() {
			String resultado="";
			
			for (String temporal:productos) {
				if(temporal!=null) {
				resultado=resultado+temporal+"\n";
			}
			}
			return resultado;
		}
		
		
}
