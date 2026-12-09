package JavaEdKulaginFirstProject.org;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReverseStringTest {

    @Test
    @DisplayName("Разворачивает буквы в строке с символами")
    void reversesLettersInMixedString(){
        assertEquals("5353fWGyre5$T", ReverseString.reverse("5353TeryGW5$f"));
    }

    @Test
    @DisplayName("Для пустой строки возвращает пустую строку")
    void returnsEmptyStringForEmptyInput() {
        assertEquals("", ReverseString.reverse(""));
    }

    @Test
    @DisplayName("Оставляет одну букву без изменений")
    void keepsSingleLetterUnchanged() {
        assertEquals("f", ReverseString.reverse("f"));
    }

    @Test
    @DisplayName("Не изменяет строку без букв")
    void leavesStringWithoutLettersUnchanged() {
        assertEquals("1%$#@ @", ReverseString.reverse("1%$#@ @"));
    }

    @Test
    @DisplayName("Разворачивает строку, состоящую только из букв")
    void reversesStringContainingOnlyLetters() {
        assertEquals("fwwwgg", ReverseString.reverse("ggwwwf"));
    }

    @Test
    @DisplayName("Оставляет небуквенные символы на исходных позициях")
    void preservesNonLettersAtTheirOriginalPositions() {
        assertEquals("4$$#$edgYy^$^hfff^$#", ReverseString.reverse("4$$#$fffhy^$^Ygde^$#"));
    }

    @Test
    @DisplayName("Перемещает регистр вместе с буквой")
    void preservesLetterCaseWhileReversing() {
        assertEquals("HH65RDE", ReverseString.reverse("ED65RHH"));
    }

    @Test
    @DisplayName("Обрабатывает null на входе")
    void handlesNullInput() {
        assertEquals("", ReverseString.reverse(null));
    }

}
