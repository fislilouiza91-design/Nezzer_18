package bc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final f a = new f();
    public static boolean b = true;
    public static boolean c = false;
    public static boolean d = true;

    static {
        g gVar = g.d;
        b = gVar.a("snapshotSupportGif", true);
        c = gVar.a("snapshotSkipCountDown", false);
        d = gVar.a("snapshotAsyncCallback", true);
        zg0.a.c("ae_android_ahe_switch", new e());
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237329059")) {
            iSurgeon.surgeon$dispatch("-1237329059", new Object[]{str, map});
            return;
        }
        if (map != null) {
            f fVar = a;
            boolean z = "true".equals(map.get("snapshotSupportGif")) || map.get("snapshotSupportGif") == null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-996453037")) {
                iSurgeon2.surgeon$dispatch("-996453037", new Object[]{fVar, Boolean.valueOf(z)});
            } else {
                b = z;
            }
            boolean zEquals = "true".equals(map.get("snapshotSkipCountDown"));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1043275730")) {
                iSurgeon3.surgeon$dispatch("1043275730", new Object[]{fVar, Boolean.valueOf(zEquals)});
            } else {
                c = zEquals;
            }
            boolean z2 = "true".equals(map.get("snapshotAsyncCallback")) || map.get("snapshotAsyncCallback") == null;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-276011103")) {
                iSurgeon4.surgeon$dispatch("-276011103", new Object[]{fVar, Boolean.valueOf(z2)});
            } else {
                d = z2;
            }
            com.aliexpress.service.utils.l.a("ae_android_ahe_switch", "snapshotSupportGif onConfig update = " + fVar.c() + "; snapshotSkipCountDown=" + fVar.b(), new Object[0]);
            g gVar = g.d;
            gVar.j("snapshotSupportGif", fVar.c());
            gVar.j("snapshotSkipCountDown", fVar.b());
            ISurgeon iSurgeon5 = $surgeonFlag;
            gVar.j("snapshotAsyncCallback", InstrumentAPI.support(iSurgeon5, "1059533963") ? ((Boolean) iSurgeon5.surgeon$dispatch("1059533963", new Object[]{fVar})).booleanValue() : d);
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "270807610") ? ((Boolean) iSurgeon.surgeon$dispatch("270807610", new Object[]{this})).booleanValue() : c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910483249") ? ((Boolean) iSurgeon.surgeon$dispatch("910483249", new Object[]{this})).booleanValue() : b;
    }
}
