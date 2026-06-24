package com.pranav.bfhl_api.service;
import com.pranav.bfhl_api.dto.RequestDTO;
import com.pranav.bfhl_api.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> even = new ArrayList<>();
        List<String> odd = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;

        StringBuilder alphaConcat = new StringBuilder();

        for(String item : request.getData()) {

            if(item.matches("\\d+")) {

                long num = Long.parseLong(item);

                sum += num;

                if(num % 2 == 0)
                    even.add(item);
                else
                    odd.add(item);

            }

            else if(item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                alphaConcat.append(item);

            }

            else {

                special.add(item);

            }
        }

        String concatString =
                alternatingCaps(
                        alphaConcat.reverse().toString()
                );

        return ResponseDTO.builder()
                .is_success(true)
                .user_id("vedik_gandhi_26082005")
                .email("vedik0998.be23@chitkara.edu.in")
                .roll_number("2310990998")
                .odd_numbers(odd)
                .even_numbers(even)
                .alphabets(alphabets)
                .special_characters(special)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private String alternatingCaps(String str) {

        StringBuilder result = new StringBuilder();

        for(int i=0;i<str.length();i++) {

            if(i % 2 == 0)
                result.append(Character.toUpperCase(str.charAt(i)));
            else
                result.append(Character.toLowerCase(str.charAt(i)));
        }

        return result.toString();
    }
}