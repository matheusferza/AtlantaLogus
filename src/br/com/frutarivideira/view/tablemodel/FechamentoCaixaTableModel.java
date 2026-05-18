package br.com.frutarivideira.view.tablemodel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import br.com.frutarivideira.model.FechamentoCaixa;

public class FechamentoCaixaTableModel extends AbstractTableModel {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<FechamentoCaixa> fechamentoCaixas;
     private String[] colunas = new String[]{"Descrição","Valor", "Observação"};

    public FechamentoCaixaTableModel(List<FechamentoCaixa> fechamentoCaixas) {
        this.fechamentoCaixas = fechamentoCaixas;
    }

    public FechamentoCaixaTableModel(){
     this.fechamentoCaixas = new ArrayList<FechamentoCaixa>();
    }

    public int getRowCount() {
        return fechamentoCaixas.size();
    }

    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int columnIndex){
      return colunas[columnIndex];
    }

     @Override
    public Class<?> getColumnClass(int columnIndex) {
        return String.class;
    }


    public void setValueAt(FechamentoCaixa aValue, int rowIndex) {
        FechamentoCaixa fechamentoCaixa = fechamentoCaixas.get(rowIndex);
        
        fechamentoCaixa.setDescricao(aValue.getDescricao());
        fechamentoCaixa.setValor(aValue.getValor());
        fechamentoCaixa.setObservacao(aValue.getObservacao());
        
        fireTableCellUpdated(rowIndex, 0);
        fireTableCellUpdated(rowIndex, 1);
        fireTableCellUpdated(rowIndex, 2);

    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
      FechamentoCaixa fechamentoCaixa = fechamentoCaixas.get(rowIndex);

     switch (columnIndex) {
         case 0:
             fechamentoCaixa.setDescricao(aValue.toString());
         case 1:
             fechamentoCaixa.setValor(new BigDecimal(aValue.toString()));
         case 2:
             fechamentoCaixa.setObservacao(aValue.toString());

         default:
             System.err.println("�ndice da coluna inv�lido");
     }
     fireTableCellUpdated(rowIndex, columnIndex);
     }


    public Object getValueAt(int rowIndex, int columnIndex) {
        FechamentoCaixa fechamentoCaixaSelecionado = fechamentoCaixas.get(rowIndex);
        String valueObject = null;
        switch(columnIndex){
            case 0: valueObject = String.valueOf(fechamentoCaixaSelecionado.getDescricao());
            break;
            case 1: valueObject = String.valueOf(fechamentoCaixaSelecionado.getValor());
            break;
            case 2 : valueObject = fechamentoCaixaSelecionado.getObservacao();
            break;
            default: System.err.println("�ndice inv�lido para propriedade do bean FechamentoCaixa.class");
        }

        return valueObject;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }


    public FechamentoCaixa getFechamentoCaixa(int indiceLinha) {
        return fechamentoCaixas.get(indiceLinha);
    }

    public void addFechamentoCaixa(FechamentoCaixa pFCaixa) {
        fechamentoCaixas.add(pFCaixa);
        int ultimoIndice = getRowCount() - 1;

        fireTableRowsInserted(ultimoIndice, ultimoIndice);
    }


    public void removeFechamentoCaixa(int indiceLinha) {
        fechamentoCaixas.remove(indiceLinha);

        fireTableRowsDeleted(indiceLinha, indiceLinha);
    }


    public void addListaDeFechamentoCaixas(List<FechamentoCaixa> novosFechamentoCaixas) {

        int tamanhoAntigo = getRowCount();
        fechamentoCaixas.addAll(novosFechamentoCaixas);
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }

    public void limpar() {
        fechamentoCaixas.clear();
        fireTableDataChanged();
    }

    public boolean isEmpty() {
        return fechamentoCaixas.isEmpty();
    }

}