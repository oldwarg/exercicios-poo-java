package Lista_Polimorfismo.A2;

public class ItemOrcamentoComplexo extends ItemOrcamento {

    ItemOrcamento[] subItens;
    
    public ItemOrcamentoComplexo(String historico, float valor, ItemOrcamento[] subItens){
        super(historico, valor);
        this.subItens = subItens;
    }

    @Override 
    public float getValor(){
        float soma = 0;
        for(int i = 0; i < this.subItens.length; i++){
            soma += this.subItens[i].getValor();
        }
        return soma;
    }

    public ItemOrcamento encontraItem(String historico){
        for(int i = 0; i < this.subItens.length; i++){
            if(subItens[i].getHistorico().equals(historico)){
                return subItens[i];
            }

            if (subItens[i] instanceof ItemOrcamentoComplexo) {
                ItemOrcamentoComplexo complexo = (ItemOrcamentoComplexo) subItens[i];
                ItemOrcamento achado = complexo.encontraItem(historico);
            
                if (achado != null) {
                return achado;
                }
            }
        }
        return null;
    }
}
