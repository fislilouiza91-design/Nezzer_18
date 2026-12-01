package sc;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GdmOceanNetScene f15802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f15803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f15804c;

        public a(GdmOceanNetScene gdmOceanNetScene, String str, Map map) {
            this.f15802a = gdmOceanNetScene;
            this.f15803b = str;
            this.f15804c = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String strA;
            tx1.a.b bVar;
            GdmNetConfig gdmNetConfigE;
            String str = this.f15803b;
            GdmOceanNetScene gdmOceanNetScene = this.f15802a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-644909542")) {
                iSurgeon.surgeon$dispatch("-644909542", new Object[]{this});
                return;
            }
            try {
                if (y51.c.b().a().isDebug()) {
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(gdmOceanNetScene.getReqId());
                    sb2.append("] mtophost: ");
                    try {
                        tx1.a aVarA = mtopsdk.mtop.intf.e.a("INNER");
                        strA = (aVarA == null || (bVar = aVarA.F) == null || (gdmNetConfigE = GdmNetConfig.e()) == null) ? CodeInputView.EMPTY_TEXT : bVar.a(gdmNetConfigE.i());
                    } catch (Throwable th2) {
                        l.d("MtopSettingExt", th2, new Object[0]);
                    }
                    sb2.append(strA);
                    sb2.append(" mtopApi: ");
                    sb2.append(str);
                    l.e("Network.mtop", sb2.toString(), new Object[0]);
                }
            } catch (Throwable unused) {
            }
            try {
                l.e("Network.mtop", "[" + gdmOceanNetScene.getReqId() + "] mtopApi " + str, new Object[0]);
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(gdmOceanNetScene.getReqId());
                sb3.append("] param begin:=====================");
                l.e("Network.mtop", sb3.toString(), new Object[0]);
                Map map = this.f15804c;
                if (map != null) {
                    for (String str2 : map.keySet()) {
                        l.e("Network.mtop", "[" + gdmOceanNetScene.getReqId() + "]     " + str2 + ":  " + ((String) map.get(str2)), new Object[0]);
                    }
                }
                l.e("Network.mtop", "[" + gdmOceanNetScene.getReqId() + "] param end:=====================", new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public static void a(GdmOceanNetScene gdmOceanNetScene, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304676465")) {
            iSurgeon.surgeon$dispatch("304676465", new Object[]{gdmOceanNetScene, map});
        } else {
            com.alibaba.aliexpress.gundam.ocean.a.a().b(new a(gdmOceanNetScene, gdmOceanNetScene.getMtopApiName(), map));
        }
    }
}
