package org.example.api.codec;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.api.net.Message;

public final class JsonCodec {
    private static final ObjectMapper MAPPER = JsonMapper.builder()
            .addModule(new JavaTimeModule())
            .build();

    private JsonCodec(){}

    public static byte[] write(Message msg) {
        try { return MAPPER.writeValueAsBytes(msg); }
        catch (Exception e) { throw new RuntimeException("encode failed", e); }
    }
    public static Message read(byte[] bytes) {
        try { return MAPPER.readValue(bytes, Message.class); }
        catch (Exception e) { throw new RuntimeException("decode failed", e); }
    }
}
