<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>М.Сумки · README</title>
    <style>
        /* GitHub Readme стиль */
        body {
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
            font-size: 16px;
            line-height: 1.6;
            color: #24292e;
            background-color: #ffffff;
            max-width: 1012px;
            margin: 0 auto;
            padding: 32px;
        }

        h1, h2, h3, h4 {
            margin-top: 24px;
            margin-bottom: 16px;
            font-weight: 600;
            line-height: 1.25;
            border-bottom: 1px solid #eaecef;
            padding-bottom: 0.3em;
        }

        h1 { font-size: 2em; }
        h2 { font-size: 1.5em; }
        h3 { font-size: 1.25em; }

        p, ul, ol {
            margin-top: 0;
            margin-bottom: 16px;
        }

        code {
            padding: 0.2em 0.4em;
            margin: 0;
            font-size: 85%;
            background-color: rgba(27, 31, 35, 0.05);
            border-radius: 3px;
            font-family: "SF Mono", Monaco, Consolas, "Liberation Mono", Courier, monospace;
        }

        pre {
            padding: 16px;
            overflow: auto;
            font-size: 85%;
            line-height: 1.45;
            background-color: #f6f8fa;
            border-radius: 3px;
            margin-bottom: 16px;
        }

        pre code {
            background-color: transparent;
            padding: 0;
        }

        table {
            display: block;
            width: 100%;
            overflow: auto;
            border-collapse: collapse;
            margin-bottom: 16px;
        }

        th {
            font-weight: 600;
            background-color: #f6f8fa;
        }

        th, td {
            padding: 6px 13px;
            border: 1px solid #dfe2e5;
        }

        blockquote {
            padding: 0 1em;
            color: #6a737d;
            border-left: 0.25em solid #dfe2e5;
            margin: 0 0 16px 0;
        }

        img {
            max-width: 100%;
            box-sizing: content-box;
        }

        hr {
            height: 0.25em;
            padding: 0;
            margin: 24px 0;
            background-color: #e1e4e8;
            border: 0;
        }

        a {
            color: #0366d6;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }

        .feature-list {
            display: flex;
            flex-wrap: wrap;
            gap: 16px;
            margin: 24px 0;
        }

        .feature-item {
            flex: 1 1 250px;
            padding: 16px;
            background-color: #f6f8fa;
            border-radius: 6px;
            border: 1px solid #e1e4e8;
        }

        .feature-icon {
            font-size: 24px;
            margin-bottom: 8px;
        }

        .tech-badge {
            display: inline-block;
            padding: 4px 10px;
            margin: 0 4px 4px 0;
            background-color: #f1f8ff;
            border: 1px solid #c8e1ff;
            border-radius: 3px;
            font-size: 14px;
            color: #0366d6;
        }

        .step-list {
            padding-left: 24px;
            list-style-type: none;
        }

        .step-list li {
            margin-bottom: 8px;
            position: relative;
        }

        .step-list li::before {
            content: "✓";
            color: #28a745;
            font-weight: bold;
            position: absolute;
            left: -20px;
        }

        .badge {
            display: inline-block;
            padding: 3px 7px;
            font-size: 12px;
            font-weight: 600;
            line-height: 1;
            border-radius: 3px;
            background-color: #e7f3ff;
            color: #0366d6;
            margin-left: 6px;
        }

        .note {
            padding: 16px;
            margin-bottom: 16px;
            background-color: #fff5b1;
            border-left: 4px solid #f9c513;
            border-radius: 3px;
        }

        .footer {
            margin-top: 40px;
            padding-top: 20px;
            border-top: 1px solid #eaecef;
            text-align: center;
            color: #586069;
            font-size: 14px;
        }
    </style>
</head>
<body>

    <!-- Заголовок -->
    <h1 align="center">👜 М.Сумки</h1>
    
    <p align="center">
        <b>Информационная система для учёта и анализа качества услуг</b><br>
        <i>ИП Кубарев · Розничная продажа сумок и аксессуаров</i>
    </p>

    <p align="center">
        <a href="#-основные-возможности">Возможности</a> •
        <a href="#-технологии">Технологии</a> •
        <a href="#-структура-проекта">Структура</a> •
        <a href="#-сборка-и-запуск">Сборка</a> •
        <a href="#-руководство-пользователя">Руководство</a> •
        <a href="#-база-данных">База данных</a>
    </p>

    <hr>

    <!-- О проекте -->
    <h2>📌 О проекте</h2>
    
    <p>
        <strong>М.Сумки</strong> — мобильное приложение для автоматизации процессов контроля качества услуг 
        в компании <strong>«ИП Кубарев»</strong> (розничная продажа сумок и аксессуаров). Проект разработан 
        на основе курсовой работы Тропкина И.Б. (группа 4-09ПС-3, Тверской промышленно-экономический колледж, 2025).
    </p>

    <p>
        <em>Оригинальный проект был реализован на C#/WPF с СУБД Microsoft SQL Server. Данная мобильная версия 
        адаптирует ключевые функции для платформы Android, сохраняя ролевую модель, структуру данных и основные 
        бизнес-процессы.</em>
    </p>

    <hr>

    <!-- Основные возможности -->
    <h2>✨ Основные возможности</h2>

    <div class="feature-list">
        <div class="feature-item">
            <div class="feature-icon">👤</div>
            <h3 style="margin: 0 0 8px 0;">Личный профиль</h3>
            <p style="margin: 0;">Регистрация и управление персональными данными пользователя</p>
        </div>
        <div class="feature-item">
            <div class="feature-icon">📦</div>
            <h3 style="margin: 0 0 8px 0;">Каталог товаров</h3>
            <p style="margin: 0;">Просмотр категорий и товаров (сумки, аксессуары)</p>
        </div>
        <div class="feature-item">
            <div class="feature-icon">⭐</div>
            <h3 style="margin: 0 0 8px 0;">Отзывы</h3>
            <p style="margin: 0;">Просмотр отзывов о товарах по категориям</p>
        </div>
        <div class="feature-item">
            <div class="feature-icon">💳</div>
            <h3 style="margin: 0 0 8px 0;">Карта покупателя</h3>
            <p style="margin: 0;">Персональная карта со штрих-кодом для бонусов и скидок</p>
        </div>
    </div>

    <hr>

    <!-- Технологии -->
    <h2>🛠 Технологии</h2>

    <p>
        <span class="tech-badge">Kotlin 1.9.20</span>
        <span class="tech-badge">Android 15+</span>
        <span class="tech-badge">Room 2.6.1</span>
        <span class="tech-badge">Coroutines 1.7.3</span>
        <span class="tech-badge">MVVM</span>
        <span class="tech-badge">LiveData</span>
        <span class="tech-badge">ViewPager2</span>
        <span class="tech-badge">Material Design 3</span>
    </p>

    <table>
        <thead>
            <tr>
                <th>Компонент</th>
                <th>Назначение</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><strong>Kotlin</strong></td>
                <td>Основной язык разработки для Android</td>
            </tr>
            <tr>
                <td><strong>MVVM + ViewModel</strong></td>
                <td>Архитектура, разделение логики и UI</td>
            </tr>
            <tr>
                <td><strong>LiveData</strong></td>
                <td>Реактивное обновление данных</td>
            </tr>
            <tr>
                <td><strong>ViewPager2 + TabLayout</strong></td>
                <td>Многостраничный интерфейс</td>
            </tr>
            <tr>
                <td><strong>RecyclerView</strong></td>
                <td>Отображение списков категорий и товаров</td>
            </tr>
            <tr>
                <td><strong>Room + Coroutines</strong></td>
                <td>Локальная база данных и асинхронность</td>
            </tr>
        </tbody>
    </table>

    <hr>

    <!-- Структура проекта -->
    <h2>📁 Структура проекта</h2>

    <pre>
📦 M.Sumki
├── 📂 app
│   ├── 📂 src/main/java/com/msumki
│   │   ├── 📂 data
│   │   │   ├── 📂 dao          # Room DAO интерфейсы
│   │   │   ├── 📂 entity       # Сущности БД
│   │   │   └── 📂 repository   # Репозитории
│   │   ├── 📂 ui
│   │   │   ├── 📂 auth         # Регистрация / Вход
│   │   │   ├── 📂 catalog      # Каталог товаров
│   │   │   ├── 📂 profile      # Личный кабинет
│   │   │   ├── 📂 card         # Карта покупателя
│   │   │   └── 📂 reviews      # Отзывы
│   │   ├── 📂 viewmodel        # ViewModel компоненты
│   │   └── 📂 utils            # Утилиты
│   └── 📂 res                  # Ресурсы (макеты, изображения)
└── README.md</pre>

    <hr>

    <!-- Сборка и запуск -->
    <h2>🚀 Сборка и запуск</h2>

    <ol class="step-list">
        <li><strong>Клонируйте репозиторий</strong> или откройте проект в <strong>Android Studio</strong></li>
        <li>Убедитесь, что используется <strong>Android Gradle Plugin 8.2.0</strong> и <strong>Gradle 8.4</strong></li>
        <li>Выполните синхронизацию: <code>File → Sync Project with Gradle Files</code></li>
        <li>Запустите приложение на эмуляторе или реальном устройстве (Android 6.0+)</li>
    </ol>

    <blockquote>
        💡 <strong>Совет:</strong> База данных создаётся автоматически при первом запуске. Для перехода на удалённый SQL Server потребуется адаптация DAO-слоя.
    </blockquote>

    <hr>

    <!-- Руководство пользователя -->
    <h2>📘 Руководство пользователя</h2>

    <h3>📝 Регистрация</h3>
    <ol class="step-list">
        <li>На экране входа нажмите <strong>«Зарегистрироваться»</strong></li>
        <li>Заполните поля:
            <ul>
                <li><strong>Email</strong> — электронная почта</li>
                <li><strong>Пароль</strong> — не менее 6 символов</li>
                <li><strong>Подтверждение пароля</strong> — повторите пароль</li>
                <li><strong>ФИО</strong> — фамилия, имя, отчество</li>
                <li><strong>Телефон</strong> — 11 цифр (например, 89991234567)</li>
                <li><strong>Дата рождения</strong> — в формате ДД.ММ.ГГГГ</li>
            </ul>
        </li>
        <li>Нажмите <strong>«Зарегистрироваться»</strong></li>
        <li>После успешной регистрации — автоматический переход на экран входа</li>
    </ol>

    <h3>🔐 Вход в систему</h3>
    <ol class="step-list">
        <li>Введите <strong>Email</strong> и <strong>пароль</strong></li>
        <li>Нажмите <strong>«Войти»</strong></li>
        <li>При успешном входе открывается главный экран (Каталог)</li>
    </ol>

    <blockquote>
        ⚠️ <strong>При ошибке</strong> поля подсвечиваются красным. Проверьте правильность ввода данных.
    </blockquote>

    <h3>🏠 Главный экран (Каталог)</h3>
    <ul class="step-list">
        <li><strong>Кнопка «Личный кабинет»</strong> — переход в профиль</li>
        <li><strong>Категории товаров</strong> — нажмите для просмотра отзывов</li>
    </ul>

    <h3>👤 Личный кабинет</h3>
    <ul class="step-list">
        <li><strong>Приветствие:</strong> «Добро пожаловать, [Имя]!»</li>
        <li><strong>Отображается:</strong> ФИО, дата рождения, телефон, email</li>
        <li><strong>Кнопка «Карта покупателя»</strong> — переход к карте</li>
        <li><strong>Кнопка «Назад в каталог»</strong> — возврат</li>
    </ul>

    <h3>💳 Карта покупателя</h3>
    <ul class="step-list">
        <li>Открывается кнопкой <strong>«Перейти к карте»</strong> в профиле</li>
        <li>Содержит: имя владельца, штрих-код, информацию о карте</li>
        <li><strong>Использование:</strong> покажите штрих-код кассиру или назовите номер карты</li>
        <li><strong>Возврат:</strong> кнопка «Вернуться в личный кабинет»</li>
    </ul>

    <h3>⭐ Отзывы</h3>
    <ol class="step-list">
        <li>На главном экране выберите категорию товаров</li>
        <li>Откроется экран с отзывами</li>
        <li>Возврат: кнопка <strong>«Вернуться в каталог»</strong></li>
    </ol>

    <hr>

    <!-- База данных -->
    <h2>🗄 База данных</h2>

    <p>Приложение использует <strong>Room</strong> для локального хранения. Схема совместима с SQL Server.</p>

    <table>
        <thead>
            <tr>
                <th>Таблица</th>
                <th>Описание</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><code>users</code></td>
                <td>Пользователи (email, пароль, ФИО, телефон, дата рождения)</td>
            </tr>
            <tr>
                <td><code>categories</code></td>
                <td>Категории товаров</td>
            </tr>
            <tr>
                <td><code>products</code></td>
                <td>Товары (сумки, аксессуары)</td>
            </tr>
            <tr>
                <td><code>reviews</code></td>
                <td>Отзывы пользователей</td>
            </tr>
            <tr>
                <td><code>loyalty_cards</code></td>
                <td>Карты покупателя (номер, штрих-код, бонусы)</td>
            </tr>
        </tbody>
    </table>

    <blockquote>
        ⚠️ <strong>Важно:</strong> Структура спроектирована с учётом возможной миграции на удалённый SQL Server.
    </blockquote>

    <hr>

    <!-- Автор и благодарности -->
    <h2>📄 Об авторе</h2>

    <p>
        <strong>Автор проекта:</strong> Тропкин Илья Борисович, группа 4-09ПС-3<br>
        <strong>Руководитель:</strong> Малый Алексей Викторович<br>
        <strong>Учебное заведение:</strong> ГБПОУ «Тверской промышленно-экономический колледж»<br>
        <strong>Год разработки:</strong> 2025-2026
    </p>

    <p>
        Оригинальный курсовой проект <strong>«Разработка информационной системы "ИП Кубарев"»</strong> был выполнен 
        на платформе .NET (C#/WPF) с использованием СУБД Microsoft SQL Server. Мобильная версия адаптирует ключевые 
        функции для Android, сохраняя основные бизнес-процессы и структуру данных.
    </p>

    <hr>

    <!-- Лицензия -->
    <h2>📄 Лицензия</h2>

    <p>Проект предназначен для образовательных целей и демонстрации навыков разработки.</p>

    <!-- Футер -->
    <div class="footer">
        <p>© 2026 М.Сумки | ИП Кубарев</p>
        <p>Версия 2.0.0 · Мобильное приложение для Android</p>
        <p><a href="#">Вернуться к началу</a></p>
    </div>

</body>
</html>
