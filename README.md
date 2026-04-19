# Bands API

API simples para consultar bandas musicais a partir de uma API externa.

---

## 🚀 Tecnologias
- Java 21
- Spring Boot
- WebClient
- Resilience4j
- ConcurrentHashMap (cache)
- JUnit + Mockito

---

## 🧠 Arquitetura
Arquitetura hexagonal (ports and adapters):

Controller → UseCase → Port → Adapter

- Controller: entrada HTTP
- UseCase: regras (filtro/ordenação)
- Port: contrato
- Adapter: API externa + cache

---

## 📡 Endpoint

### GET /bands

Parâmetros opcionais:

- `name` → filtra por nome
- `sortBy` → `name` (ASC) ou `numPlays` (DESC)

---

## 📌 Exemplos

GET /bands  
GET /bands?name=metalica  
GET /bands?sortBy=name  
GET /bands?sortBy=numPlays  

---

## ⚡ Cache
- Cache em memória (ConcurrentHashMap)
- Estratégia: cache-first
- TTL configurável
- Fallback usa cache em falha da API

---

## 🔁 Resiliência
- Retry
- Circuit Breaker
- Timeout na chamada externa

---

## 🧪 Testes
- UseCase
- Cache

---

## ▶️ Executar

mvn clean install  
mvn spring-boot:run

URL:
http://localhost:8080/bands

 