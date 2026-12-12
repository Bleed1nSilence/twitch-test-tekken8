package ru.bulgakov.booking;

import com.sun.source.doctree.SeeTree;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.bulgakov.booking.dto.AuthRequest;
import ru.bulgakov.booking.dto.AuthResponse;
import ru.bulgakov.booking.dto.CreateBookingDTO;
import ru.bulgakov.booking.dto.CreateBookingResponse;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BookingTest {
    private static final String BOOKING_URL = "https://restful-booker.herokuapp.com";

    @BeforeAll
    static void setUp() {
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        RestAssured.filters(new AllureRestAssured());
    }

    @Test
    void authTest() {
        String user = "admin";
        String password = "password123";

        AuthResponse resp = given()
                .contentType(ContentType.JSON)
                .body(new AuthRequest(user, password))
                .post(BOOKING_URL + "/auth")
                .then()
                .statusCode(200)
                .extract().as(AuthResponse.class);

        assertThat(resp.getToken()).isNotNull();
    }

    @Test
    void createBookingTest() {
        CreateBookingResponse resp = given()
                .contentType(ContentType.JSON)
                .body(buildBookingRequest())
                .post(BOOKING_URL + "/booking")
                .then()
                .statusCode(200)
                .extract().as(CreateBookingResponse.class);

        assertThat(resp.getBookingid()).isNotNull();
        assertThat(resp.getBooking().getTotalprice()).isEqualTo(1000);
        assertThat(resp.getBooking().getBookingdates().getCheckin()).isEqualTo("2026-01-01");
        assertThat(resp.getBooking().getDepositpaid()).isFalse();
    }

    private static CreateBookingDTO bookingRequest(String name) {
        CreateBookingDTO booking = new CreateBookingDTO();
        booking.setFirstname("Barack");
        booking.setLastname("Obama");
        booking.setTotalprice(1000);
        booking.setDepositpaid(false);
        booking.setBookingdates(new CreateBookingDTO.BookingDates("2026-01-01", "2027-01-01"));
        booking.setAdditionalneeds("newspaper");

        return booking;
    }

    private static CreateBookingDTO buildBookingRequest() {
        return CreateBookingDTO.builder()
                .firstname("Barack")
                .lastname("Obama")
                .totalprice(1000)
                .depositpaid(false)
                .bookingdates(CreateBookingDTO.BookingDates.builder()
                                                                 .checkin("2026-01-01")
                                                                 .checkout("2027-01-01")
                                                                 .build())
                .additionalneeds("newspaper")
                        .build();
    }

    static Stream<Arguments> invalidAuthData() {
        return Stream.of(
                Arguments.of(new AuthRequest("admin", "wrongpass"), "неверный пароль"),
                Arguments.of(new AuthRequest("wronguser", "password123"), "неверный логин"),
                Arguments.of(new AuthRequest("admin", ""), "пустой пароль"),
                Arguments.of(new AuthRequest("", "password123"), "пустой логин"),
                Arguments.of(new AuthRequest(), "пустое body")
        );
    }

    @ParameterizedTest(name = "Негативный auth: {1}")
    @MethodSource("invalidAuthData")
    void authNegativeTest(AuthRequest request, String description) {
        AuthResponse resp = given()
                .contentType(ContentType.JSON)
                .body(request)
                .post(BOOKING_URL + "/auth")
                .then()
                .statusCode(200)
                .body("token", nullValue())
                .extract().as(AuthResponse.class);

        assertThat(resp.getToken()).isNull();
    }

    @Test
    void authWithoutBodyTest() {
        AuthResponse resp = given()
                .contentType(ContentType.JSON)
                .post(BOOKING_URL + "/auth")
                .then()
                .statusCode(200)
                .extract().as(AuthResponse.class);

        assertThat(resp.getToken()).isNull();
    }

    @Test
    void createBookingWithoutFirstnameTest() {
        CreateBookingDTO request = CreateBookingDTO.builder()
                .lastname("Obama")
                .totalprice(1000)
                .depositpaid(false)
                .bookingdates(CreateBookingDTO.BookingDates.builder()
                        .checkin("2026-01-01")
                        .checkout("2027-01-01")
                        .build())
                .build();

                given()
                        .contentType(ContentType.JSON)
                        .body(request)
                        .post(BOOKING_URL + "/booking")
                        .then()
                        .statusCode(anyOf(is(400), is(500)));
    }

    @Test
    void createBookingWithoutLastNameTest() {
        CreateBookingDTO request = CreateBookingDTO.builder()
                .firstname("Barack")
                .totalprice(1000)
                .depositpaid(false)
                .bookingdates(CreateBookingDTO.BookingDates.builder()
                        .checkin("2026-01-01")
                        .checkout("2027-01-01")
                        .build())
                .build();

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .post(BOOKING_URL + "/booking")
                .then()
                .statusCode(anyOf(is(400), is(500)));
    }

    @Test
    void createBookingWithNegativePriceTest() {
        CreateBookingDTO request = CreateBookingDTO.builder()
                .firstname("Barack")
                .lastname("Obama")
                .totalprice(-500)
                .depositpaid(false)
                .bookingdates(CreateBookingDTO.BookingDates.builder()
                        .checkin("2026-01-01")
                        .checkout("2027-01-01")
                        .build())
                .build();

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .post(BOOKING_URL + "/booking")
                .then()
                .statusCode(anyOf(is(200), is(400), is(500)));
    }
}
