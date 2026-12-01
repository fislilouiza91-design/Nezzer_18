package ol0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f64894a = new c();

    public static void a(ke.f fVar, String controlName, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671467983")) {
            iSurgeon.surgeon$dispatch("-671467983", new Object[]{f64894a, fVar, controlName, linkedHashMap, null, null});
            return;
        }
        kotlin.jvm.internal.i.f(controlName, "controlName");
        if (fVar == null) {
            return;
        }
        ke.i.t(fVar.getPage(), controlName, linkedHashMap);
    }

    public static /* synthetic */ void c(ke.f fVar, String str, Map map, String str2, String str3, int i12) {
        c cVar = f64894a;
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        cVar.b(str, str2, (i12 & 16) != 0 ? null : str3, map, fVar);
    }

    public static void d(ke.f fVar, String controlName, Map kvMap, String str, String str2, int i12) {
        if ((i12 & 4) != 0) {
            kvMap = new LinkedHashMap();
        }
        if ((i12 & 8) != 0) {
            str = null;
        }
        if ((i12 & 16) != 0) {
            str2 = null;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631987661")) {
            iSurgeon.surgeon$dispatch("-1631987661", new Object[]{f64894a, fVar, controlName, kvMap, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(controlName, "controlName");
        kotlin.jvm.internal.i.f(kvMap, "kvMap");
        if (fVar == null) {
            return;
        }
        String page = fVar.getPage();
        String spm_b = fVar.getSPM_B();
        if (str == null && (str = (String) kvMap.get("spmc")) == null) {
            str = controlName;
        }
        ke.i.E(page, controlName, ke.i.j(fVar, spm_b, str, str2), kvMap);
    }

    public final void b(@NotNull String controlName, @Nullable String str, @Nullable String str2, @NotNull Map kvMap, @Nullable ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828868763")) {
            iSurgeon.surgeon$dispatch("828868763", new Object[]{this, fVar, controlName, kvMap, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(controlName, "controlName");
        kotlin.jvm.internal.i.f(kvMap, "kvMap");
        if (fVar == null) {
            return;
        }
        String page = fVar.getPage();
        String spm_b = fVar.getSPM_B();
        if (str == null && (str = (String) kvMap.get("spmc")) == null) {
            str = controlName;
        }
        ke.i.e(page, controlName, ke.i.j(fVar, spm_b, str, str2), kvMap);
    }
}
