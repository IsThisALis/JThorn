package com.isthisalis.jthorn.core;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;


import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.isthisalis.jthorn.lang.Token;

public class LexerTest {
    
    private final String codeExample = """
            fn main() {
            x = 1
            if (x == 1) {
                print("x == 1")
            } else {
                print("x != 1")
              }
            }
            """;
    private static final Logger logger = LoggerFactory.getLogger("LexerTest");

    @Test
    void testTokenize() {
        Lexer lexer = new Lexer();
        List<Token> tokens = lexer.tokenize(codeExample);
        assertNotNull(tokens);

        for (Token token : tokens) {
            logger.debug(token.toString());
        }
    }
}
