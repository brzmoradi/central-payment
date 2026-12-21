package ir.tamin.finance.payment.service;

import ir.tamin.portal.model.org.User;

public interface UserService {
    User getUserByUsername(String username);
}
