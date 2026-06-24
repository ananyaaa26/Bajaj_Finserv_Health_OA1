package com.ananya.bfhl.service;

import com.ananya.bfhl.dto.BfhlRequest;
import com.ananya.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder allAlphabetChars = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                long num = Long.parseLong(item);

                sum += num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allAlphabetChars.append(item);

            } else {

                specialCharacters.add(item);
            }
        }

        String concatString =
                createAlternatingCaps(allAlphabetChars.reverse().toString());

        return BfhlResponse.builder()
                .success(true)
                .user_id("ananya_tuli_26112004")
                .email("ananya1690.be23@chitkara.edu.in")
                .roll_number("2310991690")
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private String createAlternatingCaps(String input) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {

            char ch = Character.toLowerCase(input.charAt(i));

            if (i % 2 == 0) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}