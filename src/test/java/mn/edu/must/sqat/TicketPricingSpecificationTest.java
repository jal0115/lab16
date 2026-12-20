package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingSpecificationTest {

    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest(name = "age={0}, expected base price={1}")
    @CsvSource({
        "0, 0", "1, 0", "4, 0", "5, 0",
        "6, 5000", "7, 5000", "16, 5000", "17, 5000",
        "18, 10000", "19, 10000", "63, 10000", "64, 10000",
        "65, 4000", "66, 4000", "119, 4000", "120, 4000"
    })
    void basePriceAtAgeBoundaries(int age, int expectedPrice) {
        assertEquals(expectedPrice, pricing.basePrice(age), "age=" + age);
    }

    @ParameterizedTest(name = "invalid age={0}")
    @ValueSource(ints = {-2, -1, 121, 122})
    void basePriceRejectsInvalidAges(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age));
    }

    @ParameterizedTest(name = "invalid group size={0}")
    @ValueSource(ints = {-1, 0})
    void finalPriceRejectsInvalidGroups(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest(name = "group size={0}, expected weekday price={1}")
    @CsvSource({
        "1, 10000", "2, 10000", "8, 10000", "9, 10000",
        "10, 8500", "11, 8500"
    })
    void finalPriceAtWeekdayGroupBoundaries(int groupSize, int expectedPrice) {
        assertEquals(expectedPrice, pricing.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest(name = "age={0}, group size={1}, expected weekend price={2}")
    @CsvSource({
        "30, 9, 12000",
        "30, 10, 10200",
        "12, 10, 5100",
        "3, 11, 0"
    })
    void finalPriceWithWeekendSurcharge(int age, int groupSize, int expectedPrice) {
        assertEquals(expectedPrice, pricing.finalPrice(age, true, groupSize),
                "age=" + age + ", groupSize=" + groupSize);
    }

    @Test
    void finalPriceRejectsInvalidAgeForValidGroup() {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(121, false, 1));
    }
}
