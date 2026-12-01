package gx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final String a(String str) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236109254")) {
            return (String) iSurgeon.surgeon$dispatch("-236109254", new Object[]{this, str});
        }
        String absolutePath = com.aidc.immortal.a.a.getCacheDir().getAbsolutePath();
        try {
            obj = Result.constructor-impl(tg0.e.q().g());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        try {
            obj2 = Result.constructor-impl(sc.c.a());
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        String str4 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        if (str4 != null) {
            str3 = str4;
        }
        File file = new File(absolutePath + "/category_cache/" + str2 + '_' + str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath2 = new File(file, str).getAbsolutePath();
        kotlin.jvm.internal.i.e(absolutePath2, "File(dir, key).absolutePath");
        return absolutePath2;
    }

    @Nullable
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313144911")) {
            return (String) iSurgeon.surgeon$dispatch("1313144911", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "key");
        try {
            return gg0.c.b(a(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221635586")) {
            iSurgeon.surgeon$dispatch("1221635586", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "content");
        if (str2.length() > 10485760) {
            return;
        }
        try {
            gg0.c.e(a(str), str2);
        } catch (Exception unused) {
        }
    }
}
