package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.AccountRequest;
import ra.edu.model.entity.User;
import ra.edu.model.entity.UserAccount;
import ra.edu.repository.UserAccountRepository;
import ra.edu.repository.UserRepository;
import ra.edu.service.AccountService;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @Override
    public UserAccount createAccount(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {

                    log.warn("{} - {} - {}",
                            "SYSTEM",
                            "Create Account",
                            "Không tìm thấy user");

                    return new RuntimeException("User không tồn tại");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        log.info("{} - {} - {}",
                "SYSTEM",
                "Create Account",
                "Tạo tài khoản thành công");

        return accountRepository.save(account);
    }
}