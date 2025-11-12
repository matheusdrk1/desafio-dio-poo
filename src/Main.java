import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.sql.SQLOutput;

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

    /*System.out.println(curso1);
    System.out.println(curso2);
    System.out.println(mentoria);*/

    Bootcamp bootcamp = new Bootcamp();
    bootcamp.setNome("Bootcamp Java Developer");
    bootcamp.setDescricao("Descrição Bootcamp Java Developer");
    bootcamp.getConteudos().add(curso1);
    bootcamp.getConteudos().add(curso2);
    bootcamp.getConteudos().add(mentoria);

    Dev devCamila = new Dev();
    devCamila.setNome("Camila");
    devCamila.inscreverBootcamp(bootcamp);
    System.out.println("Conteudos Inscritos Camila:" + devCamila.getConteudosInscritos());
    System.out.println("-");
    devCamila.progredir();
    devCamila.progredir();
    System.out.println("Conteudos Inscritos Camila:" + devCamila.getConteudosInscritos());
    System.out.println("Conteudos Concluidos Camila:" + devCamila.getConteudosConcluidos());
    System.out.println("XP:" + devCamila.calcularTotalXp());
    System.out.println("------------");

    Dev devMatheus = new Dev();
    devMatheus.setNome("Matheus");
    devMatheus.inscreverBootcamp(bootcamp);
    System.out.println("Conteudos Inscritos Matheus:" + devMatheus.getConteudosInscritos());
    System.out.println("-");
    devMatheus.progredir();
    devMatheus.progredir();
    devMatheus.progredir();
    System.out.println("Conteudos Inscritos Matheus:" + devMatheus.getConteudosInscritos());
    System.out.println("Conteudos Concluidos Matheus:" + devMatheus.getConteudosConcluidos());
    System.out.println("XP:" + devMatheus.calcularTotalXp());

}
