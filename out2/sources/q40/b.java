package q40;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.util.LinkedHashMap;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import o40.h;
import o40.j;
import o40.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659827487")) {
            iSurgeon.surgeon$dispatch("659827487", new Object[]{this, str, str2, str3});
        } else {
            b(str, str2, str3, null);
        }
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814993786")) {
            iSurgeon.surgeon$dispatch("-814993786", new Object[]{this, str, str2, str3, linkedHashMap});
            return;
        }
        r.w(str, str2, str3);
        AppMonitor.Alarm.commitFail("homepage", "stability", str2, str, str3);
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("arg", str2);
            linkedHashMap2.put(INoCaptchaComponent.errorCode, str);
            linkedHashMap2.put("errorMsg", str3);
            e eVar = e.a;
            String str4 = "1";
            linkedHashMap2.put("flashType", eVar.c0() ? "1" : "0");
            if (!eVar.O()) {
                str4 = "2";
            }
            linkedHashMap2.put("launchType", str4);
            linkedHashMap2.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
            linkedHashMap2.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
            linkedHashMap2.put("gopPageId", eVar.B());
            linkedHashMap2.put("isFirstInstall", String.valueOf(eVar.g0()));
            linkedHashMap2.put("countryCode", tg0.e.q().g());
            linkedHashMap2.put("isSnapShotFlow", String.valueOf(eVar.k0()));
            linkedHashMap2.put("multiTabAsync", String.valueOf(eVar.E()));
            if (linkedHashMap != null) {
                linkedHashMap2.putAll(linkedHashMap);
            }
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder();
                sb.append(strC0);
                sb.append(": ");
                sb.append("HomeStability catch exception : " + ((Object) str) + ' ' + ((Object) str2) + ", " + ((Object) str3) + ' ');
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("HomeStability catch exception : " + ((Object) str) + ' ' + ((Object) str2) + ", " + ((Object) str3) + ' ');
                }
            }
            i.u(kotlin.jvm.internal.i.l(a.j(), "homepage"), linkedHashMap2);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "422390400") ? (String) iSurgeon.surgeon$dispatch("422390400", new Object[]{this}) : "productCountInValid size = ";
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042365191") ? (String) iSurgeon.surgeon$dispatch("-1042365191", new Object[]{this}) : "200";
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835440381") ? (String) iSurgeon.surgeon$dispatch("-835440381", new Object[]{this}) : "aheAsyncRender";
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1614839036") ? (String) iSurgeon.surgeon$dispatch("-1614839036", new Object[]{this}) : "aheSpRender";
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-531234380") ? (String) iSurgeon.surgeon$dispatch("-531234380", new Object[]{this}) : "bindView";
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-538475279") ? (String) iSurgeon.surgeon$dispatch("-538475279", new Object[]{this}) : "dxAsyncRender";
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1071193604") ? (String) iSurgeon.surgeon$dispatch("1071193604", new Object[]{this}) : "renderFlow";
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1715712571") ? (String) iSurgeon.surgeon$dispatch("-1715712571", new Object[]{this}) : "stability";
    }
}
