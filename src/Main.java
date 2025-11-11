import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

void main() {
    Curso curso1 = new Curso();
    curso1.setTitulo("curso Java");
    curso1.setDescricao("descrição curso java");
    curso1.setCargaHorario(8);

    Curso curso2 = new Curso();
    curso2.setTitulo("curso JS");
    curso2.setDescricao("descrição curso js");
    curso2.setCargaHorario(4);

    Mentoria mentoria = new Mentoria();
    mentoria.setTitulo("mentoria de java");
    mentoria.setDescricao("descriçao mentoria de java");
    mentoria.setData(LocalDate.now());

    System.out.println(curso1);
    System.out.println(curso2);
    System.out.println(mentoria);

}
