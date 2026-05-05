import java.util.ArrayList;

public class CadastroAluno {
    
    // Lista de alunos conforme o diagrama (relação 1 para 0..*)
    private ArrayList<Aluno> listaAlunos;

    public CadastroAluno() {
        this.listaAlunos = new ArrayList<>();
    }

    // Método para adicionar aluno
    public void adicionarAluno(Aluno a) {
        listaAlunos.add(a);
    }

    // Método listarAlunos (void, conforme o diagrama). 
    // Como é void, ele imprime no console.
    public void listarAlunos() {
        for (Aluno a : listaAlunos) {
            System.out.println(a.toString());
        }
    }
    
    // Método auxiliar para a interface gráfica conseguir acessar a lista e mostrar no JTextArea
    public ArrayList<Aluno> getListaAlunos() {
        return listaAlunos;
    }
}