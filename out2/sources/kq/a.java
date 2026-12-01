package kq;

import ab0.c;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.j;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDebugConfigHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugConfigHelper.kt\ncom/aliexpress/adc/dev/DebugConfigHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n766#2:161\n857#2,2:162\n1855#2,2:164\n766#2:166\n857#2,2:167\n1855#2,2:169\n*S KotlinDebug\n*F\n+ 1 DebugConfigHelper.kt\ncom/aliexpress/adc/dev/DebugConfigHelper\n*L\n105#1:161\n105#1:162,2\n109#1:164,2\n126#1:166\n126#1:167,2\n130#1:169,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static boolean b;

    @Nullable
    public static Boolean c;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991036235")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("991036235", new Object[]{this})).booleanValue();
        }
        return j.a.f() && b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674402476")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1674402476", new Object[]{this})).booleanValue();
        }
        if (!j.a.f()) {
            return false;
        }
        Boolean bool = c;
        return bool != null ? bool.booleanValue() : e("force_ssr", false);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128378953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2128378953", new Object[]{this})).booleanValue();
        }
        if (j.a.f()) {
            return e("force_csr", false);
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790846985")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1790846985", new Object[]{this})).booleanValue();
        }
        return j.a.f() && AdcConfigManager.a.e("enable_force_debug_system_webview", false);
    }

    public final boolean e(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015725577")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1015725577", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        i.f(str, "switchKey");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1661994003")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1661994003", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        return !j.a.f() ? z : f().getBoolean(str, z);
    }

    public final ab0.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547479379") ? (ab0.a) iSurgeon.surgeon$dispatch("1547479379", new Object[]{this}) : new c(com.aidc.immortal.a.a, "dev_mock");
    }

    @Nullable
    public final String g(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738796245")) {
            return (String) iSurgeon.surgeon$dispatch("-738796245", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        String strGroup = null;
        try {
            Pattern patternCompile = Pattern.compile("/gcp/(.+?)[?]");
            i.e(patternCompile, "compile(\"/gcp/(.+?)[?]\")");
            Matcher matcher = patternCompile.matcher(uri.getPath() + '?');
            strGroup = matcher.find() ? matcher.group(1) : null;
            Result.constructor-impl(l.a);
            return strGroup;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return strGroup;
        }
    }

    public final void h(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265450482")) {
            iSurgeon.surgeon$dispatch("265450482", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            i.f(str, "key");
            f().putBoolean(str, z);
        }
    }

    public final void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247953458")) {
            iSurgeon.surgeon$dispatch("-1247953458", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    public final void j(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998663640")) {
            iSurgeon.surgeon$dispatch("-1998663640", new Object[]{this, bool});
        } else {
            c = bool;
        }
    }

    public final void k(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227638459")) {
            iSurgeon.surgeon$dispatch("-227638459", new Object[]{this, Boolean.valueOf(z)});
        } else {
            b = z;
        }
    }
}
