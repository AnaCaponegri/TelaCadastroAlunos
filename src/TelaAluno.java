import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class TelaAluno extends JFrame {

   
    private JTextField campoMatricula;
    private JTextField campoNome;
    private JTextField campoIdade;
    private JTextField campoCurso;
    private JButton botao;
    private JTextArea areaTexto;

    
    private CadastroAluno cadastro = new CadastroAluno();

    public TelaAluno() {
        setTitle("Cadastro de Alunos");
        
        setSize(400, 350); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

       
        campoMatricula = new JTextField(10);
        campoNome = new JTextField(15);
        campoIdade = new JTextField(5);
        campoCurso = new JTextField(15);

        botao = new JButton("Cadastrar Aluno");
        areaTexto = new JTextArea(10, 32);
        areaTexto.setEditable(false); 

        // Ação do botão
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cadastrarAlunoLogica();
            }
        });

       
        add(new JLabel("Matrícula: "));
        add(campoMatricula);
        
        add(new JLabel("Nome: "));
        add(campoNome);
        
        add(new JLabel("Idade: "));
        add(campoIdade);
        
        add(new JLabel("Curso: "));
        add(campoCurso);
        
        add(botao);
        add(new JScrollPane(areaTexto));
    }

    private void cadastrarAlunoLogica() {
        String matricula = campoMatricula.getText().trim();
        String nome = campoNome.getText().trim();
        String idadeTexto = campoIdade.getText().trim();
        String curso = campoCurso.getText().trim();

        
        if (matricula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A matrícula deve ser preenchida!");
            return;
        }
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome deve ser preenchido!");
            return;
        }
        if (idadeTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A idade deve ser preenchida!");
            return;
        }
        if (curso.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O curso deve ser preenchido!");
            return;
        }

        int idade = 0;
        try {
            idade = Integer.parseInt(idadeTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A idade deve ser um número válido!");
            return;
        }

        if (idade < 0 || idade > 120) {
            JOptionPane.showMessageDialog(this, "Informe uma idade válida!");
            return;
        }

        Aluno aluno = new Aluno(matricula, nome, idade, curso);
        
       
        cadastro.adicionarAluno(aluno);
        
       
        atualizarListaNaTela();

        
        campoMatricula.setText("");
        campoNome.setText("");
        campoIdade.setText("");
        campoCurso.setText("");
        campoMatricula.requestFocus();
    }

    private void atualizarListaNaTela() {
        areaTexto.setText(""); 
      
        for (Aluno a : cadastro.getListaAlunos()) {
            areaTexto.append(a.toString() + "\n");
        }
    }

    public static void main(String[] args) {
        
        new TelaAluno().setVisible(true);
    }
}