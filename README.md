# Название проекта

Автоматизированные UI-тесты для Effective Mobile на базе Selenium WebDriver + TestNG + Allure.

## Технологический стек
- Java 17+
- Maven 3.9+
- Selenium WebDriver 4.x
- TestNG 7.x
- Allure 2.x
- WebDriverManager (для управления драйверами)
]
## Требования
```bash
# Установка Java
java -version  # должна быть 17+

# Установка Maven
mvn -v         # должна быть 3.9+

# 1. Клонировать репозиторий
git clone https://github.com/ваш-репо/проект.git
cd проект

# 2. Собрать проект
mvn clean compile

# 3. Запустить тесты
mvn test -Dsurefire.suiteXmlFiles=src/test/java/ru/effective_mobile/testng/testng.xml

# После запуска тестов:
mvn io.qameta.allure:allure-maven:report          # сгенерировать отчёт в target/allure-report
mvn io.qameta.allure:allure-maven:serve           # открыть отчёт в браузере

# Или через CLI:
allure serve target/allure-results