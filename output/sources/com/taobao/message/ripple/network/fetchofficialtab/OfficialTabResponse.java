package com.taobao.message.ripple.network.fetchofficialtab;

import androidx.annotation.Keep;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class OfficialTabResponse {
    public int accountType;
    public Map<String, String> ext;
    public String icon;
    public int namespace;
    public String publicAccountId;
    public String schemaDesc;
    public String schemaName;
    public int schemaOrder;
    public String schemaUserSessionViewId;
    public int sessionType;
    public int status;
    public List<OfficialTabResponse> subPublicAccountSchemaList;
    public boolean subscribeBindPush;
    public String subscribeLevel;
}
