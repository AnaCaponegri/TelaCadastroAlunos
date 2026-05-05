import java.util.ArrayList;

public class CadastroAluno {
    
    private ArrayList<Aluno> listaAlunos;

    public CadastroAluno() {
        this.listaAlunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno a) {
        listaAlunos.add(a);
    }

    public void listarAlunos() {
        for (Aluno a : listaAlunos) {
            System.out.println(a.toString());
        }
    }
    
    public ArrayList<Aluno> getListaAlunos() {
        return listaAlunos;
    }
}