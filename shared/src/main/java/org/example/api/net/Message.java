// Message.java
package org.example.api.net;
public sealed interface Message permits ConnectReq, ConnectResp, ReadyToggle,
        BuildAction, StartMatch, GameSnapshot, LeaderboardReq, LeaderboardResp,
        OfflineUploadReq, OfflineUploadResp, ErrorMsg { }
