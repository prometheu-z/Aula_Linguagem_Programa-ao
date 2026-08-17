package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlunoController {

    @GetMapping("/")
    public String inicio(){
        return "Bem vindo ao projeto Spring";
    }

    @GetMapping("/aluno")
    public String aluno(){
        return "Gabriel Sampaio de Jesus";
    }

    @GetMapping("/disciplina")
    public String disciplina(){
        return "Linguagem de programação 2";
    }

    @GetMapping("/projeto")
    public String projeto(){
        return "O projeto dessa disciplina será a criação do sistema de gestão de chamados";
    }

    @GetMapping("/status")
    public String status(){
        return "Projeto Spring boot executando";
    }
}
