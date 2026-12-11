# Atividade REST: Pet Shop Elas Tech — passo a passo

Uma API pequena, só com GET, pra treinar as três formas de receber dados numa rota: **nada**, **path variable** (`/adotar/Luna`) e **query param** (`/banho?pet=Mel`).

## Como rodar

1. Abrir a pasta `petshop-rest` no IntelliJ (ele reconhece o `pom.xml` e baixa as dependências).
2. Dar play em `PetshopApplication`.
3. No console, esperar `Tomcat started on port 8080`.
4. Testar no navegador: `http://localhost:8080/pets`.

> Se aparecer `Port 8080 was already in use`, pare a execução anterior ou troque `server.port` no `application.properties`.

Pra rodar os testes automáticos: botão direito em `src/test/java` → **Run 'All Tests'** (ou `mvn test`).

## Estrutura

```
petshop-rest/
├── pom.xml                          só o spring-boot-starter-web (o "kit API")
└── src/main/java/com/elastech/petshop/
    ├── PetshopApplication.java      a classe que liga tudo (@SpringBootApplication)
    ├── controller/PetController.java   todas as rotas /pets
    └── model/Pet.java               o molde do JSON (nome, especie, idade)
```

O controller e o model estão em subpacotes de `com.elastech.petshop`. Isso importa: o Spring só procura classes no pacote da classe principal e nos subpacotes dela. Fora disso, a rota dá 404 sem erro nenhum no console.

---

## Etapa 0 — O controller com prefixo

```java
@RestController
@RequestMapping("/pets")
public class PetController { ... }
```

- `@RestController`: "esta classe recebe requisições, e o que os métodos devolvem vai direto na resposta".
- `@RequestMapping("/pets")`: o prefixo. Toda rota da classe começa com `/pets`, então não precisa repetir em cada método.

## Etapa 1 — `GET /pets`

```java
@GetMapping
public String boasVindas() {
    return "Bem-vinda ao Pet Shop Elas Tech!";
}
```

`@GetMapping` sem caminho responde no próprio prefixo. Devolver uma `String` faz a resposta ser o texto puro.

## Etapa 2 — `GET /pets/horario`

```java
@GetMapping("/horario")
public String horario() { return "Abrimos de segunda a sábado, das 8h às 18h."; }
```

O caminho do método soma com o da classe: `/pets` + `/horario`.

## Etapa 3 — A classe `Pet` e `GET /pets/destaque`

```java
public class Pet {
    private String nome;
    private String especie;
    private int idade;

    public Pet(String nome, String especie, int idade) { ... }
    public String getNome() { return nome; }   // + getEspecie() e getIdade()
}
```

```java
@GetMapping("/destaque")
public Pet destaque() { return new Pet("Thor", "Cachorro", 3); }
```

Resposta: `{ "nome": "Thor", "especie": "Cachorro", "idade": 3 }`.

Ninguém escreveu JSON: o **Jackson** converte o objeto sozinho, **usando os getters**. Sem getters a resposta sai `{}`. Aqui o Pet só **sai** da API (ninguém manda um Pet no corpo), então não precisa de construtor vazio nem de setters. Eles seriam obrigatórios num `@RequestBody`.

## Etapa 4 — `GET /pets/adotar/{nome}` (path variable)

```java
@GetMapping("/adotar/{nome}")
public String adotar(@PathVariable String nome) {
    return "Parabéns! Você adotou " + nome + "!";
}
```

O `{nome}` na rota é um espaço reservado. O `@PathVariable` entrega o valor no parâmetro **de mesmo nome**.
`/pets/adotar/Luna` → `Parabéns! Você adotou Luna!`

## Etapa 5 — `GET /pets/banho?pet=Mel` (query param opcional)

```java
@GetMapping("/banho")
public String banho(@RequestParam(defaultValue = "Seu pet") String pet) {
    return pet + " está tomando banho!";
}
```

- `/pets/banho?pet=Mel` → `Mel está tomando banho!`
- `/pets/banho` → `Seu pet está tomando banho!`

O `defaultValue` deixa o parâmetro opcional. Se ele não vier, entra o valor padrão.

## Etapa 6 — `GET /pets/novo/{nome}`

```java
@GetMapping("/novo/{nome}")
public Pet novo(@PathVariable String nome) { return new Pet(nome, "Gato", 1); }
```

`/pets/novo/Frajola` → `{ "nome": "Frajola", "especie": "Gato", "idade": 1 }`. Ela junta a etapa 3 (devolver objeto) com a etapa 4 (path variable).

## Etapa 7 — `GET /pets/idade-humana?anos=3`

```java
@GetMapping("/idade-humana")
public String idadeHumana(@RequestParam int anos) {
    int humanos = anos * 7;
    return anos + " anos de pet equivalem a " + humanos + " anos humanos!";
}
```

`/pets/idade-humana?anos=3` → `3 anos de pet equivalem a 21 anos humanos!`

### E sem o `?anos=`? O que acontece? Por quê?

Dá **erro 400 (Bad Request)**. No console aparece:

```
Required request parameter 'anos' for method parameter type int is not present
```

**Por quê:** um `@RequestParam` **sem `defaultValue`** é **obrigatório**. Se ele não vem na URL, o Spring nem chama o método e já responde 400, que é "quem pediu mandou o pedido errado". E mesmo marcando `required = false`, o `int` não aceita ficar vazio (`null`), porque é um tipo primitivo. Pra deixar opcional teria que usar `defaultValue = "1"`, por exemplo, ou trocar pra `Integer` e tratar o `null`.

O mesmo 400 aparece em `/pets/idade-humana?anos=tres`: "tres" não vira número.

## Desafio — `GET /pets/consulta?pet=Luna&vet=Carla`

```java
@GetMapping("/consulta")
public String consulta(@RequestParam String pet, @RequestParam String vet) {
    return pet + " tem consulta com a Dra. " + vet + "!";
}
```

Dois query params, cada um com seu `@RequestParam`. Na URL eles são separados por `&`, e a ordem não importa: `?vet=Carla&pet=Luna` dá o mesmo resultado.

---

## Tabela final de testes

| URL | Resposta |
|---|---|
| `/pets` | Bem-vinda ao Pet Shop Elas Tech! |
| `/pets/horario` | Abrimos de segunda a sábado, das 8h às 18h. |
| `/pets/destaque` | `{"nome":"Thor","especie":"Cachorro","idade":3}` |
| `/pets/adotar/Luna` | Parabéns! Você adotou Luna! |
| `/pets/banho?pet=Mel` | Mel está tomando banho! |
| `/pets/banho` | Seu pet está tomando banho! |
| `/pets/novo/Frajola` | `{"nome":"Frajola","especie":"Gato","idade":1}` |
| `/pets/idade-humana?anos=3` | 3 anos de pet equivalem a 21 anos humanos! |
| `/pets/idade-humana` | **400** Bad Request |
| `/pets/consulta?pet=Luna&vet=Carla` | Luna tem consulta com a Dra. Carla! |

Todas essas linhas também estão automatizadas em `PetControllerTest` (MockMvc), e os 9 testes passam.
