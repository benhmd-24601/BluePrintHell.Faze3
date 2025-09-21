// OfflineUploadResp.java
package org.example.api.net;
public record OfflineUploadResp(boolean ok, String reason) implements Message { }
