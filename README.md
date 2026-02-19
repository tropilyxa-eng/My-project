<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>М.Сумки | ИП Кубарев</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, sans-serif;
            line-height: 1.6;
            color: #1e293b;
            background: #f8fafc;
            padding: 2rem 1rem;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 24px;
            box-shadow: 0 20px 40px -15px rgba(0,0,0,0.15);
            overflow: hidden;
        }

        .header {
            background: linear-gradient(135deg, #6366f1 0%, #a855f7 100%);
            color: white;
            padding: 2.5rem 2rem;
            text-align: center;
        }

        .header h1 {
            font-size: 2.5rem;
            font-weight: 700;
            margin-bottom: 0.5rem;
            letter-spacing: -0.02em;
        }

        .header .subtitle {
            font-size: 1.1rem;
            opacity: 0.95;
            max-width: 600px;
            margin: 0 auto;
        }

        .header .version {
            display: inline-block;
            background: rgba(255,255,255,0.2);
            padding: 0.25rem 1rem;
            border-radius: 100px;
            font-size: 0.9rem;
            margin-top: 1rem;
            backdrop-filter: blur(10px);
        }

        .nav {
            background: #f1f5f9;
            padding: 1rem 2rem;
            display: flex;
            flex-wrap: wrap;
            gap: 0.75rem;
            border-bottom: 1px solid #e2e8f0;
            justify-content: center;
        }

        .nav a {
            background: white;
            padding: 0.5rem 1.2rem;
            border-radius: 100px;
            font-size: 0.95rem;
            font-weight: 500;
            color: #6366f1;
            text-decoration: none;
            border: 1px solid #cbd5e1;
            transition: all 0.2s;
        }

        .nav a:hover {
            background: #6366f1;
            color: white;
            border-color: #6366f1;
            transform: translateY(-2px);
            box-shadow: 0 10px 20px -10px #6366f1;
        }

        .content {
            padding: 2rem;
        }

        .section {
            margin-bottom: 3rem;
            scroll-margin-top: 1rem;
        }

        .section-title {
            font-size: 1.8rem;
            font-weight: 700;
            color: #0f172a;
            margin-bottom: 1.5rem;
            padding-bottom: 0.5rem;
            border-bottom: 3px solid #e2e8f0;
            display: flex;
            align-items: center;
            gap: 0.75rem;
        }

        .section-title span {
            background: #6366f1;
            color: white;
            width: 40px;
            height: 40px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border-radius: 12px;
            font-size: 1.2rem;
        }

        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1.5rem;
            margin: 1.5rem 0;
        }

        .feature-card {
            background: white;
            border: 1px solid #e2e8f0;
            border-radius: 20px;
            padding: 1.5rem;
            transition: all 0.3s;
        }

        .feature-card:hover {
            transform: translateY(-4px);
            box-shadow: 0 20px 30px -15px rgba(99, 102, 241, 0.2);
            border-color: #6366f1;
        }

        .feature-icon {
            background: #f1f5f9;
            width: 48px;
            height: 48px;
            border-radius: 16px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.5rem;
            margin-bottom: 1rem;
            color: #6366f1;
        }

        .tech-stack {
            display: flex;
            flex-wrap: wrap;
            gap: 0.75rem;
            margin: 1.5rem 0;
            justify-content: center;
        }

        .tech-badge {
            background: #f1f5f9;
            color: #334155;
            padding: 0.5rem 1.2rem;
            border-radius: 100px;
            font-size: 0.95rem;
            font-weight: 500;
            border: 1px solid #e2e8f0;
        }

        .tech-badge:hover {
            background: #6366f1;
            color: white;
            border-color: #6366f1;
        }

        .table {
            width: 100%;
            border-collapse: collapse;
            margin: 1.5rem 0;
            background: white;
            border-radius: 16px;
            overflow: hidden;
            box-shadow: 0 4px 12px rgba(0,0,0,0.05);
        }

        .table th {
            background: #f1f5f9;
            padding: 1rem;
            text-align: left;
            font-weight: 600;
            color: #334155;
        }

        .table td {
            padding: 1rem;
            border-top: 1px solid #e2e8f0;
        }

        .step-list {
            list-style: none;
            padding: 0;
        }

        .step-list li {
            padding: 0.75rem 0;
            padding-left: 2rem;
            position: relative;
            border-bottom: 1px dashed #e2e8f0;
        }

        .step-list li:last-child {
            border-bottom: none;
        }

        .step-list li::before {
            content: "✅";
            position: absolute;
            left: 0;
            color: #6366f1;
            font-size: 1rem;
        }

        .guide-section {
            background: #f8fafc;
            border-radius: 20px;
            padding: 1.5rem;
            margin: 1.5rem 0;
            border: 1px solid #e2e8f0;
        }

        .guide-section h3 {
            color: #6366f1;
            margin-bottom: 1rem;
            font-size: 1.3rem;
        }

        .note {
            background: #fff7ed;
            border-left: 4px solid #f97316;
            padding: 1rem 1.5rem;
            border-radius: 12px;
            margin: 1.5rem 0;
        }

        .footer {
            background: #1e293b;
            color: white;
            padding: 2rem;
            text-align: center;
            margin-top: 2rem;
        }

        .badge {
            display: inline-block;
            background: #e0f2fe;
            color: #0369a1;
            padding: 0.2rem 0.8rem;
            border-radius: 100px;
            font-size: 0.8rem;
            font-weight: 600;
            margin-left: 0.5rem;
        }

        @media (max-width: 768px) {
            .header h1 {
                font-size: 2rem;
            }
            .nav a {
                width: 100%;
                text-align: center;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>👜 М.Сумки</h1>
            <div class="subtitle">Информационная система для учёта и анализа качества услуг</div>
            <div class="subtitle" style="font-size: 1rem; margin-top: 0.5rem;">ИП Кубарев · Розничная продажа сумок и аксессуаров</div>
            <div class="version">Версия 2.0.0 · Мобильное приложение</div>
        </div>

        <div class="nav">
            <a href="#features">✨ Возможности</a>
            <a href="#tech">🛠 Технологии</a>
            <a href="#structure">📁 Структура</a>
            <a href="#setup">🚀 Сборка</a>
            <a href="#guide">📘 Руководство</a>
            <a href="#database">🗄 База данных</a>
        </div>

        <div class="content">
            <section id="features" class="section">
                <h2 class="section-title"><span>✨</span> Основные возможности</h2>
                <div class="features-grid">
                    <div class="feature-card">
                        <div class="feature-icon">👤</div>
                        <h3>Личный профиль</h3>
                        <p>Регистрация и управление персональными данными пользователя</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">📦</div>
                        <h3>Каталог товаров</h3>
                        <p>Просмотр категорий и товаров (сумки, аксессуары)</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">⭐</div>
                        <h3>Отзывы</h3>
                        <p>Просмотр отзывов о товарах по категориям</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">💳</div>
                        <h3>Карта покупателя</h3>
                        <p>Персональная карта со штрих-кодом для бонусов и скидок</p>
                    </div>
                </div>
            </section>

            <section id="tech" class="section">
                <h2 class="section-title"><span>🛠</span> Технологии</h2>
                <div class="tech-stack">
                    <span class="tech-badge">Kotlin 1.9.20</span>
                    <span class="tech-badge">Android 15+</span>
                    <span class="tech-badge">Room 2.6.1</span>
                    <span class="tech-badge">Coroutines 1.7.3</span>
                    <span class="tech-badge">MVVM</span>
                    <span class="tech-badge">LiveData</span>
                    <span class="tech-badge">ViewPager2</span>
                    <span class="tech-badge">Material Design 3</span>
                </div>

                <table class="table">
                    <tr>
                        <th>Компонент</th>
                        <th>Назначение</th>
                    </tr>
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
                </table>
            </section>

            <section id="structure" class="section">
                <h2 class="section-title"><span>📁</span> Структура проекта</h2>
                <pre style="background: #1e293b; color: #e2e8f0; padding: 1.5rem; border-radius: 16px; overflow-x: auto;">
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
│   └── 📂 res                  # Ресурсы
└── README.md</pre>
            </section>

            <section id="setup" class="section">
                <h2 class="section-title"><span>🚀</span> Сборка и запуск</h2>
                <ol class="step-list">
                    <li>Клонируйте репозиторий или откройте проект в <strong>Android Studio</strong></li>
                    <li>Убедитесь, что используется <strong>Android Gradle Plugin 8.2.0</strong> и <strong>Gradle 8.4</strong></li>
                    <li>Выполните синхронизацию: <code>File → Sync Project with Gradle Files</code></li>
                    <li>Запустите приложение на эмуляторе или реальном устройстве (Android 6.0+)</li>
                </ol>
                <div class="note">
                    💡 <strong>Совет:</strong> База данных создаётся автоматически при первом запуске. Для перехода на удалённый SQL Server потребуется адаптация DAO-слоя.
                </div>
            </section>

            <section id="guide" class="section">
                <h2 class="section-title"><span>📘</span> Руководство пользователя</h2>
                
                <div class="guide-section">
                    <h3>📝 Регистрация</h3>
                    <ol class="step-list">
                        <li>На экране входа нажмите <strong>«Зарегистрироваться»</strong></li>
                        <li>Заполните поля: Email, Пароль (≥6 символов), Подтверждение, ФИО, Телефон (11 цифр), Дата рождения</li>
                        <li>Нажмите <strong>«Зарегистрироваться»</strong></li>
                        <li>После успешной регистрации — автоматический переход на экран входа</li>
                    </ol>
                </div>

                <div class="guide-section">
                    <h3>🔐 Вход в систему</h3>
                    <ol class="step-list">
                        <li>Введите Email и пароль</li>
                        <li>Нажмите <strong>«Войти»</strong></li>
                        <li>При успешном входе открывается главный экран (Каталог)</li>
                    </ol>
                    <div class="note">
                        ⚠️ При ошибке поля подсвечиваются красным. Проверьте правильность ввода.
                    </div>
                </div>

                <div class="guide-section">
                    <h3>🏠 Главный экран (Каталог)</h3>
                    <ul class="step-list">
                        <li><strong>Кнопка «Личный кабинет»</strong> — переход в профиль</li>
                        <li><strong>Категории товаров</strong> — нажмите для просмотра отзывов</li>
                    </ul>
                </div>

                <div class="guide-section">
                    <h3>👤 Личный кабинет</h3>
                    <ul class="step-list">
                        <li><strong>Приветствие:</strong> «Добро пожаловать, [Имя]!»</li>
                        <li><strong>Отображается:</strong> ФИО, дата рождения, телефон, email</li>
                        <li><strong>Кнопка «Карта покупателя»</strong> — переход к карте</li>
                        <li><strong>Кнопка «Назад в каталог»</strong> — возврат</li>
                    </ul>
                </div>

                <div class="guide-section">
                    <h3>💳 Карта покупателя</h3>
                    <ul class="step-list">
                        <li>Открывается кнопкой <strong>«Перейти к карте»</strong> в профиле</li>
                        <li>Содержит: имя владельца, штрих-код, информацию о карте</li>
                        <li><strong>Использование:</strong> покажите штрих-код кассиру или назовите номер карты</li>
                        <li><strong>Возврат:</strong> кнопка «Вернуться в личный кабинет»</li>
                    </ul>
                </div>

                <div class="guide-section">
                    <h3>⭐ Отзывы</h3>
                    <ol class="step-list">
                        <li>На главном экране выберите категорию товаров</li>
                        <li>Откроется экран с отзывами</li>
                        <li>Возврат: кнопка <strong>«Вернуться в каталог»</strong></li>
                    </ol>
                </div>
            </section>

            <section id="database" class="section">
                <h2 class="section-title"><span>🗄</span> База данных</h2>
                <p>Приложение использует <strong>Room</strong> для локального хранения. Схема совместима с SQL Server.</p>
                
                <table class="table">
                    <tr>
                        <th>Таблица</th>
                        <th>Описание</th>
                    </tr>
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
                </table>

                <div class="note">
                    ⚠️ <strong>Важно:</strong> Структура спроектирована с учётом возможной миграции на удалённый SQL Server.
                </div>
            </section>

            <section class="section">
                <h2 class="section-title"><span>📄</span> О проекте</h2>
                <p style="background: #f1f5f9; padding: 1.5rem; border-radius: 16px;">
                    <strong>М.Сумки</strong> — мобильная версия информационной системы, разработанной в рамках курсового проекта 
                    <strong>Тропкина Ильи Борисовича</strong> (группа 4-09ПС-3, Тверской промышленно-экономический колледж, 2025).<br><br>
                    Оригинальный проект <strong>«ИП Кубарев»</strong> был реализован на C#/WPF с СУБД Microsoft SQL Server и предназначался 
                    для автоматизации учёта качества услуг в розничной торговле сумками и аксессуарами. Данное мобильное приложение 
                    адаптирует ключевые функции для платформы Android, сохраняя ролевую модель, структуру данных и основные бизнес-процессы.
                </p>
            </section>
        </div>

        <div class="footer">
            <p>© 2026 М.Сумки | ИП Кубарев</p>
            <p style="margin-top: 1rem; font-size: 0.9rem; opacity: 0.8;">
                Версия 2.0.0 · Мобильное приложение<br>
                Основано на курсовом проекте Тропкина И.Б. (группа 4-09ПС-3)
            </p>
        </div>
    </div>
</body>
</html>
