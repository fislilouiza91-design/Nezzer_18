package j90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import kotlin.Metadata;
import tg0.k;
import ug0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lj90/b;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(a.a.a());
        City cityA = tg0.b.c().a();
        String str = cityA != null ? cityA.code : null;
        String str2 = InitSecurityBridge.BLANK_STRING;
        putRequest("city", str == null ? InitSecurityBridge.BLANK_STRING : str);
        Province provinceB = k.a().b();
        String str3 = provinceB != null ? provinceB.code : null;
        putRequest("province", str3 != null ? str3 : str2);
        putRequest("clientType", "android");
        putRequest("terminalType", "APP");
        putRequest("timeZone", j.f());
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523987564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1523987564", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858399438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1858399438", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967384806")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967384806", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
