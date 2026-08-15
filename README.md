# CSV to JSON Converter

[![Java](https://img.shields.io/badge/Java-17-blue)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-3.9.6-red)](https://maven.apache.org/)

Converte arquivos CSV para JSON com suporte a aspas e validação de colunas.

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

## 📄 Licença

MIT
