package org.example;
import java.util.*;
/*<!-- PR test -->
*Пример ввода
*Слово, слово, слово, яблоко, яблоко, слово, класс, яблоко, яблоко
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
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            int mx = getMaxValue();
            int mxLen = getMaxLenKeyOnValue(mx);
            if(pare.getValue()==mx && pare.getKey().length() == mxLen)
            {
                System.out.println("Подходящие под условие слово: "+ pare.getKey());
                return;
            }
        }

    }

    public static Integer getMaxValue()
    {
        int mx = 0;
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            if(pare.getValue()>mx) mx = pare.getValue();
        }
        return mx;
    }

    public static Integer getMaxLenKeyOnValue(int mx)
    {
        int mxLen=0;
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            if(pare.getValue()==mx)
            {
                if(pare.getKey().length() > mxLen)
                {
                    mxLen = pare.getKey().length();
                }
            }
        }
        return mxLen;
    }
    public static void showAll()
    {
        for(Map.Entry<String,Integer> pare: wordsMap.entrySet())
        {
            System.out.println(pare.getKey() + ": "+ pare.getValue());
        }

    }

}