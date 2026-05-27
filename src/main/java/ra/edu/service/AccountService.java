package ra.edu.service;

import ra.edu.model.dto.request.AccountRequest;
import ra.edu.model.entity.UserAccount;

public interface AccountService {
    UserAccount createAccount(AccountRequest request);
}