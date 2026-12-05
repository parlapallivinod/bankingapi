package in.rgukt.r081247.bankingapi.controller;

import in.rgukt.r081247.bankingapi.exception.ErrorResponse;
import in.rgukt.r081247.bankingapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;

import jakarta.transaction.Transactional;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.EntityExchangeResult;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
@AutoConfigureRestTestClient
public class CustomerControllerIntegrationTests {
    @LocalServerPort
    private int PORT;

    @Autowired
    private RestTestClient template;

    @Test
    public void testRegisterCustomerNewUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/registration";
        System.out.println("URL: " + url);
        String username = "user02";
        String password = "password02";
        HttpHeaders headers = new HttpHeaders();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<User> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(User.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getUsername()).isEqualTo(username);
        assertThat(response.getResponseBody().getPassword()).isEqualTo(password);
    }

    @Test
    public void testRegisterCustomerExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/registration";
        System.out.println("URL: " + url);
        String username = "user01";
        String password = "password01";
        HttpHeaders headers = new HttpHeaders();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Banking Error");
    }

    @Test
    public void testRegisterCustomerEmptyAttributes() {
        String url = "http://localhost:" + PORT + "/v1/customers/registration";
        System.out.println("URL: " + url);
        String username = "";
        String password = "";
        HttpHeaders headers = new HttpHeaders();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .headers(hrs -> {hrs.addAll(headers);})
                .body(user)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testRegisterCustomerLength4Attributes() {
        String url = "http://localhost:" + PORT + "/v1/customers/registration";
        System.out.println("URL: " + url);
        String username = "abcd";
        String password = "abcd";
        HttpHeaders headers = new HttpHeaders();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testRegisterCustomerLength17Attributes() {
        String url = "http://localhost:" + PORT + "/v1/customers/registration";
        System.out.println("URL: " + url);
        String username = "abcdefghijklmnopq";
        String password = "abcdefghijklmnopq";
        HttpHeaders headers = new HttpHeaders();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testGetCustomerExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user03";
        String password = "password03";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<User> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(User.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().getUsername()).isEqualTo(username);
        assertThat(response.getResponseBody().getPassword()).isEqualTo(password);
    }

    @Test
    public void testGetCustomerNonExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user04";
        String password = "password04";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Object> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Object.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(401);
    }

    @Test
    public void testUpdateUserPasswordExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user05";
        String password = "password05";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(password + "new");

        EntityExchangeResult<User> response = template.put()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(User.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().getUsername()).isEqualTo(username);
        assertThat(response.getResponseBody().getPassword()).isEqualTo(password + "new");
    }

    @Test
    public void testUpdateUserPasswordNonExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user06";
        String password = "password06";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(password + "new");

        EntityExchangeResult<Object> response = template.put()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .exchange()
                .expectBody(Object.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(401);
    }

    @Test
    public void testDeleteUserWithNonZeroBalance() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user07";
        String password = "password07";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<ErrorResponse> response = template.delete()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Banking Error");
    }

    @Test
    public void testDeleteUserNonExistingUser() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user08";
        String password = "password08";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        EntityExchangeResult<Object> response = template.delete()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Object.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(401);
    }

    @Test
    public void testDeleteUserWithZeroBalance() {
        String url = "http://localhost:" + PORT + "/v1/customers";
        System.out.println("URL: " + url);
        String username = "user09";
        String password = "password09";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Object> response = template.delete()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Object.class)
                .returnResult();
        System.out.println("Headers: " + headers);
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(204);
    }
}
