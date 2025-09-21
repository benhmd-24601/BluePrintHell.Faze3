// PacketDTO.java
package org.example.api.dto;
import org.example.api.enums.PacketType;
import org.example.api.enums.PlayerId;
public record PacketDTO(int id, PacketType packetType, PlayerId owner, Position pos) { }
