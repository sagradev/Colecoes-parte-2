# 📘 Projeto: Separar Nomes por Sexo em Java 

## 📖 Descrição Este projeto implementa um programa em Java que lê o **nome** e o **sexo** de várias pessoas e organiza os nomes em duas listas distintas: uma para homens e outra para mulheres. O objetivo é praticar conceitos de entrada de dados, estruturas de repetição, condicionais e uso de coleções (`ArrayList`). 

--- ## 🧩 Estrutura do Código ###

**Variáveis e Estruturas** 
- `Scanner` → usado para ler entradas do usuário. 
- `ArrayList<String> homens` → armazena os nomes masculinos. 
- `ArrayList<String> mulheres` → armazena os nomes femininos. 

### **Lógica** 
1. O programa solicita ao usuário que digite um nome. 
2. Se o usuário digitar `"sair"`, o programa encerra a leitura. 
3. Caso contrário, o programa pede o sexo (`M` ou `F`). 
4. Se o sexo for `M`, o nome é adicionado à lista de homens. 
5. Se o sexo for `F`, o nome é adicionado à lista de mulheres. 
6. Se o sexo for inválido, o programa informa o erro. 
7. Ao final, o programa exibe as duas listas separadas.