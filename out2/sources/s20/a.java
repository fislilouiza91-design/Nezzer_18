package s20;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.m;
import com.taobao.android.AliLogInterface;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    static {
        new LinkedHashMap();
        new LinkedHashMap();
    }

    @NotNull
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091908521")) {
            return (String) iSurgeon.surgeon$dispatch("2091908521", new Object[]{this, str});
        }
        StringBuilder sbB = q.b(str, '_');
        sbB.append(System.currentTimeMillis());
        return sbB.toString();
    }

    @NotNull
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261208234")) {
            return (String) iSurgeon.surgeon$dispatch("261208234", new Object[]{this, str});
        }
        i.f(str, "key");
        return str + '_' + System.currentTimeMillis();
    }

    public final void c(@NotNull String str, @NotNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669073147")) {
            iSurgeon.surgeon$dispatch("-1669073147", new Object[]{this, str, str2, Boolean.valueOf(z)});
        } else {
            i.f(str, "profile");
        }
    }

    public final void d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297917080")) {
            iSurgeon.surgeon$dispatch("1297917080", new Object[]{this, str, str2, str3});
        } else {
            i.f(str, "profile");
        }
    }

    public final void e(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181651466")) {
            iSurgeon.surgeon$dispatch("-181651466", new Object[]{this, "ComponentsCacheThread", str, str2});
            return;
        }
        AliLogInterface aliLogInterface = q20.b.a;
        q20.b.a("[ComponentsCacheThread]" + str + " | " + ((Object) str2));
    }

    public final void f(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2112270571")) {
            iSurgeon.surgeon$dispatch("-2112270571", new Object[]{this, "GalaxyComponentsCache", str, str2});
            return;
        }
        i.f(str2, "msg");
        AliLogInterface aliLogInterface = q20.b.a;
        q20.b.c("[Galaxy]", m.c("[GalaxyComponentsCache]", str, " | ", str2));
    }

    public final void g(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244812399")) {
            iSurgeon.surgeon$dispatch("-1244812399", new Object[]{this, "GalaxyComponentsCache", str, str2});
            return;
        }
        AliLogInterface aliLogInterface = q20.b.a;
        q20.b.e("[Galaxy]", "[GalaxyComponentsCache]" + str + " | " + ((Object) str2));
    }

    public final void h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791291203")) {
            iSurgeon.surgeon$dispatch("1791291203", new Object[]{this, "GalaxyComponentsCache", str, str2});
            return;
        }
        i.f(str2, "msg");
        AliLogInterface aliLogInterface = q20.b.a;
        q20.b.f("[Galaxy]", m.c("[GalaxyComponentsCache]", str, " | ", str2));
    }
}
