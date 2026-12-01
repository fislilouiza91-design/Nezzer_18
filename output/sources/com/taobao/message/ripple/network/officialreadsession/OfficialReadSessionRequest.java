package com.taobao.message.ripple.network.officialreadsession;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.network.IMMtopRequest;
import com.taobao.message.kit.util.Env;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialReadSessionRequest extends IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    public String fromAccountId;
    public String fromAccountType;
    public String sessionViewId;
    public Long timestamp;

    public OfficialReadSessionRequest(@NonNull String str) {
        super(str);
        this.accessKey = Env.getMtopAccessKey();
        this.accessToken = Env.getMtopAccessToken();
    }

    @Override // com.taobao.message.kit.network.IMMtopRequest
    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954904022")) {
            return (Map) iSurgeon.surgeon$dispatch("1954904022", new Object[]{this});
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
        String str3 = this.sessionViewId;
        if (str3 != null) {
            params.put("sessionViewId", str3);
        }
        String str4 = this.fromAccountType;
        if (str4 != null) {
            params.put("fromAccountType", str4);
        }
        String str5 = this.fromAccountId;
        if (str5 != null) {
            params.put("fromAccountId", str5);
        }
        Long l12 = this.timestamp;
        if (l12 != null) {
            params.put("timestamp", l12);
        }
        return params;
    }
}
