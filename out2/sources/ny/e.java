package ny;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public e(@NotNull Context context) {
        this.a = context;
    }

    public final File a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478675424") ? (File) iSurgeon.surgeon$dispatch("-1478675424", new Object[]{this, str}) : new File(this.a.getCacheDir(), android.taobao.windvane.embed.a.c("aesearch_common_recommend_cache/", str));
    }

    @Nullable
    public final String b(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25681155")) {
            return (String) iSurgeon.surgeon$dispatch("25681155", new Object[]{this, str});
        }
        i.f(str, "key");
        try {
            File fileA = a(str);
            obj = Result.constructor-impl(fileA.exists() ? gg0.c.b(fileA.getAbsolutePath()) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919547318")) {
            iSurgeon.surgeon$dispatch("919547318", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "key");
        try {
            File fileA = a(str);
            File parentFile = fileA.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            Result.constructor-impl(Boolean.valueOf(gg0.c.e(fileA.getAbsolutePath(), str2)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
