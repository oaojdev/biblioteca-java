# Sistema de Gerenciamento de Biblioteca em JAVA <img align="center" alt="JAVA" height="50" width="50" src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-plain.svg">

## Descrição do Projeto

<P>Este sistema permitirá ao usuário gerenciar uma lista de livros em uma biblioteca usando arrays. O sistema deve permitir adicionar livros, pesquisar por título, excluir livros e listar todos os livros cadastrados</P>

## Menu do Sistema
### O sistema deve apresentar um menu com 4 opções:

- Adicionar Novo Livro
- Pesquisar Livro por Título
- Excluir Livro pelo Título
- Listar Todos os Livros
- Sair do Sistema

### Detalhes das Operações:

- Adicionar Novo Livro:
  - Solicite ao usuário o título e o autor do livro.
  - Armazene as informações em arrays.
  - Exiba uma mensagem confirmando a adição do livro.
- Pesquisar Livro por Título:
  - Permita que o usuário busque um livro pelo título.
  - Se o livro for encontrado, exiba suas informações. Caso contrário, informe "Livro não encontrado."
- Excluir Livro pelo Título:
  - Permita que o usuário exclua um livro pelo título.
  - Se o livro for encontrado e excluído, exiba "Livro excluído com sucesso!". Se não for encontrado, informe "Livro não encontrado."
- Listar Todos os Livros:
  - Mostre todos os livros cadastrados no sistema.
  - Se não houver livros cadastrados, exiba "Nenhum livro cadastrado."

## Feedback nas Operações:

<p>Em todas as operações, fornecer feedback ao usuário.Se uma operação não puder ser concluída (por exemplo, ao tentar excluir um título inexistente), informar ao usuário com a mensagem "Operação falhou: título não encontrado."</p>

## Validação de Dados:

<p>Verificar se todos os campos obrigatórios foram preenchidos antes de realizar o cadastro.</p>
<P>caso não tenha todos campos obrigatórios, enviar feedback do que falta e solicitar novamente</P>
