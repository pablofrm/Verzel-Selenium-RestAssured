# Verzel Selenium

Automação Java com Selenium WebDriver e RestAssured, Page Object simples, dos casos da Verzel Store.

## Clonar
```bash
git clone https://github.com/pablofrm/Verzel-Selenium-RestAssured.git
cd Verzel-Selenium-RestAssured
```

## Instalar
Pré-requisitos: Java 17+, Maven e Chrome.
```bash
mvn test-compile
```

## Executar
```bash
mvn test
```

## Lógica
Híbrido simples: API prepara/valida massa com RestAssured, Selenium executa fluxo crítico na interface, API/SQL valida resultado. Page Objects em `pages`, API em `api`, testes em `tests`.
