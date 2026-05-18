/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.frutarivideira.util;

import java.math.BigDecimal;

public class TrocoDinheiro {
	static BigDecimal troco = new BigDecimal("0.00");

	public static BigDecimal Troco(BigDecimal valor_total, BigDecimal valor_passadoF) {
		troco = valor_passadoF.subtract(valor_total);
		return troco;
	}

	public static BigDecimal RetornoTroco() {
		return troco;
	}
}
