package com.taobao.message.ripple.network.fetchofficialtab;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.network.IMMtopRequest;
import com.taobao.message.kit.util.Env;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialTabRequest extends IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    public String userAccountId;
    public String userAccountType;

    public FetchOfficialTabRequest(@NonNull String str) {
        super(str);
        this.accessKey = Env.getMtopAccessKey();
        this.accessToken = Env.getMtopAccessToken();
    }

    @Override // com.taobao.message.kit.network.IMMtopRequest
    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553104220")) {
            return (Map) iSurgeon.surgeon$dispatch("-553104220", new Object[]{this});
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
        return params;
    }
}
