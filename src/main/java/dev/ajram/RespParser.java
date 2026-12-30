package dev.ajram;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

public class RespParser {

    private final InputStream request;

    public RespParser(InputStream request){
        this.request = request;
    }


    public String parse() throws IOException{

        PushbackInputStream pb = new PushbackInputStream(request, 1);
        int first = pb.read();

        if (first == '+'){

            return handleSimpleString();

        }

        return null;

    }

    private String handleSimpleString() throws IOException{

        StringBuilder value = new StringBuilder();
        int n;

        while ((n = request.read()) != -1){

            if (n == 10){
                break;
            }
            if (n == -1){
                throw new IOException("message cut off");
            }

            value.append(String.valueOf((char) n));

        }

        return value.toString();

    }
    
}
