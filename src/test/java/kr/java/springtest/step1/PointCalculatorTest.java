package kr.java.springtest.step1;

import kr.java.springtest.util.PointCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PointCalculatorTest {
    private PointCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PointCalculator();
    }

    @Test
    @DisplayName("BRONZE 등급은 1% 적립된다")
    void earnPoint_bronze() {
        //Given : 조건
        int paymentAmount = 10_100;
        String grade = "BRONZE";
        //When : 실행
        int earnPoint = calculator.calculateEarnPoint(paymentAmount, grade);
        //Then : 결과
        assertThat(earnPoint).isEqualTo(100);
    }
}


