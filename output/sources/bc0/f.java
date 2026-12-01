package bc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f5785a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5786b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f5787c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f5788d = true;

    static {
        g gVar = g.f5789d;
        f5786b = gVar.a("snapshotSupportGif", true);
        f5787c = gVar.a("snapshotSkipCountDown", false);
        f5788d = gVar.a("snapshotAsyncCallback", true);
        zg0.a.c("ae_android_ahe_switch", new e());
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237329059")) {
            iSurgeon.surgeon$dispatch("-1237329059", new Object[]{str, map});
            return;
        }
        if (map != null) {
            f fVar = f5785a;
            boolean z12 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get("snapshotSupportGif")) || map.get("snapshotSupportGif") == null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-996453037")) {
                iSurgeon2.surgeon$dispatch("-996453037", new Object[]{fVar, Boolean.valueOf(z12)});
            } else {
                f5786b = z12;
            }
            boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get("snapshotSkipCountDown"));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1043275730")) {
                iSurgeon3.surgeon$dispatch("1043275730", new Object[]{fVar, Boolean.valueOf(zEquals)});
            } else {
                f5787c = zEquals;
            }
            boolean z13 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get("snapshotAsyncCallback")) || map.get("snapshotAsyncCallback") == null;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-276011103")) {
                iSurgeon4.surgeon$dispatch("-276011103", new Object[]{fVar, Boolean.valueOf(z13)});
            } else {
                f5788d = z13;
            }
            com.aliexpress.service.utils.l.a("ae_android_ahe_switch", "snapshotSupportGif onConfig update = " + fVar.c() + "; snapshotSkipCountDown=" + fVar.b(), new Object[0]);
            g gVar = g.f5789d;
            gVar.j("snapshotSupportGif", fVar.c());
            gVar.j("snapshotSkipCountDown", fVar.b());
            ISurgeon iSurgeon5 = $surgeonFlag;
            gVar.j("snapshotAsyncCallback", InstrumentAPI.support(iSurgeon5, "1059533963") ? ((Boolean) iSurgeon5.surgeon$dispatch("1059533963", new Object[]{fVar})).booleanValue() : f5788d);
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "270807610") ? ((Boolean) iSurgeon.surgeon$dispatch("270807610", new Object[]{this})).booleanValue() : f5787c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910483249") ? ((Boolean) iSurgeon.surgeon$dispatch("910483249", new Object[]{this})).booleanValue() : f5786b;
    }
}
