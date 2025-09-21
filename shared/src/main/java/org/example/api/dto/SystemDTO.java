// SystemDTO.java
package org.example.api.dto;
import org.example.api.enums.SystemType;
import java.util.List;
public record SystemDTO(int id, SystemType systemType,
                        List<PortDTO> inputPorts, List<PortDTO> outputPorts,
                        Position pos) { }
