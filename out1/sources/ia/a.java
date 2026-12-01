package ia;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.device.UTDevice;
import java.util.HashMap;
import java.util.Map;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<T extends w9.b> extends y9.b<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap f14008q = new HashMap();

    public void M(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225524361")) {
            iSurgeon.surgeon$dispatch("1225524361", new Object[]{this, map});
        } else {
            map.put("ttid", wa0.a.b());
            map.put("utd_id", UTDevice.getUtdid(com.aidc.immortal.a.f6247a));
        }
    }

    public void N(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407305690")) {
            iSurgeon.surgeon$dispatch("1407305690", new Object[]{this, map});
        }
    }

    public void O(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66047100")) {
            iSurgeon.surgeon$dispatch("66047100", new Object[]{this, map});
        } else {
            map.put("page", String.valueOf(t().getNextPageNum()));
            map.put("pageSize", String.valueOf(r()));
        }
    }

    public void P(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892803493")) {
            iSurgeon.surgeon$dispatch("-1892803493", new Object[]{this, map});
        }
    }

    @Override // y9.b
    @NonNull
    public Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026509645")) {
            return (Map) iSurgeon.surgeon$dispatch("1026509645", new Object[]{this});
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        O(map2);
        N(map2);
        M(map);
        map2.putAll(this.f14008q);
        P(map2);
        map.put("params", JSON.toJSONString(map2));
        return map;
    }

    @Override // y9.b
    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833733188")) {
        }
    }
}
