# Интеграционное тестирование заказов

Учебный стенд Георгия Горохова использует Java 25, Spring Boot, Maven и две базы H2 в памяти. Сервис пользователей принимает POST /users и GET /users/{id}. При создании и чтении заказа сервис заказов получает карточку клиента по HTTP.

## Запуск в IntelliJ IDEA

Открыть корневой pom.xml как Maven-проект, выбрать JDK 25. Запустить `UserServiceApplication` и `OrderServiceApplication` из соответствующих модулей. Оба приложения и тесты используют базовый пакет `com.gorrokhovgd.integrationtesting`. Порты по умолчанию 18081 и 18082. В Postman импортировать [коллекцию КТ-2](postman/KT2_Service_Integration.postman_collection.json). Для сценария отключения сначала создать заказ при двух работающих приложениях, затем остановить сервис пользователей.

## Наборы проверок

| КТ | Что проверяется | Где найти |
| --- | --- | --- |
| 2 | Контракт API, взаимодействие приложений и отказы | postman, integration-tests |
| 3 | Сценарии интернет-магазина | scenarios |
| 5 | Контроллер с заглушкой, сервис, JDBC и весь путь запроса | order-service, пакет topdown |
| 6 | От JDBC и H2 до сетевого API | order-service, пакет bottomup |
| 7 | Контракт на границе верхних и нижних слоёв | order-service, пакет hybrid |
| 8 | Полная сборка при изменениях в main | .github/workflows/integration-tests.yml |

Команда `mvn clean verify` собирает оба приложения и запускает модульные и межсервисные тесты. Отчёты JUnit находятся в target/surefire-reports и target/failsafe-reports соответствующих модулей. GitHub Actions сохраняет сводку и артефакт с отчётами для каждого прогона.
