# Мои объекты в ListView

Продолжение задания «Класс модели моего проекта». Рони Рубен, ВИЦО Нахалаль, 5787 учебный год.

В прошлый раз вы создали один объект и экран, который его показывает. Сегодня шаг за шагом научимся показывать много объектов в ListView. В конце вы примените это в своём проекте.

- Коллекция объектов хранит данные.
- Шаблон строки задаёт внешний вид одной записи.
- Адаптер заполняет каждую строку данными.

В Markdown сохранились подписи интерактивных заданий. Ниже их действия разобраны на примерах вручную.

## 1. Где хранить много объектов?

У вас уже есть класс модели. ListView показывает прокручиваемые строки, по одной на объект. Сначала объекты надо где-то хранить. В ArrayList можно добавлять их, даже если заранее неизвестно, сколько их будет.

Попробуйте сами. Коллекция пуста. Нажмите add.

| Операция | Массив | ArrayList |
|---|---|---|
| Размер | Задан при создании | Растёт по мере необходимости |
| Добавить в конец | Встроенного add нет | add(obj) |
| Получить элемент i | arr[i] | get(i) |
| Сколько элементов | arr.length | size() |

```java
ArrayList<Book> books = new ArrayList<>();        // empty collection
books.add(new Book("The Little Prince", "Antoine de Saint-Exupéry", 96, 5, true));
books.add(new Book("The Hobbit", "J.R.R. Tolkien", 310, 4, false));

Book first = books.get(0);     // the object at place 0
int count = books.size();      // 2
```

Разбор. Book описывает одну книгу. Угловые скобки в ArrayList<Book> задают тип элементов. Справа Java выводит этот тип из объявления слева. Сразу после создания size() равен 0. Первый add создаёт запись с индексом 0, второй — с индексом 1. В first попадёт ссылка на «Маленького принца», а count получит 2. Вызов get ничего из списка не удаляет. В конструктор передаются название, автор, страницы, оценка и логическое значение. Смысл последнего поля в исходнике не указан.

### Три частые проблемы

- ArrayList подсвечен красным. Добавьте `import java.util.ArrayList;` или нажмите Alt+Enter.
- Ошибка в `ArrayList<int>`. Коллекции работают с объектами. Используйте класс-обёртку `ArrayList<Integer>`.
- IndexOutOfBoundsException означает, что такой позиции нет. Допустимы индексы от 0 до size() − 1. У пустого списка нет даже позиции 0.

**Домашнее задание.** Создайте коллекцию объектов своего класса вместо Book.

## 2. Что такое адаптер?

В коллекции лежит Book с полями title = "The Hobbit", author = "J.R.R. Tolkien", rating = 4. Это данные. На экране нужна строка с названием **The Hobbit**, автором J.R.R. Tolkien и оценкой ★ 4/5. ListView умеет показывать и прокручивать строки. Откуда ему знать, какое поле Book куда выводить?

Adapter связывает коллекцию с ListView. Он берёт объект и строит из него строку. Когда экран открывается, ListView узнаёт у адаптера количество элементов и запрашивает нужные строки по позициям. Адаптер тоже объект класса. Сначала напишем класс, затем создадим его экземпляр. Перед этим подготовим экран и коллекцию.

## 3. Экран и коллекция

Создадим экран BookListActivity. В XML поместим ListView, а в onCreate создадим коллекцию.

**activity_book_list.xml**

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">

    <ListView
        android:id="@+id/lvBooks"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />

</LinearLayout>
```

**BookListActivity.java**

```java
public class BookListActivity extends AppCompatActivity {

    private ActivityBookListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBookListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book("The Little Prince", "Antoine de Saint-Exupéry", 96, 5, true));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", 310, 4, false));
        books.add(new Book("1984", "George Orwell", 328, 5, true));
        books.add(new Book("Matilda", "Roald Dahl", 240, 4, true));
        books.add(new Book("Holes", "Louis Sachar", 233, 3, false));
    }
}
```

Android вызывает onCreate при создании экрана. super.onCreate выполняет инициализацию родительского класса. View Binding создаёт для activity_book_list.xml класс ActivityBookListBinding. Метод inflate создаёт из XML дерево элементов, getRoot возвращает корневой LinearLayout, setContentView выводит его на экран. Через binding.lvBooks можно обратиться к списку внутри него.

Если запустить сейчас, **экран будет пуст**. Есть пять книг и ListView, но их ещё надо соединить. Для этого в следующих двух шагах подготовим строку и адаптер.

### Две частые проблемы

- Новый экран не открывается при запуске. Он не стартовый. Откройте его с существующего экрана или временно назначьте стартовым.
- Binding не видит lvBooks. Сверьте android:id в XML и выполните Gradle Sync.

**Домашнее задание.** Создайте новый экран с ListView и коллекцией объектов своей модели.

## 4. Шаблон строки

Один XML-файл задаёт вид всех строк. Выберите два-три самых важных свойства. Вот как выглядит пример «Мои книги».

| Название | Автор | Оценка |
|---|---|---|
| The Little Prince | Antoine de Saint-Exupéry | ★ 5/5 |
| The Hobbit | J.R.R. Tolkien | ★ 4/5 |
| 1984 | George Orwell | ★ 5/5 |
| Matilda | Roald Dahl | ★ 4/5 |
| Holes | Louis Sachar | ★ 3/5 |

В демонстрации можно коснуться элемента первой строки и увидеть его в XML. Создайте item_book.xml. Для высоты корня задайте wrap_content, каждому полю дайте идентификатор.

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="16dp">

    <TextView
        android:id="@+id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:textStyle="bold"
        tools:text="The Little Prince" />

    <TextView
        android:id="@+id/tvAuthor"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp"
        tools:text="Antoine de Saint-Exupéry" />

    <TextView
        android:id="@+id/tvRating"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="4dp"
        tools:text="★ 5/5" />

</LinearLayout>
```

В самой разметке три поля расположены одно под другим. tvTitle отвечает за название, tvAuthor за автора, tvRating за оценку. У каждого экземпляра строки свои три элемента с такими именами. tools:text показывает образец в редакторе. Во время работы приложения текст задаёт адаптер. dp используется для отступов, sp учитывает настройки размера текста.

### Две частые проблемы

- Строка занимает весь экран. Замените высоту корня match_parent на `android:layout_height="wrap_content"`.
- Нет ItemBookBinding. Включите `buildFeatures { viewBinding true }` в build.gradle модуля и выполните Sync. В Kotlin DSL вашего проекта записано `buildFeatures { viewBinding = true }`.

**Домашнее задание.** Создайте свой XML-шаблон со свойствами своей модели.

## 5. Класс адаптера

### Объявление и конструктор

**adapter/BookAdapter.java**

```java
public class BookAdapter extends ArrayAdapter<Book> {

    public BookAdapter(Context context, ArrayList<Book> books) {
        super(context, 0, books);
    }

    // getView: next part
}
```

extends означает наследование. ArrayAdapter<Book> уже умеет считать книги и возвращать их по позиции. Конструктор получает контекст экрана и список. super(context, 0, books) передаёт их родительскому классу. Здесь можно указать 0 вместо идентификатора стандартной разметки, потому что мы полностью определяем создание строки в getView.

### Метод getView

ListView вызывает его каждый раз, когда нужна строка. В демонстрации нажмите «Следующий шаг». Вначале адаптер ждёт запроса, а список «Мои книги» пуст. В коллекции лежат [0] The Little Prince, [1] The Hobbit, [2] 1984, [3] Matilda, [4] Holes.

Проследим четыре действия для position = 1.

1. **Создать строку.** ItemBookBinding.inflate создаёт экземпляр item_book.xml с тремя TextView.
2. **Получить объект.** getItem(1) возвращает вторую книгу The Hobbit.
3. **Заполнить поля.** Геттеры возвращают The Hobbit, J.R.R. Tolkien и 4. Выражение со звездой превращает число в строку «★ 4/5».
4. **Вернуть строку.** return binding.getRoot() отдаёт весь LinearLayout списку. ListView сам размещает его на экране.

### Полный класс

В оригинальной демонстрации каждому шагу соответствует подсвеченная строка, на части кода можно нажимать.

**adapter/BookAdapter.java**

```java
public class BookAdapter extends ArrayAdapter<Book> {

    public BookAdapter(Context context, ArrayList<Book> books) {
        super(context, 0, books);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemBookBinding binding = ItemBookBinding.inflate(
                LayoutInflater.from(getContext()), parent, false);

        Book book = getItem(position);

        binding.tvTitle.setText(book.getTitle());
        binding.tvAuthor.setText(book.getAuthor());
        binding.tvRating.setText("★ " + book.getRating() + "/5");

        return binding.getRoot();
    }
}
```

### Короткий словарь

- getContext() возвращает переданный конструктору контекст. Через него Android получает доступ к ресурсам оформления.
- LayoutInflater.from(...) получает инструмент, который создаёт элементы интерфейса по XML.
- parent — будущий родитель строки, здесь ListView. false позволяет получить правильные параметры разметки и оставить присоединение строки самому списку.
- convertView — ранее созданная строка, которую можно использовать повторно. Параметр обязателен в сигнатуре. В этом уроке он не используется.
- @Override помогает компилятору проверить, что метод переопределяет метод родителя. Одну позицию Android может запросить несколько раз.

### Четыре частые проблемы

- Сбой при загрузке списка. Проверьте последний аргумент inflate. Нужно `inflate(..., parent, false)`.
- Resources$NotFoundException. Вызов setText(4) ищет строковый ресурс с номером 4. Передавайте String.valueOf(...) или соедините число с текстом.
- Не распознаётся ItemBookBinding. Имя определяется файлом шаблона, например item_book.xml → ItemBookBinding.
- Жёлтое подчёркивание inflate предупреждает о производительности. В учебном варианте каждый вызов создаёт строку заново. Можно продолжать.

**Домашнее задание.** Напишите свой адаптер, который заполнит ваш шаблон свойствами вашей модели.

## 6. Соединяем

Класс написан. Экземпляра ещё нет, поэтому список пуст. Вернитесь в onCreate класса BookListActivity и после пятой книги добавьте две строки.

```java
BookAdapter adapter = new BookAdapter(this, books);
binding.lvBooks.setAdapter(adapter);
```

Первая строка создаёт BookAdapter. Здесь this — текущий BookListActivity, books — коллекция из пяти книг. Вторая передаёт адаптер компоненту lvBooks. Теперь ListView может запросить строки. Для последней позиции 4 получим Holes, Louis Sachar и ★ 3/5. Самостоятельно вызывать getView в цикле не нужно.

### Две частые проблемы

- Внешний вид не изменился. Проверьте, что setAdapter получает именно созданный вами адаптер. Возможно, туда по-прежнему передаётся старый.
- BookAdapter подсвечен красным. Класс находится в другом пакете. Добавьте import через Alt+Enter.

**Домашнее задание.** Подключите свой адаптер к своему ListView и запустите приложение.

## 7. Домашняя работа в вашем проекте

Сделайте всё точно так же в своём проекте, подставив собственный класс модели вместо Book. Руководство остаётся доступным. В интерактивной версии у каждого пункта есть ссылка на объяснение.

1. Создайте новый экран Empty Views Activity с ListView в XML.
2. Соберите ArrayList минимум из пяти объектов своего класса.
3. Создайте XML строки с двумя-тремя важными свойствами и идентификатором для каждого поля.
4. Напишите собственный класс в пакете adapter с конструктором и четырьмя действиями в getView.
5. Создайте адаптер, подключите его к списку и убедитесь, что объекты видны.

### Что сдавать

- Класс адаптера, XML строки, экран списка на Java и его XML.
- Скриншот работающего ListView.
- В проектной документации обновите диаграмму классов в разделе структуры, покажите адаптер и его связь с моделью. В разделе реализации опишите адаптер.
- Добавьте запись в журнал программиста.

### По желанию

- При нажатии открывайте экран деталей из прошлого задания с выбранным объектом. Подсказки — setOnItemClickListener, Serializable, putExtra. Начиная с API 33 метод getSerializableExtra(String) помечен устаревшим.
- Сделайте тот же экран с RecyclerView, рекомендованным в руководстве для новых проектов. Чем похожи адаптеры и чем они различаются? Оба связывают данные с разметкой. В RecyclerView создание держателя строки и заполнение данными разделены между onCreateViewHolder и onBindViewHolder.

## Краткое повторение

В прошлый раз вы написали класс модели и экран одного объекта. В схеме Book знак минус обозначает приватные поля title и author типа String, pages и rating типа int. Плюсом обозначены публичный конструктор Book(...), геттеры, сеттеры и toString(). Экран деталей показывает The Little Prince, Antoine de Saint-Exupéry и ★★★★★.

Класс модели — обычный Java-класс, который описывает одну сущность проекта, её свойства и правила. Поля закрыты, есть полный конструктор, методы доступа с проверками и toString(). Экран отвечает за показ, данные хранятся в модели. Сегодня мы сохраняем это разделение.

В приложении много книг. Если сделать 50 экранов деталей, что делать с 51-й книгой? Если на одном экране вручную разместить сотни текстовых полей, придётся менять разметку при каждом добавлении. Нужен компонент, который умеет показывать произвольное количество объектов по одному в строке.

ListView показывает прокручиваемые строки. Каждая строка представляет один объект. Все строки строятся по общему шаблону. Повседневные примеры — контакты, сообщения, песни и товары в магазине.
