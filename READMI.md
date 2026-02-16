Проект автоматизированного тестирования UI

Описание проекта:

	Данный проект содержит автоматизированные UI-тесты для:

		1. веб-приложения (Wikipedia)
		2. Android-приложения Wikipedia

	Тесты реализованы с использованием библиотек:

		1. Selenium WebDriver - для реализации веб-тестов;
		2. Appium (мобильные тесты)
		3. TestNG (организация тестов)
		4. Gradle (сборка проекта)

Технологический стек проекта:

		1. Java 17+
		2. Gradle
		3. Selenium WebDriver
		4. Appium Java Client
		5. TestNG
		6. WebDriverManager
Структура проекта
		src/test/java
		 	base           // базовые классы для инициализации драйверов
		 	pages
		 		web       // Page Object для веб
		 		mobile    // Page Object для мобильного приложения
		 	tests
		 		web       // веб-тесты
		 		mobile    // мобильные тесты
		 	utils          // утилиты (конфиг, ожидания)
 
		src/test/resources
		 	config.properties  // конфигурация
		 	
Конфигурация проекта:

	Основные параметры вынесены в файл:
	
	src/test/resources/config.properties
	
	Пример:
	
	base.url=https://www.wikipedia.org/
	browser=chrome
	
	appium.url=http://127.0.0.1:4723
	platformName=Android
	deviceName=Android Emulator
	appPackage=org.wikipedia
	appActivity=.main.MainActivity
	Веб-тесты (Selenium)
	
	Реализованы с использованием Page Object Model.

Покрытые сценарии:

	1. Поиск статьи по ключевому слову

	2. Проверка заголовка страницы

	3. Переключение языка

	4. Проверка отображения элементов страницы

Дополнительно:

	Используется WebDriverWait для стабильности тестов

	Используется DataProvider для параметризации поиска

Мобильные тесты (Appium)
	Тесты выполняются на Android-эмуляторе.

	Покрытые сценарии:

		1. Поиск статьи

		2. Открытие статьи и проверка заголовка

		3. Прокрутка страницы

		4. Подготовка окружения

Перед запуском убедитесь, что установлены:

	Java 17+
	
	Gradle
	
	Android SDK
	
	Android Emulator
	
	Appium Server

Запуск тестов
	Веб-тесты
		gradlew test
		
	Мобильные тесты

		1. Запустите Android-эмулятор

		2. Запустите Appium сервер

	Запустите тесты командой:
		gradlew test
		
Особенности реализации:

	1. Использован паттерн Page Object Model

	2. Конфигурация вынесена в config.properties

	3. Реализованы явные ожидания (WebDriverWait)

	4. Используется TestNG для управления тестами

	5. Поддерживается параметризация тестов (DataProvider)

Возможные проблемы:

	1. Тесты могут падать при изменении структуры сайта
	
	2. Для мобильных тестов необходимо актуальное приложение Wikipedia
	
	3. Убедитесь, что Appium сервер запущен перед стартом тестов



