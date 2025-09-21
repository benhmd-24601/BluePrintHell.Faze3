// LeaderboardResp.java
package org.example.api.net;
import java.util.List;
public record LeaderboardResp(List<Row> rows) implements Message {
    public record Row(String username, int bestXP, long bestTotalTimeMillis, long bestLevelTimeMillis) { }
}
