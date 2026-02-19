<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>README | Meeting Planner (КСК ИТ)</title>
    <style>
        /* Лёгкие стили для лучшей читаемости, но в README.md на GitHub они не обязательны */
        body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif; line-height: 1.6; max-width: 900px; margin: 0 auto; padding: 20px; color: #24292e; }
        h1, h2, h3 { border-bottom: 1px solid #eaecef; padding-bottom: 0.3em; }
        img { max-width: 100%; }
        code { background: #f6f8fa; padding: 0.2em 0.4em; border-radius: 3px; font-size: 85%; }
        pre code { background: none; padding: 0; }
        pre { background: #f6f8fa; padding: 16px; border-radius: 6px; overflow: auto; }
        blockquote { color: #6a737d; border-left: 0.25em solid #dfe2e5; padding-left: 1em; margin-left: 0; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #dfe2e5; padding: 6px 13px; }
    </style>
</head>
<body>

<h1 align="center">📅 Meeting Planner (Планерка КСК ИТ)</h1>

<p align="center">
  <b>Эффективное планирование встреч и управление задачами</b><br>
  <i>Android-приложение для корпоративного использования</i>
</p>

<p align="center">
  <a href="#-основные-возможности">Возможности</a> •
  <a href="#-технологии">Технологии</a> •
  <a href="#-структура-проекта">Структура</a> •
  <a href="#-сборка-и-запуск">Сборка</a> •
  <a href="#-тестовые-учётные-данные">Тестовые данные</a> •
  <a href="#-как-пользоваться">Как пользоваться</a> •
  <a href="#-связь-с-проектом-ип-кубарев">Связь с проектами</a>
</p>

<hr>

<h2>📘 О проекте</h2>
<p>
Приложение <strong>«Meeting Planner»</strong> разработано для внутреннего использования в <strong>КСК ИТ</strong>. Оно позволяет автоматизировать процесс создания и управления встречами (планёрками), назначения ответственных, контроля повестки дня и настройки оповещений. Проект реализован в рамках изучения мобильной разработки на платформе Android и является логическим продолжением опыта, полученного при создании десктоп-решения <strong>«ИП Кубарев»</strong> (учёт качества услуг в розничной торговле).
</p>
<p>
<em>Подробнее о десктоп-версии для розничной торговли см. в разделе <a href="#-связь-с-проектом-ип-кубарев">Связь с проектом «ИП Кубарев»</a>.</em>
</p>

<hr>

<h2>✨ Основные возможности</h2>
<ul>
  <li>✅ <strong>Создание встречи</strong> – тема, описание, дата и время.</li>
  <li>✅ <strong>Управление участниками</strong> – добавление/удаление участников из списка сотрудников.</li>
  <li>✅ <strong>Повестка дня</strong> – формирование пунктов с указанием ответственного и времени.</li>
  <li>✅ <strong>Оповещения</strong> – настройка напоминаний (Email, Teams, Slack) с выбором времени.</li>
  <li>✅ <strong>Ролевая модель</strong> – разделение прав: администратор / обычный пользователь.</li>
  <li>✅ <strong>Локальное хранение</strong> – Room (SQLite) со структурой, совместимой с SQL Server.</li>
  <li>✅ <strong>Адаптивный интерфейс</strong> – Material Design, поддержка светлой/тёмной темы.</li>
</ul>

<hr>

<h2>🛠 Технологии</h2>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-1.9.20-purple?style=for-the-badge&logo=kotlin" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Android-15%2B-green?style=for-the-badge&logo=android" alt="Android"/>
  <img src="https://img.shields.io/badge/Room-2.6.1-blue?style=for-the-badge&logo=sqlite" alt="Room"/>
  <img src="https://img.shields.io/badge/Coroutines-1.7.3-orange?style=for-the-badge&logo=kotlin" alt="Coroutines"/>
  <img src="https://img.shields.io/badge/Material%20Design-3.0-ff69b4?style=for-the-badge&logo=materialdesign" alt="Material"/>
</p>

<table>
  <tr><th>Компонент</th><th>Назначение</th></tr>
  <tr><td>Kotlin</td><td>Основной язык разработки</td></tr>
  <tr><td>MVVM + ViewModel</td><td>Архитектура, разделение логики и UI</td></tr>
  <tr><td>LiveData</td><td>Реактивное обновление данных</td></tr>
  <tr><td>ViewPager2 + TabLayout</td><td>Многостраничный интерфейс создания встреч</td></tr>
  <tr><td>RecyclerView</td><td>Отображение списков участников и повестки</td></tr>
  <tr><td>Room + Coroutines</td><td>Локальная база данных и асинхронность</td></tr>
</table>

<hr>

<h2>📁 Структура проекта</h2>
<pre>
📦 MeetingPlanner
├── 📂 app
│   ├── 📂 src/main/java/com/ksk/meetingplanner
│   │   ├── 📂 data            # Room: БД, DAO, Entity
│   │   ├── 📂 ui
│   │   │   ├── 📂 auth        # LoginActivity, ProfileActivity
│   │   │   ├── 📂 admin       # DashboardActivity (панель администратора)
│   │   │   ├── 📂 meeting     # CreateMeetingActivity (создание встречи)
│   │   │   └── 📂 adapters    # RecyclerView адаптеры
│   │   ├── 📂 viewmodel       # ViewModel'и
│   │   └── 📂 utils           # Preferences, DateHelper
│   └── 📂 res                 # layouts, drawables, values
├── 📂 docs                    # Документация (ссылки на курсовой проект ИП Кубарев)
└── README.md                  # Этот файл
</pre>

<hr>

<h2>🚀 Сборка и запуск</h2>
<ol>
  <li><strong>Клонируйте репозиторий</strong> или откройте проект в <strong>Android Studio</strong> (рекомендуется Ladybug | 2024.2.1+).</li>
  <li>Убедитесь, что используется <strong>Android Gradle Plugin 8.2.0</strong> и <strong>Gradle 8.4</strong> (настройки уже в проекте).</li>
  <li>Выполните синхронизацию: <code>File → Sync Project with Gradle Files</code>.</li>
  <li>Запустите приложение на эмуляторе или реальном устройстве (Android 6.0+ / API 23+).</li>
</ol>
<blockquote>💡 <strong>Совет:</strong> Если вы хотите переключиться на удалённый SQL Server, измените реализацию <code>MeetingDao</code> на использование <code>Retrofit</code> или добавьте зависимость <code>mssql-jdbc</code> (для экспериментов).</blockquote>

<hr>

<h2>🔐 Тестовые учётные данные</h2>
<p>При первом запуске база данных автоматически заполняется двумя пользователями (аналогично подходу, использованному в проекте «ИП Кубарев»):</p>

<table>
  <tr><th>👤 Логин</th><th>🔑 Пароль</th><th>👑 Роль</th></tr>
  <tr><td><code>admin</code></td><td><code>admin</code></td><td>admin</td></tr>
  <tr><td><code>ivanov</code></td><td><code>userpass</code></td><td>user</td></tr>
</table>

<p><strong>После входа:</strong></p>
<ul>
  <li><strong>Администратор</strong> → открывается <code>DashboardActivity</code> (панель управления со списком планёрок и задачами).</li>
  <li><strong>Обычный пользователь</strong> → открывается <code>ProfileActivity</code> (личный кабинет со статистикой).</li>
</ul>

<hr>

<h2>📘 Как пользоваться приложением</h2>

<h3>🚪 Экран входа</h3>
<ul>
  <li>Введите логин и пароль (из таблицы выше).</li>
  <li>Переключите <strong>светлую/тёмную тему</strong> – выбор сохраняется в <code>SharedPreferences</code>.</li>
  <li>Нажмите <strong>«Войти»</strong>.</li>
</ul>

<h3>👤 Личный кабинет (обычный пользователь)</h3>
<ul>
  <li><strong>Контактная информация</strong> – логин, email, телефон, дата приёма.</li>
  <li><strong>Статистика</strong> – планёрки, задачи, активность (в текущей версии заполнены тестовыми данными).</li>
  <li><strong>Статистика по планёркам</strong> – запланировано, проведено, отменено, опозданий.</li>
  <li><strong>Активность по дням</strong> – область для будущего графика.</li>
</ul>

<h3>🖥 Панель администратора</h3>
<ul>
  <li>Кнопка <strong>«Создать планёрку»</strong> → переход к <code>CreateMeetingActivity</code>.</li>
  <li>Фильтры планёрок: <strong>Сегодня</strong>, <strong>Предстоящие</strong>, <strong>Все</strong> (заглушки, данные из БД будут добавлены).</li>
  <li>Календарная строка с днями недели.</li>
  <li>Карточка профиля администратора.</li>
  <li>Фильтры задач: <strong>Новые</strong>, <strong>В работе</strong>, <strong>Выполненные</strong>.</li>
</ul>

<h3>📝 Создание встречи</h3>
<p>Переключайтесь между вкладками (<code>ViewPager2</code>):</p>

<h4>🔹 Вкладка <strong>«Основное»</strong></h4>
<ul>
  <li>Тема встречи (обязательно), описание.</li>
  <li>Выбор даты и времени начала/окончания через диалоги (<code>MaterialDatePicker</code>).</li>
</ul>

<h4>🔹 Вкладка <strong>«Участники»</strong></h4>
<ul>
  <li>Поле поиска + кнопка «Добавить».</li>
  <li>Список добавленных участников с возможностью удаления.</li>
  <li>Счётчик участников.</li>
</ul>

<h4>🔹 Вкладка <strong>«Повестка»</strong></h4>
<ul>
  <li>Название пункта*, ответственный, время (мин)*, описание.</li>
  <li>Кнопка «Добавить» – пункт появляется в списке.</li>
  <li>Удаление пунктов.</li>
</ul>

<h4>🔹 Вкладка <strong>«Оповещение»</strong></h4>
<ul>
  <li>Чекбокс «Включить автоматическое напоминание» → появляются:</li>
  <li>Выбор времени напоминания (нажмите на текст).</li>
  <li>Способы уведомления: Email, Microsoft Teams, Slack.</li>
  <li>Чекбоксы для дополнительных опций:
    <ul>
      <li>Автоматическая генерация протокола.</li>
      <li>Автоматическое создание задач.</li>
      <li>Интеграция с Jira (Jiro).</li>
    </ul>
  </li>
</ul>

<p>После заполнения нажмите <strong>«Создать встречу»</strong> – данные сохранятся в локальную базу данных (<code>Room</code>), появится подтверждающее сообщение.</p>

<hr>

<h2>🗄 Работа с базой данных</h2>
<p>Приложение использует <strong>Room</strong> для локального хранения. Схема таблиц спроектирована с учётом возможной миграции на удалённый SQL Server (как в проекте «ИП Кубарев»).</p>

<table>
  <tr><th>Таблица</th><th>Описание</th></tr>
  <tr><td><code>users</code></td><td>Пользователи и их роли (admin/user)</td></tr>
  <tr><td><code>meetings</code></td><td>Встречи (тема, описание, дата, время)</td></tr>
  <tr><td><code>participants</code></td><td>Связь пользователей со встречами</td></tr>
  <tr><td><code>agenda_items</code></td><td>Пункты повестки (название, ответственный, время)</td></tr>
  <tr><td><code>meeting_settings</code></td><td>Настройки оповещения и дополнительные опции</td></tr>
</table>

<blockquote>⚠️ <strong>Важно:</strong> Для работы с удалённой базой требуется настроить подключение через API и, возможно, заменить DAO-методы на сетевые вызовы (Retrofit).</blockquote>

<hr>

<h2>🔗 Связь с проектом «ИП Кубарев»</h2>
<p>
Данное мобильное приложение развивает подходы к автоматизации, заложенные в <strong>курсовом проекте Тропкина И.Б. (группа 4-09ПС-3)</strong> — информационной системе «ИП Кубарев» для розничной торговли сумками и аксессуарами. 
</p>

<p><strong>Общие черты и заимствованные решения:</strong></p>
<ul>
  <li><strong>Ролевая модель</strong> (администратор/сотрудник → admin/user) — взята из <em>USE-CASE диаграммы (Рисунок 2)</em> курсового проекта.</li>
  <li><strong>Проектирование БД</strong> — ER-диаграмма и реляционная модель (Рисунки 7, 8) послужили основой для таблиц <code>users</code>, <code>meetings</code>, <code>participants</code>.</li>
  <li><strong>User Flow</strong> — диаграмма (Рисунок 9) повлияла на навигацию в <code>CreateMeetingActivity</code>.</li>
  <li><strong>Технологический стек</strong> — C#/WPF и SQL Server заменены на Kotlin/Room, но логика работы с данными сохранена.</li>
</ul>

<p>
<em>Подробнее о десктоп-версии можно узнать в файле <a href="./docs/Тропкин_4-09ПС-3_Курсовой_проект.docx">Тропкин_4-09ПС-3_Курсовой_проект.docx</a> (копия исходного документа).</em>
</p>

<hr>

<h2>🧪 Планы по развитию</h2>
<ul>
  <li>[ ] Отображение реальных списков планёрок и задач из базы данных (сейчас статические данные).</li>
  <li>[ ] График активности в личном кабинете (на основе данных из БД).</li>
  <li>[ ] Интеграция с удалённым API для синхронизации с SQL Server.</li>
  <li>[ ] Редактирование и удаление встреч.</li>
  <li>[ ] Push-уведомления о предстоящих встречах (Firebase Cloud Messaging).</li>
  <li>[ ] Экспорт повестки в PDF (по аналогии с отчётами в «ИП Кубарев»).</li>
</ul>

<hr>

<h2>🤝 Поддержка</h2>
<p>По всем вопросам обращайтесь к разработчикам КСК ИТ или создавайте <strong>Issue</strong> в репозитории.</p>

<hr>

<h2>📄 Лицензия</h2>
<p>Проект является внутренней разработкой <strong>КСК ИТ</strong> и предназначен для служебного использования. © 2026</p>

<hr>

<p align="center">
  <sub>Сделано с ❤️ в КСК ИТ | <strong>Версия 1.0</strong> | 2026</sub><br>
  <sub>Основано на курсовом проекте <strong>«ИП Кубарев»</strong> (Тропкин И.Б., группа 4-09ПС-3, Тверской промышленно-экономический колледж, 2025)</sub>
</p>

</body>
</html>
