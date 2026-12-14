package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates basic operations with {@link ArrayList} using strings representing colors.
 */
public class ColorList {

    private static final int TARGET_CAPACITY = 20;

    public static void main(String[] args) {

        // Створення нового списку масиву, додавання кількох кольорів і виведення колекції
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        System.out.println("Initial list: " + colors);

        // Ітерація по всіх елементах списку масиву через лічильник
        System.out.println("Iterating over elements:");
        for (int index = 0; index < colors.size(); index++) {
            System.out.println("   - [" + index + "] " + colors.get(index));
        }

        // Вставка елемента у список масиву на першу позицію (індекс 0)
        colors.add(0, "White");
        System.out.println("After inserting at index 0: " + colors);

        // Отримання елемента за заданим індексом
        int indexToRead = 2;
        String colorAtIndex = colors.get(indexToRead);
        System.out.println("Element at index " + indexToRead + ": " + colorAtIndex);

        // Оновлення конкретного елемента списку заданим елементом
        int indexToUpdate = 1;
        colors.set(indexToUpdate, "Black");
        System.out.println("After updating index " + indexToUpdate + ": " + colors);

        // Видалення третього елемента зі списку масиву (індекс 2)
        int thirdElementIndex = 2;
        if (colors.size() > thirdElementIndex) {
            String removedColor = colors.remove(thirdElementIndex);
            System.out.println("Removed third element (" + removedColor + "): " + colors);
        }

        // Пошук елемента у списку масиву
        String searchTarget = "Blue";
        boolean isFound = colors.contains(searchTarget);
        int foundIndex = colors.indexOf(searchTarget);
        System.out.println("Contains '" + searchTarget + "': " + isFound + ", index: " + foundIndex);

        // Сортування заданого списку масиву
        Collections.sort(colors);
        System.out.println("Sorted list: " + colors);

        // Копіювання одного списку масиву в інший
        @SuppressWarnings("unchecked")
        ArrayList<String> copiedColors = (ArrayList<String>) colors.clone();
        System.out.println("Cloned list: " + copiedColors);

        // Реверсування елементів у списку масиву
        Collections.reverse(colors);
        System.out.println("Reversed list: " + colors);

        // Порівняння двох списків масиву (метод equals)
        boolean areEqualAfterReverse = colors.equals(copiedColors);
        List<String> anotherSortedCopy = new ArrayList<>(copiedColors);
        boolean areEqualWithCopy = copiedColors.equals(anotherSortedCopy);
        System.out.println("Equals after reverse: " + areEqualAfterReverse
                + ", equals with untouched copy: " + areEqualWithCopy);

        // Очищення списку масиву
        colors.clear();
        System.out.println("After clear(): " + colors);

        // Перевірка, чи список масиву є порожнім (метод isEmpty)
        boolean isEmptyAfterClear = colors.isEmpty();
        boolean isCopyEmpty = copiedColors.isEmpty();
        System.out.println("Is cleared list empty: " + isEmptyAfterClear
                + ", is copied list empty: " + isCopyEmpty);

        // Збільшення розміру (внутрішньої місткості) списку масиву
        colors.ensureCapacity(TARGET_CAPACITY);
        colors.add("Purple");
        colors.add("Orange");
        System.out.println("After ensureCapacity(" + TARGET_CAPACITY + ") and adding items: " + colors);

        // Обрізання місткості списку масиву до поточного розміру (метод trimToSize)
        colors.trimToSize();
        System.out.println("After trimToSize(), current size: " + colors.size() + ", elements: " + colors);
    }
}