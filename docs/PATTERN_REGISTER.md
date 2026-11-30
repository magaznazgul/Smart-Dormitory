# Smart Dormitory — Паттерндер тізімі

## 1. Factory Method (Фабрикалық әдіс)

- **Санаты:** Creational
- **Дәріс тақырыбы:** Құрушы паттерндер (Creational Design Patterns)
- **Мәселе:** Өтінімдердің әртүрлі түрлерін құру логикасын бір-бірінен бөлу қажет.
- **Кластар:** `RequestFactory`, `RepairRequestFactory`, `GeneralRequestFactory`
- **Тест:** `RequestFactoryTest`
- **Балама паттерн:** Abstract Factory

## 2. Adapter (Адаптер)

- **Санаты:** Structural
- **Дәріс тақырыбы:** Құрылымдық паттерндер (Structural Design Patterns)
- **Мәселе:** Ескі SMS қызметінің интерфейсі жаңа хабарлама жіберу интерфейсіне сәйкес келмейді.
- **Кластар:** `NotificationService`, `LegacySmsService`, `SmsNotificationAdapter`
- **Тест:** `AdapterTest`
- **Балама паттерн:** Facade

## 3. Observer (Бақылаушы)

- **Санаты:** Behavioral
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің күйі өзгерген кезде тұрғынға автоматты түрде хабарлау қажет.
- **Кластар:** `RequestObserver`, `ResidentNotificationObserver`, `RequestService`
- **Тест:** `ObserverTest`
- **Балама паттерн:** Mediator

## 4. Iterator (Итератор)

- **Санаты:** Behavioral
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Келушілер тізімін оның ішкі құрылымын көрсетпей біртіндеп қарау қажет.
- **Кластар:** `VisitorCollection`, `Visitor`
- **Тест:** `IteratorTest`
- **Іске асырылуы:** Java тілінің стандартты `Iterator` механизмі қолданылады.
- **Өзгеріс:** Артық `VisitorIterator` класы жойылды.
- **Балама паттерн:** Stream API

## 5. State (Күй)

- **Санаты:** Behavioral
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің ағымдағы күйіне байланысты орындалатын әрекеттерді басқару қажет.
- **Кластар:** `RequestState`, `NewRequestState`, `AcceptedRequestState`, `InProgressRequestState`, `CompletedRequestState`, `RejectedRequestState`, `Request`
- **Тест:** `RequestStateTest`
- **Балама паттерн:** Strategy

## 6. Strategy (Стратегия)

- **Санаты:** Behavioral
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің басымдық деңгейін әртүрлі алгоритмдер арқылы есептеу қажет.
- **Кластар:** `RequestPriorityStrategy`, `RepairPriorityStrategy`, `GeneralPriorityStrategy`, `RequestPriorityContext`
- **Тест:** `RequestPriorityStrategyTest`
- **Балама паттерн:** State

## 7. Builder (Құрастырушы)

- **Санаты:** Creational
- **Дәріс тақырыбы:** Құрушы паттерндер (Creational Design Patterns)
- **Мәселе:** Өтінімді қажетті параметрлерді біртіндеп беру арқылы құру қажет.
- **Кластар:** `RequestBuilder`, `Request`
- **Тест:** `RequestBuilderTest`
- **Балама паттерн:** Factory Method

## 8. Паттерндер комбинациясы (Combination)

- **Паттерндер:** State + Observer
- **Қолданылуы:** State паттерні өтінімнің күйін өзгертеді, ал Observer паттерні осы өзгеріс туралы бақылаушыларға хабарлайды.
- **Кластар:** `RequestState`, `Request`, `RequestService`, `RequestObserver`, `ResidentNotificationObserver`
- **Тест:** `RequestStateObserverCombinationTest`
- **Мақсаты:** Өтінімнің күйін өзгерту және тұрғынға автоматты түрде хабарлау механизмдерін біріктіру.

## Rejected Patterns (Қабылданбаған үлгілер)

### Abstract Factory

- **Себебі:** Жобада өтінімдердің тек екі түрі бар. Қосымша фабрикалар тобын құру әзірге қажет емес.
- **Қағида:** YAGNI.

### Singleton

- **Санаты:** Creational
- **Қабылданбау себебі:** Жобада репозиторийлердің бірнеше іске асырылуы бар (InMemory және SQLite). Singleton қолдану бір ғана ортақ объектіге тәуелділік туғызып, тестілеуді қиындатуы мүмкін.
- **Таңдалған шешім:** Қажетті тәуелділіктерді объектілерге беру арқылы басқару.
- **Қағида:** Dependency Injection, SOLID.

### Decorator

- **Санаты:** Structural
- **Қабылданбау себебі:** Қазіргі хабарлама жіберу жүйесінде қосымша мінез-құлықтарды динамикалық түрде қабаттастыру қажеттілігі жоқ. Ескі SMS қызметін жаңа интерфейске сәйкестендіру үшін Adapter паттерні жеткілікті.
- **Таңдалған шешім:** `SmsNotificationAdapter` қолдану.
- **Қағида:** KISS, YAGNI.
