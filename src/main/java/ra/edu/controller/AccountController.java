package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.AccountRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.UserAccount;
import ra.edu.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<UserAccount>>
    createAccount(
            @Valid @RequestBody AccountRequest request
    ) {

        log.info("{} - {} - {}",
                "SYSTEM",
                "POST /api/accounts",
                "Tạo account");

        return new ResponseEntity<>(

                new ApiDataResponse<>(

                        true,
                        "Tạo tài khoản thành công",
                        accountService.createAccount(request),
                        null,
                        HttpStatus.CREATED
                ),

                HttpStatus.CREATED
        );
    }
}