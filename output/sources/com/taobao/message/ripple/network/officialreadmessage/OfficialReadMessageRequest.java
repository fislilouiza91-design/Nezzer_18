package com.taobao.message.ripple.network.officialreadmessage;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.network.IMMtopRequest;
import com.taobao.message.kit.util.Env;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialReadMessageRequest extends IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    public String messageId;
    public List<String> messageIdList;
    public Boolean readAllSessionMessage;
    public String sessionViewId;
    public String subSessionViewId;
    public Long timestamp;
    public String userAccountId;
    public String userAccountType;

    public OfficialReadMessageRequest(@NonNull String str) {
        super(str);
        this.accessKey = Env.getMtopAccessKey();
        this.accessToken = Env.getMtopAccessToken();
    }

    @Override // com.taobao.message.kit.network.IMMtopRequest
    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907438644")) {
            return (Map) iSurgeon.surgeon$dispatch("1907438644", new Object[]{this});
        }
        Map<String, Object> params = super.getParams();
        String str = this.accessKey;
        if (str != null) {
            params.put("accessKey", str);
        }
        String str2 = this.accessToken;
        if (str2 != null) {
            params.put(CommonConstant.KEY_ACCESS_TOKEN, str2);
        }
        String str3 = this.userAccountType;
        if (str3 != null) {
            params.put("userAccountType", str3);
        }
        String str4 = this.userAccountId;
        if (str4 != null) {
            params.put("userAccountId", str4);
        }
        String str5 = this.sessionViewId;
        if (str5 != null) {
            params.put("sessionViewId", str5);
        }
        String str6 = this.subSessionViewId;
        if (str6 != null) {
            params.put("subSessionViewId", str6);
        }
        String str7 = this.messageId;
        if (str7 != null) {
            params.put("messageId", str7);
        }
        List<String> list = this.messageIdList;
        if (list != null) {
            params.put("messageIdList", list);
        }
        Boolean bool = this.readAllSessionMessage;
        if (bool != null) {
            params.put("readAllSessionMessage", bool);
        }
        Long l12 = this.timestamp;
        if (l12 != null) {
            params.put("timestamp", l12);
        }
        return params;
    }
}
