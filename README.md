# Protótipo Antifraude API

API REST desenvolvida em Java com Spring Boot para triagem básica de risco de transações e aplicação de práticas de proteção de dados (LGPD).

## Endpoints

### `POST /api/v1/analise`
Recebe os dados de uma transação em JSON, avalia o nível de risco e retorna a análise com o CPF mascarado.

**Exemplo de requisição:**
```json
{
  "cpf": "12345678900",
  "valor": 8500.00,
  "cidadeOrigem": "Brasília",
  "horaTransacao": 3
}
```
