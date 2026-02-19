<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Руководство пользователя | М.Сумки</title>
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
            background: linear-gradient(135deg, #6366f1 0%, #8b5cf6 100%);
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

        /* TOC */
        .toc {
            background: #f1f5f9;
            padding: 2rem;
            border-bottom: 1px solid #e2e8f0;
        }

        .toc h2 {
            font-size: 1.3rem;
            margin-bottom: 1rem;
            color: #334155;
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        .toc-grid {
            display: flex;
            flex-wrap: wrap;
            gap: 0.75rem;
        }

        .toc-item {
            background: white;
            padding: 0.5rem 1.2rem;
            border-radius: 100px;
            font-size: 0.95rem;
            font-weight: 500;
            color: #4f46e5;
            text-decoration: none;
            border: 1px solid #cbd5e1;
            transition: all 0.2s;
            box-shadow: 0 2px 4px rgba(0,0,0,0.02);
        }

        .toc-item:hover {
            background: #4f46e5;
            color: white;
            border-color: #4f46e5;
            transform: translateY(-2px);
            box-shadow: 0 10px 20px -10px #4f46e5;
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
            background: #4f46e5;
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

        .card-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
            margin: 1.5rem 0;
        }

        .card {
            background: white;
            border: 1px solid #e2e8f0;
            border-radius: 20px;
            overflow: hidden;
            transition: transform 0.2s, box-shadow 0.2s;
        }

        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 20px 30px -15px rgba(79, 70, 229, 0.2);
        }

        .card-image {
            background: #f8fafc;
            padding: 1.5rem;
            text-align: center;
            border-bottom: 1px solid #e2e8f0;
            min-height: 300px;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .card-image img {
            max-width: 100%;
            max-height: 280px;
            object-fit: contain;
            border-radius: 16px;
            box-shadow: 0 10px 20px -5px rgba(0,0,0,0.1);
        }

        .card-content {
            padding: 1.5rem;
        }

        .card-content h3 {
            font-size: 1.3rem;
            margin-bottom: 1rem;
            color: #0f172a;
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        .card-content h3 i {
            color: #4f46e5;
        }

        .step-list {
            list-style: none;
            padding: 0;
        }

        .step-list li {
            padding: 0.5rem 0;
            padding-left: 1.8rem;
            position: relative;
            border-bottom: 1px dashed #e2e8f0;
        }

        .step-list li:last-child {
            border-bottom: none;
        }

        .step-list li::before {
            content: "●";
            color: #4f46e5;
            font-weight: bold;
            position: absolute;
            left: 0;
            font-size: 1.2rem;
        }

        .field-list {
            background: #f8fafc;
            padding: 1.2rem;
            border-radius: 16px;
            margin: 1rem 0;
            border-left: 4px solid #4f46e5;
        }

        .field-list p {
            margin: 0.5rem 0;
            font-size: 0.95rem;
        }

        .field-list strong {
            color: #0f172a;
            min-width: 120px;
            display: inline-block;
        }

        .note {
            background: #fff7ed;
            border-left: 4px solid #f97316;
            padding: 1rem 1.5rem;
            border-radius: 12px;
            margin: 1.5rem 0;
            font-size: 0.95rem;
        }

        .note strong {
            color: #c2410c;
        }

        .button-example {
            display: inline-block;
            background: #4f46e5;
            color: white;
            padding: 0.5rem 1.2rem;
            border-radius: 100px;
            font-size: 0.9rem;
            font-weight: 500;
            margin: 0.25rem 0;
            border: none;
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

        /* Footer */
        .footer {
            background: #1e293b;
            color: white;
            padding: 2rem;
            text-align: center;
            margin-top: 2rem;
        }

        .footer p {
            opacity: 0.9;
            font-size: 0.95rem;
        }

        /* Mobile */
        @media (max-width: 768px) {
            .header h1 {
                font-size: 2rem;
            }
            .card-grid {
                grid-template-columns: 1fr;
            }
            .toc-item {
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
            <div class="subtitle">Руководство пользователя мобильного приложения</div>
            <div class="version">Версия 1.0.0</div>
        </div>

        <!-- TOC -->
        <div class="toc">
            <h2>📋 Содержание</h2>
            <div class="toc-grid">
                <a href="#intro" class="toc-item">Введение</a>
                <a href="#registration" class="toc-item">Регистрация</a>
                <a href="#login" class="toc-item">Вход</a>
                <a href="#catalog" class="toc-item">Каталог</a>
                <a href="#profile" class="toc-item">Личный кабинет</a>
                <a href="#card" class="toc-item">Карта покупателя</a>
                <a href="#reviews" class="toc-item">Отзывы</a>
            </div>
        </div>

        <!-- Content -->
        <div class="content">
            <!-- Intro -->
            <section id="intro" class="section">
                <h2 class="section-title"><span>1</span> Введение</h2>
                <div class="card" style="background: #f0f9ff; border-color: #bae6fd;">
                    <div class="card-content">
                        <p style="font-size: 1.1rem; margin-bottom: 1rem;"><strong>Prototype приложения М.Сумки</strong> — это мобильное приложение для покупателей сумок и аксессуаров.</p>
                        <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 1rem; margin-top: 1.5rem;">
                            <div style="display: flex; align-items: center; gap: 0.8rem; background: white; padding: 1rem; border-radius: 16px;">
                                <div style="background: #4f46e5; color: white; width: 40px; height: 40px; border-radius: 12px; display: flex; align-items: center; justify-content: center;">👤</div>
                                <div><strong>Личный профиль</strong><br><span style="font-size: 0.9rem; color: #64748b;">Создание и настройка</span></div>
                            </div>
                            <div style="display: flex; align-items: center; gap: 0.8rem; background: white; padding: 1rem; border-radius: 16px;">
                                <div style="background: #4f46e5; color: white; width: 40px; height: 40px; border-radius: 12px; display: flex; align-items: center; justify-content: center;">📦</div>
                                <div><strong>Каталог</strong><br><span style="font-size: 0.9rem; color: #64748b;">Просмотр товаров</span></div>
                            </div>
                            <div style="display: flex; align-items: center; gap: 0.8rem; background: white; padding: 1rem; border-radius: 16px;">
                                <div style="background: #4f46e5; color: white; width: 40px; height: 40px; border-radius: 12px; display: flex; align-items: center; justify-content: center;">⭐</div>
                                <div><strong>Отзывы</strong><br><span style="font-size: 0.9rem; color: #64748b;">Просмотр и оценка</span></div>
                            </div>
                            <div style="display: flex; align-items: center; gap: 0.8rem; background: white; padding: 1rem; border-radius: 16px;">
                                <div style="background: #4f46e5; color: white; width: 40px; height: 40px; border-radius: 12px; display: flex; align-items: center; justify-content: center;">💳</div>
                                <div><strong>Карта покупателя</strong><br><span style="font-size: 0.9rem; color: #64748b;">Бонусы и скидки</span></div>
                            </div>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Registration -->
            <section id="registration" class="section">
                <h2 class="section-title"><span>2</span> Регистрация в приложении</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image1.png" alt="Экран регистрации 1" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5TY3JlZW4gUmVnaXN0cmF0aW9uIDE8L3RleHQ+PC9zdmc+'">
                        </div>
                        <div class="card-content">
                            <h3><span class="badge">ШАГ 1</span> Начало регистрации</h3>
                            <ol class="step-list">
                                <li>На экране входа нажмите кнопку <span class="button-example">Зарегистрироваться</span></li>
                            </ol>
                        </div>
                    </div>
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image2.png" alt="Экран регистрации 2" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5TY3JlZW4gUmVnaXN0cmF0aW9uIDI8L3RleHQ+PC9zdmc+'">
                        </div>
                        <div class="card-content">
                            <h3><span class="badge">ШАГ 2</span> Заполнение формы</h3>
                            <div class="field-list">
                                <p><strong>Email</strong> ivan@mail.ru</p>
                                <p><strong>Пароль</strong> не менее 6 символов</p>
                                <p><strong>Подтверждение</strong> повторите пароль</p>
                                <p><strong>ФИО</strong> Иванов Иван Иванович</p>
                                <p><strong>Телефон</strong> 89991234567 (11 цифр)</p>
                                <p><strong>Дата рождения</strong> 15.05.1990</p>
                            </div>
                            <ol class="step-list" start="3">
                                <li>Нажмите <span class="button-example">Зарегистрироваться</span></li>
                                <li>Автоматический переход на экран входа</li>
                            </ol>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Login -->
            <section id="login" class="section">
                <h2 class="section-title"><span>3</span> Вход в систему</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image2.png" alt="Экран входа" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5Mb2dpbiBTY3JlZW48L3RleHQ+PC9zdmc+'">
                        </div>
                        <div class="card-content">
                            <h3>🔐 Авторизация</h3>
                            <ol class="step-list">
                                <li>Введите <strong>Email</strong> (указанный при регистрации)</li>
                                <li>Введите <strong>Пароль</strong></li>
                                <li>Нажмите <span class="button-example">Войти</span></li>
                            </ol>
                            <div class="note">
                                <strong>⚠️ Не получается войти?</strong><br>
                                • Проверьте email и пароль<br>
                                • Убедитесь, что вы зарегистрированы<br>
                                • Ошибочные поля подсвечиваются красным
                            </div>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Catalog -->
            <section id="catalog" class="section">
                <h2 class="section-title"><span>4</span> Главный экран (Каталог)</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image3.png" alt="Главный экран" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5DYXRhbG9nIFNjcmVlbjwvdGV4dD48L3N2Zz4='">
                        </div>
                        <div class="card-content">
                            <h3>🏠 Элементы главного экрана</h3>
                            <ul class="step-list">
                                <li><strong>Кнопка "Личный кабинет"</strong> — переход в профиль</li>
                                <li><strong>Категории товаров</strong> — нажмите для просмотра отзывов</li>
                            </ul>
                            <p style="margin-top: 1rem; padding: 1rem; background: #f1f5f9; border-radius: 12px;">
                                💡 <strong>Совет:</strong> Нажмите на любую категорию, чтобы увидеть отзывы о товарах.
                            </p>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Profile -->
            <section id="profile" class="section">
                <h2 class="section-title"><span>5</span> Личный кабинет</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image4.png" alt="Личный кабинет" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5Qcm9maWxlIFNjcmVlbjwvdGV4dD48L3N2Zz4='">
                        </div>
                        <div class="card-content">
                            <h3>👤 Информация профиля</h3>
                            <div class="field-list">
                                <p><strong>Приветствие</strong> Добро пожаловать, Иван!</p>
                                <p><strong>ФИО</strong> Иванов Иван Иванович</p>
                                <p><strong>Дата рождения</strong> 15.05.1990</p>
                                <p><strong>Телефон</strong> 89991234567</p>
                                <p><strong>Email</strong> ivan@mail.ru</p>
                            </div>
                            <div style="display: flex; gap: 1rem; margin-top: 1.5rem; flex-wrap: wrap;">
                                <span class="button-example">Карта покупателя →</span>
                                <span class="button-example" style="background: #64748b;">← Назад в каталог</span>
                            </div>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Loyalty Card -->
            <section id="card" class="section">
                <h2 class="section-title"><span>6</span> Карта покупателя</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image5.png" alt="Карта покупателя" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5Mb3lhbHR5IENhcmQ8L3RleHQ+PC9zdmc+'">
                        </div>
                        <div class="card-content">
                            <h3>💳 Ваша карта</h3>
                            <p><strong>Как открыть:</strong> В личном кабинете нажмите <span class="button-example">Перейти к карте</span></p>
                            <div class="field-list">
                                <p>✅ Карта с вашим именем</p>
                                <p>✅ Штрих-код для кассы</p>
                                <p>✅ Информация о бонусах</p>
                            </div>
                            <div style="background: #e6f7e6; padding: 1rem; border-radius: 12px; margin-top: 1rem;">
                                <strong>🎯 Как использовать:</strong><br>
                                1. Покажите штрих-код кассиру<br>
                                2. Назовите номер карты<br>
                                3. Получайте бонусы и скидки
                            </div>
                            <p style="margin-top: 1rem;"><span class="button-example" style="background: #475569;">Вернуться в личный кабинет</span></p>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Reviews -->
            <section id="reviews" class="section">
                <h2 class="section-title"><span>7</span> Отзывы</h2>
                <div class="card-grid">
                    <div class="card">
                        <div class="card-image">
                            <img src="media/image6.png" alt="Экран отзывов" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjQwMCIgZmlsbD0iI2UyZThmMCIvPjx0ZXh0IHg9IjUwJSIgeT0iNTAlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTYiIGZpbGw9IiM2NDc0OGIiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGR5PSIuM2VtIj5SZXZpZXdzIFNjcmVlbjwvdGV4dD48L3N2Zz4='">
                        </div>
                        <div class="card-content">
                            <h3>⭐ Просмотр отзывов</h3>
                            <ol class="step-list">
                                <li>На главном экране выберите категорию</li>
                                <li>Нажмите на неё — откроются отзывы</li>
                                <li>Для возврата: кнопка <span class="button-example">Вернуться в каталог</span></li>
                            </ol>
                        </div>
                    </div>
                </div>
            </section>
        </div>

        <!-- Footer -->
        <div class="footer">
            <p>© 2026 М.Сумки. Все права защищены.</p>
            <p style="margin-top: 1rem; font-size: 0.85rem; opacity: 0.7;">Версия документа: 1.0 | Последнее обновление: 19 февраля 2026 г.</p>
        </div>
    </div>
</body>
</html>
