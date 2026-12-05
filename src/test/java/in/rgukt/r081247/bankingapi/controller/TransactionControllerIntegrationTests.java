package in.rgukt.r081247.bankingapi.controller;

import in.rgukt.r081247.bankingapi.exception.ErrorResponse;
import in.rgukt.r081247.bankingapi.model.Transaction;
import in.rgukt.r081247.bankingapi.model.User;
import in.rgukt.r081247.bankingapi.model.TransactionStatus;
import in.rgukt.r081247.bankingapi.model.TransactionType;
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

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
@AutoConfigureRestTestClient
public class TransactionControllerIntegrationTests {
    @LocalServerPort
    private int PORT;

    @Autowired
    private RestTestClient template;

    @Test
    public void testPerformTransactionInvalidUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user10";
        String password = "password10";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.DEPOSIT);

        Exception exception = assertThrows(Exception.class, () -> {

            EntityExchangeResult<Transaction> response = template.post()
                    .uri(url)
                    .headers(hrs -> {hrs.addAll(headers);})
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(transaction)
                    .exchange()
                    .expectBody(Transaction.class)
                    .returnResult();
            System.out.println("Response Status: " + response.getStatus().value());
            System.out.println("Response Body: " + response.getResponseBody());
        });
        System.out.println("Exception: " + exception);
        assertThat(exception).isNotNull();
    }

    @Test
    public void testPerformTransactionZeroAmount() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(0L);
        transaction.setType(TransactionType.DEPOSIT);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testPerformTransactionNegativeAmount() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(-100L);
        transaction.setType(TransactionType.DEPOSIT);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testPerformTransactionInvalidTransactionType() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(null);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Request Parameters Validation Error");
    }

    @Test
    public void testPerformTransactionDepositValidUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.DEPOSIT);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.SUCCESS);
    }

    @Test
    public void testPerformTransactionDepositValidToUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.DEPOSIT);
        User toUser = new User();
        toUser.setUsername("user12");
        transaction.setToUser(toUser);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.SUCCESS);
    }

    @Test
    public void testPerformTransactionDepositInvalidToUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.DEPOSIT);
        User toUser = new User();
        toUser.setUsername("user10");
        transaction.setToUser(toUser);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Banking Error");
    }

    @Test
    public void testPerformTransactionWithdrawValidUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.WITHDRAW);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.SUCCESS);
    }

    @Test
    public void testPerformTransactionWithdrawInvalidAmount() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100000L);
        transaction.setType(TransactionType.WITHDRAW);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.FAILURE);
    }

    @Test
    public void testPerformTransactionTransferValidToUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.TRANSFER);
        User toUser = new User();
        toUser.setUsername("user12");
        transaction.setToUser(toUser);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.SUCCESS);
    }

    @Test
    public void testPerformTransactionTransferInvalidAmount() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100000L);
        transaction.setType(TransactionType.TRANSFER);
        User toUser = new User();
        toUser.setUsername("user12");
        transaction.setToUser(toUser);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(201);
        assertThat(response.getResponseBody().getStatus()).isEqualTo(TransactionStatus.FAILURE);
    }

    @Test
    public void testPerformTransactionTransferInvalidToUser() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.TRANSFER);
        User toUser = new User();
        toUser.setUsername("user10");
        transaction.setToUser(toUser);

        EntityExchangeResult<Transaction> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(Transaction.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Banking Error");
    }

    @Test
    public void testPerformTransactionTransferToUserYourself() {
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user11";
        String password = "password11";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        Transaction transaction = new Transaction();
        transaction.setAmount(100L);
        transaction.setType(TransactionType.TRANSFER);
        User toUser = new User();
        toUser.setUsername(username);
        transaction.setToUser(toUser);

        EntityExchangeResult<ErrorResponse> response = template.post()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .contentType(MediaType.APPLICATION_JSON)
                .body(transaction)
                .exchange()
                .expectBody(ErrorResponse.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());
        assertThat(response.getStatus().value()).isEqualTo(400);
        assertThat(response.getResponseBody().getMessage()).isEqualTo("Banking Error");
    }

    @Test
    public void testGetTransactionsInvalidUser() {
        System.out.println("testGetTransactionsInvalidUser()");
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user13";
        String password = "password13";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Object> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Object.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(401);
    }

    @Test
    public void testGetTransactionsValidUser1() {
        System.out.println("testGetTransactionsValidUser1()");
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user14";
        String password = "password14";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Map> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Map.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().get("totalTransactions")).isEqualTo(3);
        assertThat(response.getResponseBody().get("pageSize")).isEqualTo(10);
        assertThat(response.getResponseBody().get("totalPages")).isEqualTo(1);
        assertThat(response.getResponseBody().get("pageNumber")).isEqualTo(0);
        assertThat(response.getResponseBody().get("numberOfTransactions")).isEqualTo(3);
    }

    @Test
    public void testGetTransactionsValidUser1PageSize2() {
        System.out.println("testGetTransactionsValidUser1PageSize2()");
        String url = "http://localhost:" + PORT + "/v1/customers/transactions?pageSize=2";
        System.out.println("URL: " + url);
        String username = "user14";
        String password = "password14";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Map> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Map.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().get("totalTransactions")).isEqualTo(3);
        assertThat(response.getResponseBody().get("pageSize")).isEqualTo(2);
        assertThat(response.getResponseBody().get("totalPages")).isEqualTo(2);
        assertThat(response.getResponseBody().get("pageNumber")).isEqualTo(0);
        assertThat(response.getResponseBody().get("numberOfTransactions")).isEqualTo(2);
    }

    @Test
    public void testGetTransactionsValidUser1PageSize2PageNumber1() {
        System.out.println("testGetTransactionsValidUser1PageSize2PageNumber1()");
        String url = "http://localhost:" + PORT + "/v1/customers/transactions?pageSize=2&pageNumber=1";
        System.out.println("URL: " + url);
        String username = "user14";
        String password = "password14";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Map> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Map.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().get("totalTransactions")).isEqualTo(3);
        assertThat(response.getResponseBody().get("pageSize")).isEqualTo(2);
        assertThat(response.getResponseBody().get("totalPages")).isEqualTo(2);
        assertThat(response.getResponseBody().get("pageNumber")).isEqualTo(1);
        assertThat(response.getResponseBody().get("numberOfTransactions")).isEqualTo(1);
    }

    @Test
    public void testGetTransactionsValidUser2() {
        System.out.println("testGetTransactionsValidUser2()");
        String url = "http://localhost:" + PORT + "/v1/customers/transactions";
        System.out.println("URL: " + url);
        String username = "user15";
        String password = "password15";
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);

        EntityExchangeResult<Map> response = template.get()
                .uri(url)
                .headers(hrs -> {hrs.addAll(headers);})
                .exchange()
                .expectBody(Map.class)
                .returnResult();
        System.out.println("Response Status: " + response.getStatus().value());
        System.out.println("Response Body: " + response.getResponseBody());

        assertThat(response.getStatus().value()).isEqualTo(200);
        assertThat(response.getResponseBody().get("totalTransactions")).isEqualTo(1);
        assertThat(response.getResponseBody().get("pageSize")).isEqualTo(10);
        assertThat(response.getResponseBody().get("totalPages")).isEqualTo(1);
        assertThat(response.getResponseBody().get("pageNumber")).isEqualTo(0);
        assertThat(response.getResponseBody().get("numberOfTransactions")).isEqualTo(1);
    }
}
