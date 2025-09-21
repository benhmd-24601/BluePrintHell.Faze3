// GameInfoDTO.java
package org.example.api.dto;
public record GameInfoDTO(long spentTimeMillis, int p1Score, int p2Score,
                          double p1LossPct, double p2LossPct) { }
