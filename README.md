# PokeTrainer API

API em **Spring Boot** para gerenciamento de Treinadores e Pokémons, integrando com a [PokéAPI](https://pokeapi.co/) para pegar informações de Pokémons.

---

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Web
- Feign Client
- H2 (ou outro banco configurável)
- Lombok
- Maven

---

## Funcionalidades

- **Treinadores**
    - Criar, ler, atualizar e deletar treinadores.
    - Associar Pokémon favorito (busca na PokéAPI se não existir no DB).
- **Pokémons**
    - Salva informações básicas: nome, altura, peso e tipos.
    - Integração automática com a PokéAPI.

---

## Endpoints

### Treinadores

| Método | Endpoint            | Descrição                       |
|--------|-------------------|---------------------------------|
| GET    | `/trainers`        | Lista todos os treinadores      |
| GET    | `/trainers/{id}`   | Busca treinador por ID          |
| POST   | `/trainers`        | Cria um treinador               |
| PUT    | `/trainers/{id}`   | Atualiza treinador              |
| DELETE | `/trainers/{id}`   | Deleta treinador                |

---

## Exemplo de Requisição

**POST /trainers**

```json
{
  "name": "Ash",
  "age": 10,
  "favoritePokemonName": "pikachu"
}
