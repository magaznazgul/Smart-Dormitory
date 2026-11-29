# Smart Dormitory — Паттерндер тізімі

## 1. Factory Method (Фабрикалық әдіс)

- **Паттерн:** Factory Method
- **Дәріс тақырыбы:** Құрушы паттерндер (Creational Design Patterns)
- **Мәселе:** Өтінімдердің әртүрлі түрлерін құру логикасын бір-бірінен бөлу қажет.
- **Кластар:** `RequestFactory`, `RepairRequestFactory`, `GeneralRequestFactory`
- **Тест:** `RequestFactoryTest`
- **Балама паттерн:** Abstract Factory

## 2. Adapter (Адаптер)

- **Паттерн:** Adapter
- **Дәріс тақырыбы:** Құрылымдық паттерндер (Structural Design Patterns)
- **Мәселе:** Ескі SMS қызметінің интерфейсі жаңа хабарлама жіберу интерфейсіне сәйкес келмейді.
- **Кластар:** `NotificationService`, `LegacySmsService`, `SmsNotificationAdapter`
- **Тест:** `AdapterTest`
- **Балама паттерн:** Facade

## 3. Observer (Бақылаушы)

- **Паттерн:** Observer
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің күйі өзгерген кезде тұрғынға автоматты түрде хабарлау қажет.
- **Кластар:** `RequestObserver`, `ResidentNotificationObserver`, `RequestService`
- **Тест:** `ObserverTest`
- **Балама паттерн:** Mediator

## 4. Iterator (Итератор)

- **Паттерн:** Iterator
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Келушілер тізімін оның ішкі құрылымын көрсетпей біртіндеп қарау қажет.
- **Кластар:** `VisitorIterator`, `VisitorCollection`, `Visitor`
- **Тест:** `IteratorTest`
- **Балама паттерн:** Stream API

## 5. State (Күй)

- **Паттерн:** State
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің ағымдағы күйіне байланысты орындалатын әрекеттерді басқару қажет.
- **Кластар:** `RequestState`, `NewRequestState`, `AcceptedRequestState`, `InProgressRequestState`, `CompletedRequestState`, `RejectedRequestState`, `Request`
- **Тест:** `RequestStateTest`
- **Балама паттерн:** Strategy

## 6. Strategy (Стратегия)

- **Паттерн:** Strategy
- **Дәріс тақырыбы:** Мінез-құлық паттерндері (Behavioral Design Patterns)
- **Мәселе:** Өтінімнің басымдық деңгейін әртүрлі алгоритмдер арқылы есептеу қажет.
- **Кластар:** `RequestPriorityStrategy`, `RepairPriorityStrategy`, `GeneralPriorityStrategy`, `RequestPriorityContext`
- **Тест:** `RequestPriorityStrategyTest`
- **Балама паттерн:** State

## 7. Builder (Құрастырушы)

- **Паттерн:** Builder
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