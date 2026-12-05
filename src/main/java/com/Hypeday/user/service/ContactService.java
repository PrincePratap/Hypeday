package com.Hypeday.user.service;

import com.Hypeday.common.ApiException;
import com.Hypeday.common.util.PhoneNumbers;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.entity.UserContact;
import com.Hypeday.user.repository.UserContactRepository;
import com.Hypeday.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final UserContactRepository contactRepository;
    private final UserRepository userRepository;

    @Transactional
    public int sync(Long userId, List<String> rawPhones) {
        User me = userRepository.getReferenceById(userId);

        // clean + remove duplicates + skip junk numbers
        Set<String> phones = new HashSet<>();
        for (String raw : rawPhones) {
            try {
                phones.add(PhoneNumbers.normalizeIndian(raw));
            } catch (ApiException e) {
                // landline, foreign or broken number → just skip it
            }
        }

        contactRepository.deleteAllByOwnerId(userId);   // replace the old list
        List<UserContact> rows = phones.stream()
                .map(p -> new UserContact(me, p))
                .toList();
        contactRepository.saveAll(rows);
        return rows.size();
    }
}