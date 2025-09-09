package atividade4uc9;

import java.util.ArrayList;
import java.util.List;

public class DadosListagem {
    private static final List<Dados> list = new ArrayList<>();
    
    public static List<Dados> listar() {
        return list;
    }
    
    public static void Adicionar(Dados dado) {
        list.add(dado);
    }
    
    public static String Exportar() {
        StringBuilder sb = new StringBuilder();
        
        for(Dados d : list) {
            sb.append("Data: ").append(d.getData()).append("\n");
            sb.append("Hora: ").append(d.getHora()).append("\n");
            sb.append("Sistólica: ").append(d.getSistorica()).append("\n");
            sb.append("Diastólica: ").append(d.getDiastolica()).append("\n");
            sb.append("Estresse: ").append(d.getEstresse()).append("\n");
            sb.append("===================================");
        }
        
        return sb.toString();
        
    }
}
