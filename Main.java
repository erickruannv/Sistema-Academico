public class Main {

    static class Aluno {
        private String nome;
        private String matricula;
        private double nota;

        public Aluno(String nome, String matricula, double nota) {

            if (nome == null || nome.isEmpty()) {
                this.nome = "Aluno desconhecido";
            } else {
                this.nome = nome;
            }

            this.matricula = matricula;

            if (nota >= 0 && nota <= 10) {
                this.nota = nota;
            } else {
                this.nota = 0;
            }
        }

        public void setNota(double nota) {
            if (nota >= 0 && nota <= 10) {
                this.nota = nota;
            } else {
                System.out.println("Nota inválida");
            }
        }

        public double getNota() {
            return nota;
        }

        public void ajustarNota(double novaNota) {
            setNota(novaNota);
        }

        public void exibirDados() {
            System.out.println("Nome: " + nome);
            System.out.println("Matricula: " + matricula);
            System.out.println("Nota: " + nota);
        }
    }

    static class AlunoGraduacao extends Aluno {

        public AlunoGraduacao(String nome, String matricula, double nota) {
            super(nome, matricula, nota);
        }

        public boolean verificarAprovacao() {
            return getNota() >= 7;
        }
    }

    static class AlunoPosGraduacao extends Aluno {

        public AlunoPosGraduacao(String nome, String matricula, double nota) {
            super(nome, matricula, nota);
        }

        public boolean verificarAprovacao() {
            return getNota() >= 6;
        }

        public void publicarArtigo() {
            System.out.println("Artigo publicado");
        }
    }

    public static void main(String[] args) {

        AlunoGraduacao a1 = new AlunoGraduacao("Erick", "123", 8);
        a1.exibirDados();
        System.out.println("Aprovado: " + a1.verificarAprovacao());

        System.out.println();

        AlunoPosGraduacao a2 = new AlunoPosGraduacao("Maria", "456", 5);
        a2.exibirDados();
        System.out.println("Aprovado: " + a2.verificarAprovacao());

        a2.publicarArtigo();

        System.out.println();

        a1.ajustarNota(9);
        System.out.println("Nova nota: " + a1.getNota());
    }
}
