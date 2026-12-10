<div align="center">

<img src="https://img.shields.io/badge/Automa%C3%A7%C3%A3o%20%C2%B7%20Dados-F97316?style=for-the-badge" alt="Automação · Dados">

# CSV → JSON Converter

**Conversão de CSV para JSON com validação de colunas.**

[![Java](https://img.shields.io/badge/Java-17-blue)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-3.9.6-red)](https://maven.apache.org/)

[Portfólio de ScxttZarek](https://github.com/ScxttZarek) · [Código-fonte](https://github.com/ScxttZarek/csv-json-converter)

</div>

---

## 🚀 Funcionalidades

- Leitura de CSV com aspas e vírgulas internas
- Validação de número de colunas
- Saída para arquivo ou stdout
- JSON indentado

## 📦 Como rodar

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.exemplo.scripts.CsvToJsonConverter" -Dexec.args="entrada.csv saida.json"
```

## 🧪 Exemplo

**entrada.csv**
```
nome,idade,cidade
"João Silva",30,"São Paulo"
Maria Oliveira,25,Rio de Janeiro
```

**saída.json**
```json
[
  {
    "nome": "João Silva",
    "idade": "30",
    "cidade": "São Paulo"
  },
  {
    "nome": "Maria Oliveira",
    "idade": "25",
    "cidade": "Rio de Janeiro"
  }
]
```

## ℹ️ Formato e limitações

- Salve o CSV em UTF-8, com cabeçalhos únicos na primeira linha e vírgula como delimitador.
- O conversor lê uma linha física por registro; campos com quebras de linha internas não são suportados.
- Linhas com número incorreto de colunas são ignoradas com um aviso no terminal. Todos os valores do JSON são strings.
- Se o arquivo de saída já existir, ele será sobrescrito. Omita o segundo argumento para imprimir o JSON no terminal.

## 📄 Licença

MIT

---

<div align="center">Projeto de <a href="https://github.com/ScxttZarek">ScxttZarek</a></div>
