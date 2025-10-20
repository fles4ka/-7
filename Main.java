import java.util.*;
import java.util.stream.Collectors;

// Задание 1: Работа с коллекциями
class CollectionsTasks {
    public static void run(Scanner scanner) {
        System.out.print("Введите количество чисел N: ");
        int N = scanner.nextInt();

        // a) Создайте массив из N чисел
        int[] array = new int[N];
        System.out.println("Введите " + N + " чисел:");
        for (int i = 0; i < N; i++) {
            System.out.print("Число " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        Integer[] integerArray = Arrays.stream(array).boxed().toArray(Integer[]::new);
        System.out.println("a) Исходный массив: " + Arrays.toString(integerArray));

        // b) На основе массива создайте список List
        List<Integer> list = new ArrayList<>(Arrays.asList(integerArray));
        System.out.println("b) Список из массива: " + list);

        // c) Отсортируйте список в натуральном порядке
        Collections.sort(list);
        System.out.println("c) Отсортированный в натуральном порядке: " + list);

        // d) Отсортируйте список в обратном порядке
        list.sort(Collections.reverseOrder());
        System.out.println("d) Отсортированный в обратном порядке: " + list);

        // e) Перемешайте список
        Collections.shuffle(list);
        System.out.println("e) Перемешанный список: " + list);

        // f) Выполните циклический сдвиг на 1 элемент
        Collections.rotate(list, 1);
        System.out.println("f) После циклического сдвига на 1: " + list);

        // g) Оставьте в списке только уникальные элементы
        Set<Integer> uniqueSet = new LinkedHashSet<>(list);
        List<Integer> uniqueList = new ArrayList<>(uniqueSet);
        System.out.println("g) Только уникальные элементы: " + uniqueList);

        // h) Оставьте в списке только дублирующиеся элементы
        List<Integer> duplicates = new ArrayList<>(list);
        Set<Integer> tempSet = new HashSet<>();
        Set<Integer> duplicateSet = new HashSet<>();
        for (Integer num : list) {
            if (!tempSet.add(num)) {
                duplicateSet.add(num);
            }
        }
        List<Integer> duplicateList = new ArrayList<>(duplicateSet);
        System.out.println("h) Только дублирующиеся элементы: " + duplicateList);

        // i) Из списка получите массив
        Integer[] newArray = list.toArray(new Integer[0]);
        System.out.println("i) Массив из списка: " + Arrays.toString(newArray));
    }
}

// Задание 2: Генератор простых чисел
class PrimesGenerator implements Iterator<Integer> {
    private int count;
    private int current = 2;
    private int generated = 0;

    public PrimesGenerator(int count) {
        this.count = count;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    @Override
    public boolean hasNext() {
        return generated < count;
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        while (!isPrime(current)) {
            current++;
        }
        int prime = current;
        current++;
        generated++;
        return prime;
    }
}

class PrimesGeneratorTest {
    public static void run(Scanner scanner) {
        System.out.print("Введите количество простых чисел N: ");
        int N = scanner.nextInt();

        PrimesGenerator generator = new PrimesGenerator(N);

        List<Integer> primes = new ArrayList<>();
        while (generator.hasNext()) {
            primes.add(generator.next());
        }

        System.out.println("Простые числа в прямом порядке: " + primes);

        List<Integer> reversed = new ArrayList<>(primes);
        Collections.reverse(reversed);
        System.out.println("Простые числа в обратном порядке: " + reversed);
    }
}

// Задание 3: Класс Human
class Human implements Comparable<Human> {
    private String firstName;
    private String lastName;
    private int age;

    public Human(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Human human = (Human) obj;
        return age == human.age &&
                Objects.equals(firstName, human.firstName) &&
                Objects.equals(lastName, human.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + age + ")";
    }

    @Override
    public int compareTo(Human o) {
        if (this.equals(o))
            return 0;
        int rez = firstName.compareToIgnoreCase(o.getFirstName());
        if (rez != 0)
            return rez;
        rez = lastName.compareToIgnoreCase(o.getLastName());
        if (rez != 0)
            return rez;
        else
            return age - o.getAge();
    }
}

class HumanComparatorByLName implements Comparator<Human> {
    @Override
    public int compare(Human h1, Human h2) {
        return h1.getLastName().compareToIgnoreCase(h2.getLastName());
    }
}

class HumanTest {
    public static void run(Scanner scanner) {
        System.out.print("Введите количество людей: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Set<Human> s = new HashSet<>();

        for (int i = 0; i < count; i++) {
            System.out.println("\nВведите данные для человека " + (i + 1) + ":");
            System.out.print("Имя: ");
            String firstName = scanner.nextLine();
            System.out.print("Фамилия: ");
            String lastName = scanner.nextLine();
            System.out.print("Возраст: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline

            s.add(new Human(firstName, lastName, age));
        }

        // a) Вывод HashSet
        System.out.println("\na) HashSet коллекция:");
        for (Human human : s) {
            System.out.println(human);
        }

        // b) Создание LinkedList на основе HashSet
        List<Human> linkedList = new LinkedList<>(s);
        System.out.println("\nb) LinkedList коллекция:");
        for (Human human : linkedList) {
            System.out.println(human);
        }

        // c) Создание TreeSet на основе HashSet (использует compareTo)
        Set<Human> treeSet = new TreeSet<>(s);
        System.out.println("\nc) TreeSet коллекция (сортировка по compareTo):");
        for (Human human : treeSet) {
            System.out.println(human);
        }

        // d) TreeSet с компаратором по фамилии
        Set<Human> treeSetByLName = new TreeSet<>(new HumanComparatorByLName());
        treeSetByLName.addAll(s);
        System.out.println("\nd) TreeSet с компаратором по фамилии:");
        for (Human human : treeSetByLName) {
            System.out.println(human);
        }

        // e) TreeSet с анонимным компаратором по возрасту
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.getAge(), h2.getAge());
            }
        });
        treeSetByAge.addAll(s);
        System.out.println("\ne) TreeSet с компаратором по возрасту:");
        for (Human human : treeSetByAge) {
            System.out.println(human);
        }
    }
}

// Задание 4: Подсчет частоты слов
class WordFrequency {
    public static void run(Scanner scanner) {
        System.out.println("Введите текст на английском языке:");
        String text = scanner.nextLine();

        // Разделяем строку на слова, учитывая регистр
        String[] words = text.split("[\\s.,!?;:]+");

        // Используем HashMap для подсчета частоты
        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
            }
        }

        // Выводим результат
        System.out.println("Частота встречаемости слов:");
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

// Задание 5: Метод для обращения Map
class MapUtils {
    public static <K, V> Map<V, Collection<K>> reverseMap(Map<K, V> originalMap) {
        Map<V, Collection<K>> reversedMap = new HashMap<>();

        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();

            // Если значения еще нет в новой карте, создаем коллекцию для него
            if (!reversedMap.containsKey(value)) {
                reversedMap.put(value, new ArrayList<>());
            }

            // Добавляем исходный ключ в коллекцию значений
            reversedMap.get(value).add(key);
        }

        return reversedMap;
    }
}

class MapTest {
    public static void run(Scanner scanner) {
        System.out.print("Введите количество элементов в Map: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Map<String, Integer> testMap = new HashMap<>();

        for (int i = 0; i < count; i++) {
            System.out.println("\nЭлемент " + (i + 1) + ":");
            System.out.print("Ключ (строка): ");
            String key = scanner.nextLine();
            System.out.print("Значение (число): ");
            int value = scanner.nextInt();
            scanner.nextLine(); // consume newline

            testMap.put(key, value);
        }

        System.out.println("\nИсходная Map:");
        for (Map.Entry<String, Integer> entry : testMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        Map<Integer, Collection<String>> reversed = MapUtils.reverseMap(testMap);

        System.out.println("\nОбращенная Map:");
        for (Map.Entry<Integer, Collection<String>> entry : reversed.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Задание 1: Работа с коллекциями");
            System.out.println("2. Задание 2: Генератор простых чисел");
            System.out.println("3. Задание 3: Класс Human");
            System.out.println("4. Задание 4: Подсчет частоты слов");
            System.out.println("5. Задание 5: Обращение Map");
            System.out.println("0. Выход");
            System.out.print("Выберите задание: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    CollectionsTasks.run(scanner);
                    break;
                case 2:
                    PrimesGeneratorTest.run(scanner);
                    break;
                case 3:
                    HumanTest.run(scanner);
                    break;
                case 4:
                    WordFrequency.run(scanner);
                    break;
                case 5:
                    MapTest.run(scanner);
                    break;
                case 0:
                    System.out.println("Выход из программы...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }

            System.out.print("\nНажмите Enter для продолжения...");
            scanner.nextLine();
        }
    }
}