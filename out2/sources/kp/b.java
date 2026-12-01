package kp;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements zq.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ d c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ HashMap e;

    public b(String str, long j, d dVar, Long l, HashMap map) {
        this.a = str;
        this.b = j;
        this.c = dVar;
        this.d = l;
        this.e = map;
    }

    @Override // zq.a
    public final void a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762162362")) {
            iSurgeon.surgeon$dispatch("1762162362", new Object[]{this, jSONObject});
            return;
        }
        StringBuilder sb = new StringBuilder("endRender real end request ");
        String str = this.a;
        sb.append(str);
        sb.append(": ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.b;
        sb.append(jCurrentTimeMillis - j);
        sb.append(" ms");
        com.aliexpress.adc.utils.d.f(sb.toString());
        d dVar = this.c;
        dVar.b.remove(str);
        JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        if (jSONObject2.getString("response") == null) {
            d.g(dVar, str);
            return;
        }
        JSONObject object = JSON.parseObject(jSONObject2.getString("response"));
        StringBuilder sbA = androidx.appcompat.view.a.a("endRender real end request and parser ", str, " : ");
        sbA.append(System.currentTimeMillis() - j);
        sbA.append(" ms");
        com.aliexpress.adc.utils.d.f(sbA.toString());
        i.e(object, AHEWrapperView.DATA);
        cr.a aVar = new cr.a(jSONObject2, object, this.d, System.currentTimeMillis(), this.b, this.e);
        dVar.a.put(str, aVar);
        d.h(dVar, str, aVar);
    }
}
