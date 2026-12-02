package com.ohgiraffers.section05.adapter.example;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Application3 {

    public static void main(String[] args) throws IOException {

        /*
         * JDK 안의 어댑터: InputStreamReader
         *     InputStream은 바이트를 읽고, Reader는 글자를 읽는다.
         *     InputStreamReader는 바이트를 읽는 객체를 받아 글자를 읽는 모양(Reader)으로 맞춰 준다.
         *     키보드 입력 new InputStreamReader(System.in)과 같은 모양이다. 여기서는 키보드 대신 바이트 배열을 읽는다.
         * */
        byte[] bytes = "가".getBytes(StandardCharsets.UTF_8);
        System.out.println("바이트 수: " + bytes.length);

        InputStreamReader reader = new InputStreamReader(new ByteArrayInputStream(bytes), StandardCharsets.UTF_8);
        int letter = reader.read();
        reader.close();

        System.out.println("읽은 글자: " + (char) letter);
    }
}