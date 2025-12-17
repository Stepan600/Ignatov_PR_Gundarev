package Lab23;

import Lab23.SerializableProject;
import Lab17.ProjectStatus;

import java.io.*;
import java.util.Date;

public class SerializationDemo {

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ 23: СЕРИАЛИЗАЦИЯ ОБЪЕКТОВ ===\n");

        // 1. Создание директории для сериализованных файлов
        String serializationDir = "serialized_data";
        File directory = new File(serializationDir);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (created) {
                System.out.println("Создана директория для сериализованных данных: " + serializationDir);
            }
        }

        // 2. Создание объекта для сериализации
        System.out.println("\n1. СОЗДАНИЕ ОБЪЕКТА ДЛЯ СЕРИАЛИЗАЦИИ:");
        SerializableProject project = createProject();
        System.out.println("Создан объект: " + project);

        // 3. Сериализация объекта в файл
        System.out.println("\n2. СЕРИАЛИЗАЦИЯ ОБЪЕКТА В ФАЙЛ:");
        String filePath = serializationDir + File.separator + "project.ser";
        serializeObject(project, filePath);

        // 4. Проверка размера файла
        System.out.println("\n3. ПРОВЕРКА ФАЙЛА:");
        File serializedFile = new File(filePath);
        if (serializedFile.exists()) {
            System.out.println("Файл создан: " + serializedFile.getAbsolutePath());
            System.out.println("Размер файла: " + serializedFile.length() + " байт");

            // Вывод первых 50 байт файла в hex
            System.out.print("Первые 50 байт файла (hex): ");
            printFirstBytes(serializedFile, 50);
        }

        // 5. Сериализация нескольких объектов
        System.out.println("\n4. СЕРИАЛИЗАЦИЯ НЕСКОЛЬКИХ ОБЪЕКТОВ:");
        serializeMultipleObjects();

        // 6. Сериализация с transient полем
        System.out.println("\n5. СЕРИАЛИЗАЦИЯ С TRANSIENT ПОЛЕМ:");
        demonstrateTransientField();

        System.out.println("\n=== СЕРИАЛИЗАЦИЯ ЗАВЕРШЕНА ===");
        System.out.println("Файлы сохранены в директории: " + directory.getAbsolutePath());
    }

    // Создание тестового проекта
    private static SerializableProject createProject() {
        // Создаем даты
        Date startDate = new Date(); // Текущая дата
        Date endDate = new Date(startDate.getTime() + (1000L * 60 * 60 * 24 * 180)); // +180 дней

        // Создаем проект
        SerializableProject project = new SerializableProject(
                1,
                "Разработка CRM системы",
                50000.0,
                startDate,
                endDate,
                ProjectStatus.ACTIVE
        );

        // Добавляем участников команды
        project.addTeamMember("Иван Петров");
        project.addTeamMember("Анна Сидорова");
        project.addTeamMember("Сергей Иванов");

        // Устанавливаем временные данные
        project.setTemporaryData("Сессия пользователя: 12345");

        return project;
    }

    // Сериализация объекта в файл
    private static void serializeObject(SerializableProject project, String filePath) {
        FileOutputStream fileOut = null;
        ObjectOutputStream objectOut = null;

        try {
            System.out.println("Начало сериализации объекта...");

            // Создание потоков
            fileOut = new FileOutputStream(filePath);
            objectOut = new ObjectOutputStream(fileOut);

            // Запись объекта в поток
            objectOut.writeObject(project);

            System.out.println("Объект успешно сериализован в файл: " + filePath);

            // Дополнительная информация
            System.out.println("Тип объекта: " + project.getClass().getName());
            System.out.println("serialVersionUID: " + Lab23.SerializableProject.serialVersionUID);

        } catch (IOException e) {
            System.err.println("Ошибка при сериализации: " + e.getMessage());
            e.printStackTrace();

        } finally {
            // Закрытие потоков
            try {
                if (objectOut != null) objectOut.close();
                if (fileOut != null) fileOut.close();
                System.out.println("Потоки успешно закрыты");
            } catch (IOException e) {
                System.err.println("Ошибка при закрытии потоков: " + e.getMessage());
            }
        }
    }

    // Сериализация нескольких объектов
    private static void serializeMultipleObjects() {
        String filePath = "serialized_data" + File.separator + "projects_collection.ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filePath))) {

            // Создаем несколько проектов
            SerializableProject[] projects = new SerializableProject[3];

            Date baseDate = new Date();
            for (int i = 0; i < projects.length; i++) {
                Date endDate = new Date(baseDate.getTime() + (1000L * 60 * 60 * 24 * (i + 1) * 90));

                projects[i] = new SerializableProject(
                        i + 1,
                        "Проект " + (i + 1),
                        10000.0 * (i + 1),
                        baseDate,
                        endDate,
                        ProjectStatus.values()[i % ProjectStatus.values().length]
                );

                projects[i].addTeamMember("Участник " + (i + 1));
            }

            // Записываем количество объектов
            oos.writeInt(projects.length);

            // Записываем каждый объект
            for (SerializableProject project : projects) {
                oos.writeObject(project);
            }

            // Записываем дополнительную информацию
            oos.writeUTF("Сериализовано " + new Date());

            System.out.println("Серия из " + projects.length + " объектов записана в файл: " + filePath);

        } catch (IOException e) {
            System.err.println("Ошибка при сериализации нескольких объектов: " + e.getMessage());
        }
    }

    // Демонстрация transient поля
    private static void demonstrateTransientField() {
        String filePath = "serialized_data" + File.separator + "project_transient.ser";

        // Создаем проект с transient полем
        SerializableProject project = new SerializableProject(
                99,
                "Тест transient поля",
                9999.0,
                new Date(),
                new Date(),
                ProjectStatus.PLANNED
        );

        project.setTemporaryData("ВАЖНЫЕ ДАННЫЕ, КОТОРЫЕ НЕ ДОЛЖНЫ СОХРАНЯТЬСЯ");
        project.addTeamMember("Тестовый участник");

        System.out.println("До сериализации:");
        System.out.println("  temporaryData: " + project.getTemporaryData());
        System.out.println("  teamMembers: " + project.getTeamMembers().size());

        // Сериализуем
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(project);
            System.out.println("Объект с transient полем сериализован");
        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Вывод первых байт файла в hex
    private static void printFirstBytes(File file, int byteCount) {
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[byteCount];
            int bytesRead = fis.read(buffer);

            for (int i = 0; i < bytesRead; i++) {
                System.out.printf("%02X ", buffer[i]);
                if ((i + 1) % 16 == 0) System.out.println();
            }
            System.out.println();

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}
