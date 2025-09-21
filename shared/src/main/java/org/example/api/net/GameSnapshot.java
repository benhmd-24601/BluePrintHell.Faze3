// GameSnapshot.java
package org.example.api.net;
import java.util.List;
import org.example.api.dto.*;
public record GameSnapshot(List<SystemDTO> systems, List<WireDTO> wires,
                           List<PacketDTO> packets, GameInfoDTO info) implements Message { }
