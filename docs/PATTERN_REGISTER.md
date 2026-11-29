# Design Pattern Register — Smart Dormitory

## 1. Factory Method

- **Санаты:** Creational
- **Мәселе:** Өтінімдердің әртүрлі түрлерін құру логикасын бөлу қажет.
- **Кластар:** `RequestFactory`, `RepairRequestFactory`, `GeneralRequestFactory`
- **Тест:** `RequestFactoryTest`
- **Балама:** Abstract Factory

## 2. Adapter

- **Санаты:** Structural
- **Мәселе:** Ескі SMS қызметінің интерфейсі жаңа хабарлама жіберу интерфейсіне сәйкес келмейді.
- **Кластар:** `NotificationService`, `LegacySmsService`, `SmsNotificationAdapter`
- **Тест:** `AdapterTest`
- **Балама:** Facade

## 3. Observer

- **Санаты:** Behavioral
- **Мәселе:** Өтінімнің күйі өзгерген кезде тұрғынға автоматты түрде хабарлау қажет.
- **Кластар:** `RequestObserver`, `ResidentNotificationObserver`, `RequestService`
- **Тест:** `ObserverTest`
- **Балама:** Mediator

## 4. Iterator

- **Санаты:** Behavioral
- **Мәселе:** Келушілер тізімін ішкі құрылымын көрсетпей қарау қажет.
- **Кластар:** `VisitorCollection`, `Visitor`
- **Тест:** `IteratorTest`
- **Іске асырылуы:** Java тілінің стандартты `Iterator` механизмі қолданылады.
- **Өзгеріс:** Артық `VisitorIterator` класы жойылды.
- **Балама:** Stream API

## Rejected Patterns (Қабылданбаған үлгілер)

### Abstract Factory

- **Себебі:** Жобада өтінімдердің тек екі түрі бар. Қосымша фабрикалар тобын құру әзірге қажет емес.
- **Қағида:** YAGNI.