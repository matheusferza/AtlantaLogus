package br.com.frutarivideira.enums;

public enum CaixaEnum {
	Caixa_1,
	Caixa_2;
	
	private static CaixaEnum[] list = CaixaEnum.values();
	
	public CaixaEnum getSexo(int i) {
		return list[i];
	}
	
	public static int getUltimoIndex() {
		return list.length -1;
	}
	
	public static CaixaEnum[] getList() {
		return list;
	}
}
