// ConnectReq.java
package org.example.api.net;
public record ConnectReq(String username, String clientVersion) implements Message { }
