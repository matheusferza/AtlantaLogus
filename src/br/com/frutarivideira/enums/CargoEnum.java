package br.com.frutarivideira.enums;

public enum CargoEnum {
	Gerente,
	Caixa,
	Repositor;
	
	private static CargoEnum[] list = CargoEnum.values();
	
	public CargoEnum getSexo(int i) {
		return list[i];
	}
	
	public static int getUltimoIndex() {
		return list.length -1;
	}
	
	public static CargoEnum[] getList() {
		return list;
	}
}
