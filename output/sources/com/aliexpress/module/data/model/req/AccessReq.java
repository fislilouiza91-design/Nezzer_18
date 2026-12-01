package com.aliexpress.module.data.model.req;

import androidx.collection.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.util.Env;
import java.util.Map;
import kotlin.Metadata;
import nm1.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/data/model/req/AccessReq;", "Lnm1/b;", "<init>", "()V", "", "", "getParams", "()Ljava/util/Map;", "accessKey", "Ljava/lang/String;", CommonConstant.KEY_ACCESS_TOKEN, "m-message_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AccessReq implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String accessKey = Env.getMtopAccessKey();

    @Nullable
    private final String accessToken = Env.getMtopAccessToken();

    @Override // nm1.b
    @NotNull
    public Map<String, String> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007291187")) {
            return (Map) iSurgeon.surgeon$dispatch("1007291187", new Object[]{this});
        }
        a aVar = new a();
        String str = this.accessKey;
        if (str != null) {
            aVar.put("accessKey", str);
        }
        String str2 = this.accessToken;
        if (str2 != null) {
            aVar.put(CommonConstant.KEY_ACCESS_TOKEN, str2);
        }
        return aVar;
    }
}
