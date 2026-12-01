package com.taobao.android.tlog.protocol.model.request.base;

import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LogRequestBase {
    public String appId;
    public String appKey;
    public String appVersion;
    public Map<String, Object> extraInfo;
    public String opCode;
    public UploadTokenInfo tokenInfo;
    public String tokenType;
    public String user;
    public String utdid;
}
