package org.example;
import java.util.*;
/*<!-- PR test -->
*Пример ввода
*Слово, слово, слово, яблоко, яблоко, слово, класс, яблоко, яблоко, слово
* */

public class Main {
    private static final Map<String,Integer> wordsMap = new TreeMap<>();
    private static final Scanner scanner = new Scanner(System.in);
    /*
    *Список слов надо вывести те которые вcтречаются чаще всего, если таких несколько то вывести
    *самое длинное, если их несколько то что раньше по алфавиту
    */
    public static void main(String[] args) {
        System.out.println("Ввести список слов: ");
        String str = scanner.nextLine();
        String[] wordsStr = str.split(", ");
        for(String word: wordsStr)
        {
            addWord(word);
        }
        // showAll();
        showResult();
        scanner.close();
    }

    public static void addWord(String word)
    {
        word = word.toLowerCase();
        if(wordsMap.containsKey(word))
        {
            wordsMap.put(word,wordsMap.get(word)+1);
        }
        else
        {
            wordsMap.put(word,1);
        }

    }
    public static void showResult()
    {
        int maxValueOnMap = getMaxValue();
        int maxLenMaxOnMap = getMaxLenKeyOnValue(maxValueOnMap);
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            if(pare.getValue()==maxValueOnMap && pare.getKey().length() == maxLenMaxOnMap)
            {
                System.out.println("Подходящие под условие слово: "+ pare.getKey());
                return;
            }
        }

    }

    public static int getMaxValue()
    {
        int maxValueOnMap = 0;
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            if(pare.getValue()> maxValueOnMap)  maxValueOnMap = pare.getValue();
        }
        return  maxValueOnMap;
    }

    public static int getMaxLenKeyOnValue(int  maxValueOnMap)
    {
        int maxLenMaxOnMap=0;
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            if(pare.getValue()== maxValueOnMap)
            {
                if(pare.getKey().length() > maxLenMaxOnMap)
                {
                    maxLenMaxOnMap = pare.getKey().length();
                }
            }
        }
        return maxLenMaxOnMap;
    }
    public static void showAll()
    {
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            System.out.println(pare.getKey() + ": "+ pare.getValue());
        }

    }

}