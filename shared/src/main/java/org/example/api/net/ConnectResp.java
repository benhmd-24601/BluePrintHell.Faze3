// ConnectResp.java
package org.example.api.net;
public record ConnectResp(boolean ok, String reason, String sessionId) implements Message { }
