package Lab24;

import Lab23.SerializableProject;
import Lab17.ProjectStatus;

import java.io.*;
import java.util.Date;

public class DeserializationDemo {

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ 24: ДЕСЕРИАЛИЗАЦИЯ ОБЪЕКТОВ ===\n");

        String serializationDir = "serialized_data";

        // 1. Десериализация одиночного объекта
        System.out.println("1. ДЕСЕРИАЛИЗАЦИЯ ОДИНОЧНОГО ОБЪЕКТА:");
        deserializeSingleObject(serializationDir + File.separator + "project.ser");

        // 2. Десериализация нескольких объектов
        System.out.println("\n\n2. ДЕСЕРИАЛИЗАЦИЯ НЕСКОЛЬКИХ ОБЪЕКТОВ:");
        deserializeMultipleObjects(serializationDir + File.separator + "projects_collection.ser");

        // 3. Десериализация объекта с transient полем
        System.out.println("\n\n3. ДЕСЕРИАЛИЗАЦИЯ ОБЪЕКТА С TRANSIENT ПОЛЕМ:");
        deserializeTransientObject(serializationDir + File.separator + "project_transient.ser");

        // 4. Обработка ошибок при десериализации
        System.out.println("\n\n4. ОБРАБОТКА ОШИБОК ПРИ ДЕСЕРИАЛИЗАЦИИ:");
        demonstrateDeserializationErrors();

        // 5. Сравнение оригинального и восстановленного объектов
        System.out.println("\n\n5. СРАВНЕНИЕ ОРИГИНАЛЬНОГО И ВОССТАНОВЛЕННОГО ОБЪЕКТОВ:");
        compareOriginalAndDeserialized();

        System.out.println("\n=== ДЕСЕРИАЛИЗАЦИЯ ЗАВЕРШЕНА ===");
    }

    // Десериализация одиночного объекта
    private static void deserializeSingleObject(String filePath) {
        FileInputStream fileIn = null;
        ObjectInputStream objectIn = null;

        try {
            System.out.println("Чтение файла: " + filePath);

            // Проверка существования файла
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("Файл не найден: " + filePath);
                System.out.println("Сначала выполните лабораторную 23 (сериализацию)");
                return;
            }

            // Создание потоков
            fileIn = new FileInputStream(filePath);
            objectIn = new ObjectInputStream(fileIn);

            System.out.println("Начало десериализации...");

            // Чтение объекта из потока
            Object obj = objectIn.readObject();

            // Приведение к нужному типу
            if (obj instanceof SerializableProject) {
                SerializableProject deserializedProject = (SerializableProject) obj;

                System.out.println("Объект успешно десериализован!");
                System.out.println("Тип объекта: " + deserializedProject.getClass().getName());
                System.out.println("\nВОССТАНОВЛЕННЫЙ ОБЪЕКТ:");
                System.out.println(deserializedProject);

                // Анализ результатов
                System.out.println("\nАНАЛИЗ РЕЗУЛЬТАТОВ:");
                System.out.println("1. Конструктор не вызывался при десериализации");
                System.out.println("2. Состояние объекта восстановлено из потока байтов");
                System.out.println("3. Статические поля не сериализуются");
                System.out.println("4. transient поля не восстанавливаются");

                // Демонстрация работы с восстановленным объектом
                System.out.println("\nРАБОТА С ВОССТАНОВЛЕННЫМ ОБЪЕКТОМ:");
                System.out.println("Название проекта: " + deserializedProject.getName());
                System.out.println("Бюджет: " + deserializedProject.getBudget());
                System.out.println("Статус: " + deserializedProject.getStatus().getDisplayName());
                System.out.println("Участники команды: " + deserializedProject.getTeamMembers().size());
                System.out.println("Длительность: " + deserializedProject.getDurationInDays() + " дней");

            } else {
                System.err.println("Ошибка: прочитан объект неправильного типа: " + obj.getClass());
            }

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            System.err.println("Ошибка: класс не найден: " + e.getMessage());
            System.out.println("Убедитесь, что класс SerializableProject доступен в classpath");

        } finally {
            // Закрытие потоков
            try {
                if (objectIn != null) objectIn.close();
                if (fileIn != null) fileIn.close();
                System.out.println("Потоки успешно закрыты");
            } catch (IOException e) {
                System.err.println("Ошибка при закрытии потоков: " + e.getMessage());
            }
        }
    }

    // Десериализация нескольких объектов
    private static void deserializeMultipleObjects(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {

            System.out.println("Чтение серии объектов из файла: " + filePath);

            // Чтение количества объектов
            int count = ois.readInt();
            System.out.println("Количество объектов в файле: " + count);

            // Чтение каждого объекта
            for (int i = 0; i < count; i++) {
                Object obj = ois.readObject();

                if (obj instanceof SerializableProject) {
                    SerializableProject project = (SerializableProject) obj;
                    System.out.printf("\nОбъект %d: %s (бюджет: %.2f, статус: %s)%n",
                            i + 1, project.getName(), project.getBudget(),
                            project.getStatus().getDisplayName());
                }
            }

            // Чтение дополнительной информации
            String additionalInfo = ois.readUTF();
            System.out.println("\nДополнительная информация: " + additionalInfo);

            System.out.println("Все объекты успешно восстановлены!");

        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("Класс не найден: " + e.getMessage());
        }
    }

    // Десериализация объекта с transient полем
    private static void deserializeTransientObject(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {

            SerializableProject project = (SerializableProject) ois.readObject();

            System.out.println("Восстановленный объект:");
            System.out.println("  ID: " + project.getId());
            System.out.println("  Название: " + project.getName());
            System.out.println("  temporaryData: " + project.getTemporaryData());
            System.out.println("  teamMembers: " + project.getTeamMembers().size());

            System.out.println("\nВЫВОД:");
            System.out.println("1. transient поле temporaryData не было сохранено");
            System.out.println("2. Его значение после десериализации: " +
                    (project.getTemporaryData() == null ? "null" : project.getTemporaryData()));
            System.out.println("3. Обычные поля (teamMembers) сохранились корректно");
            System.out.println("4. transient поля инициализируются значениями по умолчанию");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Демонстрация ошибок при десериализации
    private static void demonstrateDeserializationErrors() {
        System.out.println("Демонстрация различных ошибок:");

        // 1. Файл не существует
        System.out.println("\n1. Попытка чтения несуществующего файла:");
        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream("несуществующий_файл.ser"));
            ois.readObject();
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Другая ошибка: " + e.getClass().getSimpleName());
        }

        // 2. Неверный формат файла
        System.out.println("\n2. Попытка чтения файла с неверным форматом:");
        try {
            // Создаем текстовый файл
            try (PrintWriter writer = new PrintWriter("test.txt")) {
                writer.println("Это текстовый файл, не сериализованный объект");
            }

            // Пытаемся прочитать как сериализованный объект
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream("test.txt"));
            ois.readObject();

        } catch (IOException e) {
            System.err.println("Ошибка потока: " + e.getClass().getSimpleName());
            System.err.println("Сообщение: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Другая ошибка: " + e.getClass().getSimpleName());
        } finally {
            // Удаляем тестовый файл
            new File("test.txt").delete();
        }

        // 3. Несовместимая версия класса
        System.out.println("\n3. Проблема с serialVersionUID:");
        System.out.println("Если изменить serialVersionUID в классе и попытаться");
        System.out.println("десериализовать старый объект, возникнет InvalidClassException");
    }

    // Сравнение оригинального и восстановленного объектов
    private static void compareOriginalAndDeserialized() {
        System.out.println("Создание, сериализация и десериализация объекта для сравнения:");

        // Создаем оригинальный объект
        Date now = new Date();
        SerializableProject original = new SerializableProject(
                100, "Тестовый проект", 12345.67, now,
                new Date(now.getTime() + 86400000L), ProjectStatus.ACTIVE
        );
        original.addTeamMember("Участник 1");
        original.addTeamMember("Участник 2");
        original.setTemporaryData("Временные данные оригинала");

        System.out.println("\nОРИГИНАЛЬНЫЙ ОБЪЕКТ:");
        System.out.println(original);

        // Сериализуем
        String tempFile = "temp_compare.ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tempFile))) {
            oos.writeObject(original);
        } catch (IOException e) {
            System.err.println("Ошибка сериализации: " + e.getMessage());
            return;
        }

        // Десериализуем
        SerializableProject deserialized = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tempFile))) {
            deserialized = (SerializableProject) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка десериализации: " + e.getMessage());
            return;
        } finally {
            // Удаляем временный файл
            new File(tempFile).delete();
        }

        System.out.println("\nВОССТАНОВЛЕННЫЙ ОБЪЕКТ:");
        System.out.println(deserialized);

        // Сравнение
        System.out.println("\nСРАВНЕНИЕ:");
        System.out.println("ID одинаковы: " + (original.getId() == deserialized.getId()));
        System.out.println("Названия одинаковы: " + original.getName().equals(deserialized.getName()));
        System.out.println("Бюджеты одинаковы: " + (original.getBudget() == deserialized.getBudget()));
        System.out.println("Статусы одинаковы: " + (original.getStatus() == deserialized.getStatus()));
        System.out.println("Участников одинаковое количество: " +
                (original.getTeamMembers().size() == deserialized.getTeamMembers().size()));
        System.out.println("temporaryData оригинала: " + original.getTemporaryData());
        System.out.println("temporaryData восстановленного: " + deserialized.getTemporaryData());
        System.out.println("transient поле восстановлено? " +
                (original.getTemporaryData() != null && deserialized.getTemporaryData() != null ?
                        original.getTemporaryData().equals(deserialized.getTemporaryData()) : "null"));

        System.out.println("\nВЫВОД: Все нетранзиентные поля успешно восстановлены,");
        System.out.println("транзиентные поля потеряны (как и задумано).");
    }
}
