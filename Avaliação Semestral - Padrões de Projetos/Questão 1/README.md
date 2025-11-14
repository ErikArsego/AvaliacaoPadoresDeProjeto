# Sistema de Relatórios Operacionais (Factory Method)

O objetivo é implementar um sistema capaz de gerar diferentes tipos de relatórios operacionais utilizando o padrão **Factory Method**.  
Foram implementados dois tipos de relatório: **diário** e **semanal**.

---

## Estrutura do Projeto

### **Relatorio (classe abstrata)**
Define o fluxo geral de geração de um relatório (carregar dados, processar métricas e formatar a saída).  
Cada tipo concreto implementa esse comportamento de acordo com suas necessidades.

### **Relatórios implementados**
- `RelatorioDiario`
- `RelatorioSemanal`

### **Fábricas**
Aplicam o Factory Method para criar os objetos corretos:

- `FabricaRelatorio` (abstrata)  
- `FabricaRelatorioDiario`  
- `FabricaRelatorioSemanal`  

### **Aplicacao**
Classe principal usada apenas para testar a geração dos relatórios.

---

## Como executar

Na pasta onde estão os arquivos `.java`, executar:

```bash
javac *.java
java Aplicacao
