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
        byte[] buf = new byte[1024];
        int n;

        while ((n = request.read(buf)) != -1){

            if (n == 13){
                break;
            }

            value.append(String.valueOf((char) n));

        }

        return value.toString();

    }
    
}
