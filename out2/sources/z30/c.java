package z30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        super("mtop.aliexpress.usertouch.houyi.launchRule.runtime.pull", "mtop.aliexpress.usertouch.houyi.launchRule.runtime.pull", "2.0", NetType.POST);
        putRequest("appVersion", wa0.b.c());
        putRequest("clientType", "android");
        putRequest("shipToCountry", tg0.e.q().g());
        putRequest("currency", bb0.b.j().getAppCurrencyCode());
        putRequest("deviceId", ne.a.c(com.aidc.immortal.a.a));
        putRequest("lang", LanguageUtil.getAppLanguage());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309254967")) {
            iSurgeon.surgeon$dispatch("309254967", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("activityId", str);
        }
    }

    public final void c(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795899565")) {
            iSurgeon.surgeon$dispatch("-795899565", new Object[]{this, map});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.get("positionExtKey") == null) {
            jSONObject.put("detailParam", map);
        } else {
            jSONObject.put(map.get("positionExtKey"), map);
        }
        putRequest(LoginRefererHolder.EXT_PARAM, jSONObject.toJSONString());
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194379460")) {
            iSurgeon.surgeon$dispatch("-194379460", new Object[]{this, str});
        } else {
            putRequest(LoginRefererHolder.EXT_PARAM, str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364471293")) {
            iSurgeon.surgeon$dispatch("1364471293", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest(LoginRefererHolder.LOGIN_REFERER, str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328936925")) {
            iSurgeon.surgeon$dispatch("1328936925", new Object[]{this, str});
        } else {
            putRequest("positionId", str);
        }
    }
}
