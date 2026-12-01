package m71;

import android.content.Context;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.traffic.sdk.model.AEGTDdlModel;
import com.aliexpress.traffic.sdk.model.AEGTSetupModel;
import com.alipay.mobile.common.rpc.RpcException;
import com.facebook.internal.p0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.agoo.control.data.BaseDO;
import ng1.k;
import o71.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a extends va0.a<AEGTDdlModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a(String[] strArr) {
        String str;
        super(strArr);
        AEGTSetupModel aEGTSetupModelE = g71.a.c().e();
        Context contextB = g71.a.c().b();
        if (aEGTSetupModelE != null) {
            putRequest("tenant", aEGTSetupModelE.getTenant());
        }
        putRequest("anonId", k.a(contextB));
        putRequest("packageName", contextB.getPackageName());
        JSONObject jSONObject = new JSONObject();
        try {
            p0.M(contextB, jSONObject);
            putRequest("extraInfo", jSONObject.getString("extinfo"));
        } catch (JSONException unused) {
            c.b("DDLRequest", "setAppEventExtendedDeviceInfoParameters error");
        }
        h71.a aVarA = g71.a.c().a();
        if (aVarA != null && aVarA.b() != null) {
            putRequest("accountId", aVarA.b().a());
        }
        if (aVarA != null && aVarA.a() != null) {
            putRequest(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, aVarA.a().e());
            putRequest("adId", aVarA.a().a());
            putRequest("afUid", aVarA.a().b());
        }
        putRequest("url", "");
        putRequest("osVersion", Build.VERSION.RELEASE);
        putRequest("isAuthorized", "true");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432484309")) {
            str = (String) iSurgeon.surgeon$dispatch("432484309", new Object[]{this});
        } else {
            try {
                str = "Android-Traffic-Sdk_" + g71.a.c().d() + "_" + g71.a.c().e().getTenant();
            } catch (Exception unused2) {
                c.b("DDLRequest", "getUserAgent error");
                str = "Android-Traffic-Sdk_" + g71.a.c().d();
            }
        }
        putRequest("userAgent", str);
        putRequest("deviceModel", Build.MODEL);
        putRequest(BaseDO.JSON_DEVICE_ID, ne.a.c(g71.a.c().b()));
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377698706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("377698706", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final int getRetryInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "159335851") ? ((Integer) iSurgeon.surgeon$dispatch("159335851", new Object[]{this})).intValue() : RpcException.ErrorCode.SERVER_UNKNOWERROR;
    }

    public final boolean isEnableCookie() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967384126")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967384126", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isEnableThreadSwitchOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666727721")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-666727721", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139645044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1139645044", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973285212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1973285212", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
