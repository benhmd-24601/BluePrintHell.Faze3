// PortDTO.java
package org.example.api.dto;
import org.example.api.enums.PortType;
public record PortDTO(int id, int systemId, PortType type, boolean isInput) { }
