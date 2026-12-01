package com.aliexpress.sky.user.manager;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/manager/a;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super("mtop.aliexpress.member.force.login.check", "mtop.aliexpress.member.force.login.check", "1.0", "POST");
        putRequest(CommonConstant.KEY_COUNTRY_CODE, tg0.e.q().g());
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488451914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1488451914", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1316379300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1316379300", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
