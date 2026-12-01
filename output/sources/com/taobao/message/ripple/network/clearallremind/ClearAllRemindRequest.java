package com.taobao.message.ripple.network.clearallremind;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.network.IMMtopRequest;
import com.taobao.message.kit.util.Env;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ClearAllRemindRequest extends IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;

    public ClearAllRemindRequest(@NonNull String str) {
        super(str);
        this.accessKey = Env.getMtopAccessKey();
        this.accessToken = Env.getMtopAccessToken();
    }

    @Override // com.taobao.message.kit.network.IMMtopRequest
    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521131524")) {
            return (Map) iSurgeon.surgeon$dispatch("521131524", new Object[]{this});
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
        return params;
    }
}
