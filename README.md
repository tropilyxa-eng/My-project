<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>README | Meeting Planner</title>
    <style>
        body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif; line-height: 1.6; max-width: 900px; margin: 0 auto; padding: 20px; color: #24292e; }
        h1, h2, h3 { border-bottom: 1px solid #eaecef; padding-bottom: 0.3em; }
        code { background: #f6f8fa; padding: 0.2em 0.4em; border-radius: 3px; font-size: 85%; }
        pre { background: #f6f8fa; padding: 16px; border-radius: 6px; overflow: auto; }
        blockquote { color: #6a737d; border-left: 0.25em solid #dfe2e5; padding-left: 1em; margin-left: 0; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #dfe2e5; padding: 6px 13px; }
    </style>
</head>
<body>

<h1 align="center">📅 Meeting Planner</h1>

<p align="center">
  <b>Планирование встреч и управление задачами</b><br>
  <i>Мобильное приложение для организации совещаний</i>
</p>

<p align="center">
  <a href="#-основные-возможности">Возможности</a> •
  <a href="#-технологии">Технологии</a> •
  <a href="#-структура-проекта">Структура</a> •
  <a href="#-сборка-и-запуск">Сборка</a> •
  <a href="#-как-пользоваться">Как пользоваться</a> •
  <a href="#-связь-с-проектом-ип-кубарев">Связь с ИП Кубарев</a>
</p>

<hr>

<h2>📘 О проекте</h2>
<p>
Приложение <strong>Meeting Planner</strong> предназначено для автоматизации создания и управления встречами. 
Позволяет формировать повестку, назначать участников, настраивать напоминания и контролировать выполнение задач.
</p>
<p>
Проект развивает подходы, заложенные в курсовой работе <strong>«ИП Кубарев»</strong> (учёт качества услуг в розничной торговле), 
адаптируя их для мобильной платформы Android.
</p>

<hr>

<h2>✨ Основные возможности</h2>
<ul>
  <li>✅ <strong>Создание встречи</strong> – тема, описание, дата и время</li>
  <li>✅ <strong>Управление участниками</strong> – добавление/удаление участников</li>
  <li>✅ <strong>Повестка дня</strong> – пункты с ответственным и временем</li>
  <li>✅ <strong>Оповещения</strong> – настройка напоминаний (Email, Teams, Slack)</li>
  <li>✅ <strong>Ролевая модель</strong> – администратор / обычный пользователь</li>
  <li>✅ <strong>Локальное хранение</strong> – Room (SQLite), совместимость с SQL Server</li>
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
  <tr><td>RecyclerView</td><td>Отображение списков</td></tr>
  <tr><td>Room + Coroutines</td><td>Локальная база данных и асинхронность</td></tr>
</table>

<hr>

<h2>📁 Структура проекта</h2>
<pre>
📦 MeetingPlanner
├── 📂 app
│   ├── 📂 src/main/java/com/example/meetingplanner
│   │   ├── 📂 data            # Room: БД, DAO, Entity
│   │   ├── 📂 ui
│   │   │   ├── 📂 auth        # Экран входа, профиль
│   │   │   ├── 📂 admin       # Панель администратора
│   │   │   ├── 📂 meeting     # Создание встречи
│   │   │   └── 📂 adapters    # Адаптеры для списков
│   │   ├── 📂 viewmodel       # ViewModel
│   │   └── 📂 utils           # Вспомогательные классы
│   └── 📂 res                 # Ресурсы
└── README.md                  # Этот файл
</pre>

<hr>

<h2>🚀 Сборка и запуск</h2>
<ol>
  <li>Клонируйте репозиторий или откройте проект в <strong>Android Studio</strong>.</li>
  <li>Убедитесь, что используется <strong>Android Gradle Plugin 8.2.0</strong> и <strong>Gradle 8.4</strong>.</li>
  <li>Выполните синхронизацию: <code>File → Sync Project with Gradle Files</code>.</li>
  <li>Запустите приложение на эмуляторе или устройстве (Android 6.0+).</li>
</ol>

<blockquote>💡 Для переключения на удалённый SQL Server замените реализацию DAO на сетевые вызовы.</blockquote>

<hr>

<h2>📘 Как пользоваться приложением</h2>

<h3>🚪 Экран входа</h3>
<ul>
  <li>Введите логин и пароль (учётные данные создаются при первом запуске).</li>
  <li>Доступно переключение светлой/тёмной темы.</li>
</ul>

<h3>👤 Личный кабинет (пользователь)</h3>
<ul>
  <li>Просмотр контактной информации.</li>
  <li>Статистика участия во встречах.</li>
</ul>

<h3>🖥 Панель администратора</h3>
<ul>
  <li>Кнопка создания новой встречи.</li>
  <li>Фильтры встреч: сегодня, предстоящие, все.</li>
  <li>Управление задачами.</li>
</ul>

<h3>📝 Создание встречи</h3>
<p>Процесс разделён на вкладки:</p>

<h4>🔹 Основное</h4>
<ul>
  <li>Тема и описание встречи.</li>
  <li>Выбор даты и времени начала/окончания.</li>
</ul>

<h4>🔹 Участники</h4>
<ul>
  <li>Поиск и добавление участников.</li>
  <li>Просмотр и удаление из списка.</li>
</ul>

<h4>🔹 Повестка</h4>
<ul>
  <li>Добавление пунктов: название, ответственный, время.</li>
  <li>Редактирование и удаление пунктов.</li>
</ul>

<h4>🔹 Оповещение</h4>
<ul>
  <li>Включение напоминаний с выбором времени.</li>
  <li>Выбор способов уведомления (Email, Teams, Slack).</li>
  <li>Дополнительные опции:
    <ul>
      <li>Автогенерация протокола</li>
      <li>Автосоздание задач</li>
      <li>Интеграция с Jira</li>
    </ul>
  </li>
</ul>

<p>После заполнения нажмите <strong>«Создать встречу»</strong> – данные сохранятся в локальную БД.</p>

<hr>

<h2>🗄 База данных</h2>
<p>Используется <strong>Room</strong> со структурой, совместимой с SQL Server.</p>

<table>
  <tr><th>Таблица</th><th>Описание</th></tr>
  <tr><td><code>users</code></td><td>Пользователи и роли</td></tr>
  <tr><td><code>meetings</code></td><td>Встречи</td></tr>
  <tr><td><code>participants</code></td><td>Участники встреч</td></tr>
  <tr><td><code>agenda_items</code></td><td>Пункты повестки</td></tr>
  <tr><td><code>meeting_settings</code></td><td>Настройки оповещений</td></tr>
</table>

<hr>

<h2>🔗 Связь с проектом «ИП Кубарев»</h2>
<p>
Данное приложение развивает концепции, реализованные в курсовом проекте 
<strong>«ИП Кубарев»</strong> (Тропкин И.Б., группа 4-09ПС-3, Тверской промышленно-экономический колледж, 2025).
</p>

<p><strong>Общие решения:</strong></p>
<ul>
  <li><strong>Ролевая модель</strong> — взята из USE-CASE диаграммы (администратор/сотрудник).</li>
  <li><strong>Структура БД</strong> — основана на ER-диаграмме исходного проекта.</li>
  <li><strong>Логика навигации</strong> — опирается на User Flow диаграмму.</li>
  <li><strong>Принципы работы с данными</strong> — сохранены при переходе с C#/SQL Server на Kotlin/Room.</li>
</ul>

<p>
Исходный проект был посвящён автоматизации учёта качества услуг в розничной торговле (сумки и аксессуары).
</p>

<hr>

<h2>🧪 Планы развития</h2>
<ul>
  <li>[ ] Подключение реальных данных из БД для списков встреч</li>
  <li>[ ] График активности пользователя</li>
  <li>[ ] Синхронизация с удалённым сервером</li>
  <li>[ ] Редактирование и удаление встреч</li>
  <li>[ ] Push-уведомления</li>
  <li>[ ] Экспорт повестки в PDF</li>
</ul>

<hr>

<h2>📄 Лицензия</h2>
<p>Проект предназначен для образовательных целей. © 2026</p>

<hr>

<p align="center">
  <sub>Версия 1.0 | 2026<br>
  Основано на курсовом проекте <strong>«ИП Кубарев»</strong> (Тропкин И.Б., Тверской промышленно-экономический колледж, 2025)</sub>
</p>

</body>
</html>
