<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>М.Сумки — мобильное приложение</title>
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

        /* Header */
        .header {
            background: linear-gradient(135deg, #8B5CF6 0%, #EC4899 100%);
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

        /* Navigation */
        .nav {
            background: #f1f5f9;
            padding: 1rem 2rem;
            display: flex;
            flex-wrap: wrap;
            gap: 0.75rem;
            border-bottom: 1px solid #e2e8f0;
        }

        .nav a {
            background: white;
            padding: 0.5rem 1.2rem;
            border-radius: 100px;
            font-size: 0.95rem;
            font-weight: 500;
            color: #8B5CF6;
            text-decoration: none;
            border: 1px solid #cbd5e1;
            transition: all 0.2s;
            box-shadow: 0 2px 4px rgba(0,0,0,0.02);
        }

        .nav a:hover {
            background: #8B5CF6;
            color: white;
            border-color: #8B5CF6;
            transform: translateY(-2px);
            box-shadow: 0 10px 20px -10px #8B5CF6;
        }

        /* Content */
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
            background: #8B5CF6;
            color: white;
            width: 36px;
            height: 36px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border-radius: 12px;
            font-size: 1.2rem;
            font-weight: 600;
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
            box-shadow: 0 20px 30px -15px rgba(139, 92, 246, 0.2);
            border-color: #8B5CF6;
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
            color: #8B5CF6;
        }

        .tech-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1rem;
            margin: 1.5rem 0;
        }

        .tech-item {
            background: #f8fafc;
            padding: 1rem;
            border-radius: 16px;
            display: flex;
            align-items: center;
            gap: 0.75rem;
            border: 1px solid #e2e8f0;
        }

        .tech-badge {
            background: #8B5CF6;
            color: white;
            padding: 0.25rem 0.75rem;
            border-radius: 100px;
            font-size: 0.75rem;
            font-weight: 600;
            margin-left: auto;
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
            content: "●";
            color: #8B5CF6;
            font-weight: bold;
            position: absolute;
            left: 0;
            font-size: 1.2rem;
        }

        .tab-section {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1.5rem;
            margin: 1.5rem 0;
        }

        .tab-card {
            background: #f8fafc;
            border-radius: 16px;
            padding: 1.5rem;
            border: 1px solid #e2e8f0;
        }

        .tab-card h4 {
            color: #8B5CF6;
            margin-bottom: 1rem;
            font-size: 1.1rem;
        }

        .badge {
            display: inline-block;
            background: #e0f2fe;
            color: #0369a1;
            padding: 0.2rem 0.8rem;
            border-radius: 100px;
            font-size: 0.8rem;
            font-weight: 600;
            margin-right: 0.5rem;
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
        <!-- Header -->
        <div class="header">
            <h1>👜 М.Сумки</h1>
            <div class="subtitle">Ваш персональный помощник в мире сумок и аксессуаров</div>
            <div class="version">Версия 1.0.0</div>
        </div>

        <!-- Navigation -->
        <div class="nav">
            <a href="#features">Возможности</a>
            <a href="#tech">Технологии</a>
            <a href="#structure">Структура</a>
            <a href="#setup">Сборка</a>
            <a href="#guide">Руководство</a>
            <a href="#database">База данных</a>
        </div>

        <!-- Content -->
        <div class="content">
            <!-- Features -->
            <section id="features" class="section">
                <h2 class="section-title"><span>✨</span> Основные возможности</h2>
                <div class="features-grid">
                    <div class="feature-card">
                        <div class="feature-icon">👤</div>
                        <h3>Личный профиль</h3>
                        <p>Создание и управление персональным аккаунтом с полной информацией о пользователе</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">📦</div>
                        <h3>Каталог товаров</h3>
                        <p>Просмотр категорий и товаров с детальной информацией</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">⭐</div>
                        <h3>Отзывы</h3>
                        <p>Просмотр отзывов о товарах по категориям</p>
                    </div>
                    <div class="feature-card">
                        <div class="feature-icon">💳</div>
                        <h3>Карта покупателя</h3>
                        <p>Персональная карта со штрих-кодом для получения бонусов и скидок</p>
                    </div>
                </div>
            </section>

            <!-- Technologies -->
            <section id="tech" class="section">
                <h2 class="section-title"><span>🛠</span> Технологии</h2>
                <div class="tech-grid">
                    <div class="tech-item">
                        <span>📱</span>
                        <strong>Kotlin</strong>
                        <span class="tech-badge">Основной язык</span>
                    </div>
                    <div class="tech-item">
                        <span>🏗️</span>
                        <strong>MVVM</strong>
                        <span class="tech-badge">Архитектура</span>
                    </div>
                    <div class="tech-item">
                        <span>📊</span>
                        <strong>LiveData</strong>
                        <span class="tech-badge">Реактивность</span>
                    </div>
                    <div class="tech-item">
                        <span>🗄️</span>
                        <strong>Room</strong>
                        <span class="tech-badge">База данных</span>
                    </div>
                    <div class="tech-item">
                        <span>🔄</span>
                        <strong>Coroutines</strong>
                        <span class="tech-badge">Асинхронность</span>
                    </div>
                    <div class="tech-item">
                        <span>🎨</span>
                        <strong>Material Design</strong>
                        <span class="tech-badge">UI/UX</span>
                    </div>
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
                        <td>Архитектурный паттерн для разделения логики и UI</td>
                    </tr>
                    <tr>
                        <td><strong>LiveData</strong></td>
                        <td>Реактивное обновление данных в интерфейсе</td>
                    </tr>
                    <tr>
                        <td><strong>ViewPager2 + TabLayout</strong></td>
                        <td>Многостраничная навигация в интерфейсе</td>
                    </tr>
                    <tr>
                        <td><strong>RecyclerView</strong></td>
                        <td>Эффективное отображение списков</td>
                    </tr>
                    <tr>
                        <td><strong>Room + Coroutines</strong></td>
                        <td>Локальная база данных и асинхронная работа</td>
                    </tr>
                </table>
            </section>

            <!-- Structure -->
            <section id="structure" class="section">
                <h2 class="section-title"><span>📁</span> Структура проекта</h2>
                <pre style="background: #1e293b; color: #e2e8f0; padding: 1.5rem; border-radius: 16px; overflow-x: auto;">
📦 M.Sumki
├── 📂 app
│   ├── 📂 src/main/java/com/msumki
│   │   ├── 📂 data            # Room: БД, DAO, Entity
│   │   ├── 📂 ui
│   │   │   ├── 📂 auth        # Регистрация и вход
│   │   │   ├── 📂 catalog     # Каталог товаров
│   │   │   ├── 📂 profile     # Личный кабинет
│   │   │   ├── 📂 card        # Карта покупателя
│   │   │   └── 📂 reviews     # Отзывы
│   │   ├── 📂 viewmodel       # ViewModel компоненты
│   │   └── 📂 utils           # Вспомогательные классы
│   └── 📂 res                 # Ресурсы (макеты, изображения)
└── README.md</pre>
            </section>

            <!-- Setup -->
            <section id="setup" class="section">
                <h2 class="section-title"><span>🚀</span> Сборка и запуск</h2>
                <ol class="step-list">
                    <li>Клонируйте репозиторий или откройте проект в <strong>Android Studio</strong></li>
                    <li>Убедитесь, что используется <strong>Android Gradle Plugin 8.2.0</strong> и <strong>Gradle 8.4</strong></li>
                    <li>Выполните синхронизацию: <code>File → Sync Project with Gradle Files</code></li>
                    <li>Запустите приложение на эмуляторе или реальном устройстве (Android 6.0+)</li>
                </ol>
                <div class="note">
                    💡 <strong>Совет:</strong> При необходимости можно адаптировать приложение для работы с удалённым SQL Server, изменив реализацию DAO-слоя.
                </div>
            </section>

            <!-- User Guide -->
            <section id="guide" class="section">
                <h2 class="section-title"><span>📘</span> Руководство пользователя</h2>
                
                <h3 style="margin: 1.5rem 0 1rem;">📝 Регистрация в приложении</h3>
                <ol class="step-list">
                    <li>На экране входа нажмите кнопку <strong>«Зарегистрироваться»</strong></li>
                    <li>Заполните все поля формы:
                        <ul style="margin-top: 0.5rem; margin-left: 1.5rem;">
                            <li><strong>Email</strong> — ваша электронная почта</li>
                            <li><strong>Пароль</strong> — не менее 6 символов</li>
                            <li><strong>Подтверждение пароля</strong> — повторите пароль</li>
                            <li><strong>ФИО</strong> — фамилия, имя, отчество</li>
                            <li><strong>Телефон</strong> — 11 цифр</li>
                            <li><strong>Дата рождения</strong> — в формате ДД.ММ.ГГГГ</li>
                        </ul>
                    </li>
                    <li>Нажмите <strong>«Зарегистрироваться»</strong></li>
                    <li>После успешной регистрации вы будете перенаправлены на экран входа</li>
                </ol>

                <h3 style="margin: 2rem 0 1rem;">🔐 Вход в систему</h3>
                <ol class="step-list">
                    <li>Введите <strong>Email</strong> и <strong>Пароль</strong></li>
                    <li>Нажмите кнопку <strong>«Войти»</strong></li>
                    <li>При успешном входе вы попадете на главный экран (Каталог)</li>
                </ol>
                <div class="note">
                    ⚠️ Если не получается войти: проверьте правильность ввода данных. Поля с ошибкой подсветятся красным.
                </div>

                <h3 style="margin: 2rem 0 1rem;">🏠 Главный экран (Каталог)</h3>
                <ul class="step-list">
                    <li><strong>Кнопка «Личный кабинет»</strong> — переход в профиль</li>
                    <li><strong>Категории товаров</strong> — нажмите на категорию для перехода к отзывам</li>
                </ul>

                <h3 style="margin: 2rem 0 1rem;">👤 Личный кабинет</h3>
                <p>В профиле отображается:</p>
                <ul class="step-list">
                    <li><strong>Приветствие</strong> — «Добро пожаловать, [Имя]!»</li>
                    <li><strong>ФИО, дата рождения, телефон, email</strong></li>
                    <li><strong>Кнопка «Карта покупателя»</strong> — переход к карте</li>
                    <li><strong>Кнопка «Назад в каталог»</strong> — возврат</li>
                </ul>

                <h3 style="margin: 2rem 0 1rem;">💳 Карта покупателя</h3>
                <ul class="step-list">
                    <li>Открывается кнопкой <strong>«Перейти к карте»</strong> в личном кабинете</li>
                    <li>Содержит: имя владельца, штрих-код, информацию о карте</li>
                    <li>Использование: покажите штрих-код кассиру или назовите номер карты</li>
                    <li>Возврат: кнопка <strong>«Вернуться в личный кабинет»</strong></li>
                </ul>

                <h3 style="margin: 2rem 0 1rem;">⭐ Отзывы</h3>
                <ol class="step-list">
                    <li>На главном экране выберите категорию товаров</li>
                    <li>Нажмите на неё — откроется экран с отзывами</li>
                    <li>Возврат: кнопка <strong>«Вернуться в каталог»</strong></li>
                </ol>
            </section>

            <!-- Database -->
            <section id="database" class="section">
                <h2 class="section-title"><span>🗄</span> База данных</h2>
                <p>Приложение использует <strong>Room</strong> для локального хранения. Схема таблиц:</p>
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
                        <td>Товары и услуги</td>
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
        </div>

        <!-- Footer -->
        <div class="footer">
            <p>© 2026 М.Сумки. Все права защищены.</p>
            <p style="margin-top: 1rem; font-size: 0.85rem; opacity: 0.7;">
                Версия документа: 1.0 | Основано на курсовом проекте Тропкина И.Б. (группа 4-09ПС-3)
            </p>
        </div>
    </div>
</body>
</html>
