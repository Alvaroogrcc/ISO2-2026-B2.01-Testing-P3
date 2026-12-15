# Resultados de testing

- **Fecha:** 15/12/2026
- **Rama:** `hotfix/resultados-testing`
- **Comando ejecutado:** `mvn clean verify`
- **Entorno:** Java 27 (Oracle 27+35-2325) y Maven 3.10.1

## Resultados de Surefire

Informe: `target/surefire-reports/TEST-riego.RiegoInvernaderoTest.xml`

| Métrica | Valor |
|---|---|
| Tests ejecutados | 80 |
| Fallos | 0 |
| Errores | 0 |
| Omitidos | 0 |

Desglose por conjunto de casos de prueba:

| Conjunto | Tests |
|---|---:|
| Apartado 6. Each use | 21 |
| Apartado 7. Pairwise | 35 |
| Apartado 8. Cobertura de decisiones | 8 |
| Apartado 9. MC/DC | 16 |
| **Total** | **80** |

## Cobertura de JaCoCo

Informe: `target/site/jacoco/jacoco.csv`

| Métrica | Cubierto | Total | Porcentaje |
|---|---:|---:|---:|
| Líneas | 16 | 17 | 94,12 % |
| Ramas | 39 | 40 | 97,50 % |
| Instrucciones | 85 | 88 | 96,59 % |
| Complejidad | 20 | 22 | 90,91 % |
| Métodos | 1 | 2 | 50,00 % |

El umbral exigido del 80 % de líneas y de ramas se cumple, por lo que
`mvn clean verify` finaliza con **BUILD SUCCESS**.
