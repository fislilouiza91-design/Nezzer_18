package oc;

import android.text.TextUtils;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import java.util.Map;
import java.util.Properties;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GdmOceanNetScene f15061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lc.a f15063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f15064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ec.f f15066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GdmNetApiImpl f15067g;

    public d(GdmNetApiImpl gdmNetApiImpl, GdmOceanNetScene gdmOceanNetScene, String str, lc.a aVar, String str2, long j10, ec.f fVar) {
        this.f15067g = gdmNetApiImpl;
        this.f15061a = gdmOceanNetScene;
        this.f15062b = str;
        this.f15063c = aVar;
        this.f15064d = str2;
        this.f15065e = j10;
        this.f15066f = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.alibaba.aliexpress.gundam.ocean.netscene.c cVar;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656859660")) {
            iSurgeon.surgeon$dispatch("-656859660", new Object[]{this});
            return;
        }
        try {
            Properties properties = new Properties();
            com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = this.f15061a.rr;
            if (bVar != null && (cVar = bVar.f7836a) != null && (mapB = cVar.b()) != null) {
                for (Map.Entry<String, String> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key != null && value != null) {
                        properties.put(key, value);
                    }
                }
            }
            properties.put(AHECanIUseDataParser.AHE_API_TYPE, GdmNetApiImpl.j(this.f15061a));
            String str = this.f15062b;
            if (x.c(str)) {
                str = "none";
            }
            String strC = GdmNetApiImpl.c(this.f15067g, this.f15063c);
            if (!TextUtils.isEmpty(strC)) {
                properties.put("domain", strC);
            }
            properties.put("gateway", str);
            if (com.aidc.immortal.a.f6249c != null) {
                properties.put("accountId", com.aidc.immortal.a.f6249c);
            }
            if (!GdmNetApiImpl.f7833b) {
                properties.put("childProcess", "1");
                properties.put("process", u.c(com.aidc.immortal.a.f6247a));
            }
            if (!TextUtils.isEmpty(this.f15064d)) {
                properties.put("connectionType", this.f15064d);
            }
            long j10 = this.f15065e;
            if (j10 > -1) {
                properties.put("pageFlashApiNanoTime", String.valueOf(j10));
            }
            try {
                ec.f fVar = this.f15066f;
                if (fVar != null) {
                    this.f15067g.h(properties, fVar);
                    this.f15067g.i(properties, this.f15066f);
                }
            } catch (Throwable unused) {
            }
            sc.d.a(properties, this.f15061a);
            i.d("Network_Start", properties);
        } catch (Throwable th2) {
            l.d("Network.GdmNetApiImpl", th2, new Object[0]);
        }
    }
}
