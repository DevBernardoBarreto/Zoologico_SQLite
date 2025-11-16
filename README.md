
Como Executar o Projeto (Sem Compilar Novamente)

Se nenhum arquivo foi alterado, não é necessário recompilar. Basta rodar o comando:

Windows (CMD ou PowerShell)
java -cp "bin;lib/sqlite-jdbc-3.51.0.0.jar" Main


 COMPILAR (quando alterar algum arquivo)

Sempre rode este comando dentro da pasta do projeto:

Windows (CMD ou PowerShell)
javac -cp ".;lib/sqlite-jdbc-3.51.0.0.jar" -d bin src/*.java