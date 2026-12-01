package w00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitSuccess$params$1;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v00.b;
import v00.f;
import v00.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(StringBuilder sb, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141113763")) {
            iSurgeon.surgeon$dispatch("141113763", new Object[]{this, sb, map});
            return;
        }
        for (String str : r.g(new String[]{"q", "filterSelected", "searchResultType", "researched", "osf", "finished"})) {
            String str2 = map.get(str);
            if (str2 != null) {
                StringBuilder sbA = androidx.appcompat.view.a.a(",\"", str, "\":\"");
                sbA.append(d(str2));
                sbA.append('\"');
                sb.append(sbA.toString());
            }
        }
    }

    @Nullable
    public final v00.a b(@NotNull g gVar, @NotNull b bVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927823060")) {
            return (v00.a) iSurgeon.surgeon$dispatch("-927823060", new Object[]{this, gVar, bVar});
        }
        i.f(gVar, "state");
        if (!gVar.k()) {
            return null;
        }
        boolean zE = bVar.e();
        boolean zD = bVar.d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "37844864")) {
            str = (String) iSurgeon2.surgeon$dispatch("37844864", new Object[]{this, Boolean.valueOf(zE), Boolean.valueOf(zD)});
        } else if (zE) {
            str = "USER_ACTION_SEARCH_ERROR_CLIENT";
        } else {
            str = zD ? "USER_ACTION_SEARCH_EMPTY" : "USER_ACTION_RENDER_ERROR";
        }
        String str2 = str;
        String strB = !i.a(gVar.b(), "ChangeFromNextPage") ? bVar.b() : bVar.a();
        Map<String, String> map = (Map) bVar.c().invoke();
        long jI = gVar.i() > 0 ? gVar.i() - gVar.c() : 0L;
        StringBuilder sbA = m0.b.a("{");
        sbA.append("\"moduleName\":\"" + d(gVar.f()) + '\"');
        StringBuilder sb = new StringBuilder(",\"renderTime\":");
        sb.append(jI);
        sbA.append(sb.toString());
        sbA.append(",\"errorMsg\":\"" + d(bVar.a()) + '\"');
        a(sbA, map);
        sbA.append("}");
        String string = sbA.toString();
        i.e(string, "StringBuilder().apply(builderAction).toString()");
        return new v00.a(gVar.b(), str2, strB, gVar.j(), string);
    }

    @Nullable
    public final f c(@NotNull g gVar, @NotNull ExperienceTrackModule$commitSuccess$params$1 experienceTrackModule$commitSuccess$params$1, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535663370")) {
            return (f) iSurgeon.surgeon$dispatch("535663370", new Object[]{this, gVar, experienceTrackModule$commitSuccess$params$1, Integer.valueOf(i)});
        }
        i.f(gVar, "state");
        if (!gVar.k() || !gVar.g()) {
            return null;
        }
        long jH = gVar.h() - gVar.c();
        long jI = gVar.i() - gVar.c();
        Map<String, String> map = (Map) experienceTrackModule$commitSuccess$params$1.invoke();
        StringBuilder sbA = m0.b.a("{");
        sbA.append("\"moduleName\":\"" + d(gVar.f()) + '\"');
        StringBuilder sb = new StringBuilder(",\"renderTime\":");
        sb.append(jI);
        sbA.append(sb.toString());
        sbA.append(",\"itemCount\":" + i);
        sbA.append(",\"traceId\":\"" + d(gVar.j()) + '\"');
        a(sbA, map);
        if (i.a(gVar.b(), "ChangeFromNextPage")) {
            if (gVar.d() > 0) {
                sbA.append(",\"loadingTime\":" + (gVar.h() - gVar.d()));
                sbA.append(",\"renderType\":\"hasLoading\"");
            } else {
                sbA.append(",\"loadingTime\":0");
                sbA.append(",\"renderType\":\"noLoading\"");
            }
        }
        return new f(gVar.b(), jH, gVar.j(), gk.b.a(sbA, "}", "StringBuilder().apply(builderAction).toString()"));
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848859290") ? (String) iSurgeon.surgeon$dispatch("-848859290", new Object[]{this, str}) : t.p(t.p(t.p(t.p(t.p(str, "\\", "\\\\"), "\"", "\\\""), "\n", "\\n"), "\r", "\\r"), "\t", "\\t");
    }

    public final boolean e(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78258669")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-78258669", new Object[]{this, gVar})).booleanValue();
        }
        i.f(gVar, "state");
        return gVar.k() && gVar.g();
    }

    public final boolean f(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221466976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-221466976", new Object[]{this, gVar})).booleanValue();
        }
        i.f(gVar, "state");
        return !gVar.k();
    }
}
