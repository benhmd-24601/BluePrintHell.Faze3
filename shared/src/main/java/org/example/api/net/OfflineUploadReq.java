// OfflineUploadReq.java
package org.example.api.net;
public record OfflineUploadReq(byte[] payload, byte[] hmac) implements Message { }
