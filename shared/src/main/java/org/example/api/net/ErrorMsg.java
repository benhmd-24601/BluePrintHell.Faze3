// ErrorMsg.java
package org.example.api.net;
public record ErrorMsg(String code, String message) implements Message { }
