package mc;

import android.text.TextUtils;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.MtopStreamRequestLogic;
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
    public final /* synthetic */ GdmOceanNetScene f14711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MtopStreamRequestLogic f14712b;

    public d(MtopStreamRequestLogic mtopStreamRequestLogic, GdmOceanNetScene gdmOceanNetScene) {
        this.f14712b = mtopStreamRequestLogic;
        this.f14711a = gdmOceanNetScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.alibaba.aliexpress.gundam.ocean.netscene.c cVar;
        Map<String, String> mapB;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145927911")) {
            iSurgeon.surgeon$dispatch("-1145927911", new Object[]{this});
            return;
        }
        try {
            Properties properties = new Properties();
            com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = this.f14711a.rr;
            if (bVar != null && (cVar = bVar.f7836a) != null && (mapB = cVar.b()) != null) {
                for (Map.Entry<String, String> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key != null && value != null) {
                        properties.put(key, value);
                    }
                }
            }
            String apiName = this.f14711a.getApiName();
            GdmOceanNetScene gdmOceanNetScene = this.f14711a;
            if (gdmOceanNetScene == null) {
                z10 = false;
            }
            if (z10 && x.f(gdmOceanNetScene.getMtopApiName())) {
                apiName = this.f14711a.getMtopApiName();
            }
            properties.put(AHECanIUseDataParser.AHE_API_TYPE, apiName);
            String str = x.c("mtop") ? "none" : "mtop";
            String strE = MtopStreamRequestLogic.e(this.f14712b);
            if (!TextUtils.isEmpty(strE)) {
                properties.put("domain", strE);
            }
            properties.put("gateway", str);
            if (com.aidc.immortal.a.f6249c != null) {
                properties.put("accountId", com.aidc.immortal.a.f6249c);
            }
            if (!u.a(com.aidc.immortal.a.f6247a)) {
                properties.put("childProcess", "1");
                properties.put("process", u.c(com.aidc.immortal.a.f6247a));
            }
            if (!TextUtils.isEmpty(null)) {
                properties.put("connectionType", null);
            }
            properties.put("streamMode", Boolean.TRUE.toString());
            sc.d.a(properties, this.f14711a);
            i.d("Network_Start", properties);
        } catch (Throwable th2) {
            l.d("Network.MtopStreamRequestLogic", th2, new Object[0]);
        }
    }
}
