import java.util.ArrayList;

public class Cliente {
    private String nome;
    private ArrayList<Casa> casas_c;

    public Cliente(String nome){
        this.nome=nome;
        casas_c = new ArrayList<Casa>();
    }

    public String getNome(){
        return nome;
    }

    public boolean comprarCasa(Casa c){
        return casas_c.add(c);
    }

    public ArrayList<Casa> consultarCasasCompradas() {
        ArrayList<Casa> aux = new ArrayList<Casa>();
        for (Casa c: casas_c) {
            aux.add(c);
        }
        return aux;
    }
}
