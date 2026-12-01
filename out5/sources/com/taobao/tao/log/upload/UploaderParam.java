package com.taobao.tao.log.upload;

import android.content.Context;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UploaderParam extends CommandInfo {
    public Map<String, String> params;
    public Context context = null;
    public String appVersion = null;
    public String logFilePathTmp = null;
    public String fileContentType = null;

    public void build(CommandInfo commandInfo) {
        if (commandInfo != null) {
            ((CommandInfo) this).appKey = commandInfo.appKey;
            ((CommandInfo) this).appId = commandInfo.appId;
            ((CommandInfo) this).userId = commandInfo.userId;
            ((CommandInfo) this).serviceId = commandInfo.serviceId;
            ((CommandInfo) this).requestId = commandInfo.requestId;
            ((CommandInfo) this).replyId = commandInfo.replyId;
            ((CommandInfo) this).sessionId = commandInfo.sessionId;
            ((CommandInfo) this).replyCode = commandInfo.replyCode;
            ((CommandInfo) this).replyMessage = commandInfo.replyMessage;
            ((CommandInfo) this).opCode = commandInfo.opCode;
            ((CommandInfo) this).data = commandInfo.data;
        }
    }
}
