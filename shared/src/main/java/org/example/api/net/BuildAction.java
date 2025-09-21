// BuildAction.java
package org.example.api.net;
public record BuildAction(Type type, Integer srcPortId, Integer dstPortId, Integer wireId) implements Message {
    public enum Type { ADD_WIRE, REMOVE_WIRE }
}
