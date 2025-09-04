package com.mx.Principal;

import com.mxEntidades.Abogado;
import com.mxEntidades.Medico;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Medico medico = new Medico("mariano","ventura",32,78545,"unam",5, "medico general","faarmacia ahorro",5000);
		System.out.println(medico);
		medico.trabajar();
		medico.cobrar(medico.getEspecialidad(), medico.getConstoConsulta());
		
		System.out.println("------abogado------");
		Abogado abogado = new Abogado("liliana","gutierres",29,2166,"buap",4,"de lo familiar","dif",1900);
		System.out.println(abogado);
		abogado.trabajar();
		abogado.cobrar(abogado.getTipo(), abogado.getHonorarios());
		
		
	}

}
