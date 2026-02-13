package Lesson18.predicateExamle;

import java.util.Locale;
import java.util.function.Predicate;

public class WordValidationPredicate implements Predicate<String> {

    @Override
    public boolean test(String word) {
        //проверим, что слово не пустое(если пустое, вернуть false)
        if (word == null || word.isEmpty()) {
            return false;
        }

        String upperCaseWord = word.toUpperCase();

        if (!upperCaseWord.contains("Т")) {
            return false;
        }

        if (!upperCaseWord.contains("Е")) {
            return false;
        }

        if (upperCaseWord.contains("К")) {
            return false;
        }

        return true;
    }
}
//  if ((word.contains("т") || word.contains("Т")) && (word.contains("е") || word.contains("Е"))
//        && (!word.contains("к") && !word.contains("К"))) {
//  System.out.println(word);
//return true;
// } else {
//   return false;
//  }
// }
//}
