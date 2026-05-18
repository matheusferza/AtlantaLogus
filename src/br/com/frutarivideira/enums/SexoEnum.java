package br.com.frutarivideira.enums;

public enum SexoEnum {
	Masculino,
	Feminino;
	
	private static SexoEnum[] list = SexoEnum.values();
	
	public SexoEnum getSexo(int i) {
		return list[i];
	}
	
	public static int getUltimoIndex() {
		return list.length -1;
	}
	
	public static SexoEnum[] getList() {
		return list;
	}
}
