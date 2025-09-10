A classe Matriz foi criada para representar uma matriz bidimensional de inteiros.
*** Atributos
- linhas: número de linhas da matriz.
- colunas`: número de colunas da matriz.
- elementosMatriz: estrutura interna (int[][]) onde os valores são armazenados.

*** Métodos principais
- preenchimentoManual: Permite ao usuário inserir os valores manualmente, célula por célula.
- preenchimentoAutomatico: Preenche a matriz automaticamente com valores aleatórios entre min e max.
- removerEmPosicaoEspecifica(int i, int j): Substitui o valor da posição informada por 0.
- exibirTubular()`: Mostra a matriz em formato tabular.
- Métodos de ordenação:
    - ordenarLinhasMerge(): Aplica Merge Sort em cada linha da matriz.
    - ordenarColunasBubble(): Aplica Bubble Sort em cada coluna da matriz.
    - ordenarMatrizComoVetorBubble(): Achata a matriz em um vetor, ordena com Bubble Sort e reconstrói a matriz.

*** Lógica
- Preenchimento manual: Percorre cada posição da matriz com dois laços (for), pedindo a entrada do usuário.
- Preenchimento automático: Utiliza a classe Random para gerar números no intervalo definido.
- Remoção: Acesso direto ao índice [i][j], atribuindo valor 0.
- Exibição tabular: Usa printf para alinhar os valores em formato de tabela.
- Ordenação por linhas: Cada linha é tratada como um vetor independente, sendo ordenada pelo Merge Sort.
- Ordenação por colunas: Cada coluna é extraída como vetor, ordenada pelo Bubble Sort, e reinserida na matriz.
- Ordenação completa: Todos os elementos são copiados para um vetor linear, ordenados com Bubble Sort e recolocados na matriz.

*** Comparação entre os algoritmos de ordenação
 Bubble Sort
- Abordagem: iterativa.
- Complexidade:
    - Melhor caso: O(n) (quando já está ordenado).
    - Pior caso: O(n²)`.
- Características: Simples de implementar, porém ineficiente para vetores grandes.

 Merge Sort
- Abordagem: recursiva.
- Complexidade:
    - Melhor, médio e pior caso: O(n log n).
- Características: Mais eficiente para grandes volumes de dados, mas exige uso de vetores auxiliares assim consumindo mais memória.

Conclusões

Durante o desenvolvimento, foi possível praticar:
- Manipulação de matrizes bidimensionais em Java sem uso de estruturas prontas.
- Implementação e entendimento de dois algoritmos de ordenação com abordagens diferentes.
- Aplicação prática de ordenação em linhas, colunas e na matriz completa.

 Dificuldades enfrentadas
- Tive muita dificuldade no uso da lógica pela falta de prática.
- Tempo sempre é um desafio.
- Falta de experiência em geral para ajustar o código.

