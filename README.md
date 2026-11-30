## Sistema de Gestão de Matrículas

![Diagrama de Sequência](Diagrama%20de%20Sequ%C3%AAncia%20de%20Matr%C3%ADcula.png)

**Figura 2 – Diagrama de Sequência do Sistema de Gestão de Matrículas.**

O diagrama apresenta o processo de realização de uma matrícula, incluindo a verificação de duplicidade, o controle de vagas disponíveis e a confirmação do cadastro. Quando alguma validação falha, o sistema apresenta uma mensagem de erro.# Sistema de Gestão de Matrículas

Projeto acadêmico desenvolvido em Java com Spring Boot, utilizando MVC, Spring Data JPA, Thymeleaf e H2.

## Funcionalidades

- Cadastro, consulta, edição e exclusão de alunos e cursos.
- Realização e cancelamento de matrículas.
- Bloqueio de matrículas duplicadas.
- Controle automático de vagas.

## Diagrama de Classes

![Diagrama de Classes UML](Diagrama%20Classe.png)

**Figura 1 – Diagrama de Classes do Sistema de Gestão de Matrículas.**

O diagrama apresenta as classes Aluno, Curso, Matricula e DadosComplementares, seus principais atributos, métodos e relacionamentos. Um aluno pode realizar várias matrículas (1:N), um curso pode receber várias matrículas (1:N) e DadosComplementares mantém um relacionamento 1:1 com Aluno.
