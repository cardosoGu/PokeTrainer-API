MVP

Objetivo: “API de treinador Pokémon: captura, PC, time de 6, moves/IV, login e segurança.”
MVP: auth + captura + listar PC + montar time.
Fora do MVP (roadmap): batalha, trocas, achievements, etc.


Regras e qualidade

Setup Postgres + Flyway/Liquibase
JWT login/register
Entidades base: User, CapturedPokemon, TeamSlot
Endpoints: capture + PC list + team get/put



Validações: limite 6, slot único, não duplicar, ownership
Error handler padrão + DTOs + Bean Validation
Swagger/OpenAPI
Testes (service + controller)