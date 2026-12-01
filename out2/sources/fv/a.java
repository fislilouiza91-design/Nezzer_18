package fv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static boolean b;

    @JvmStatic
    public static final void b(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152513743")) {
            iSurgeon.surgeon$dispatch("152513743", new Object[]{"FramesWatcher", aVar});
        } else if (b) {
        }
    }

    @JvmStatic
    public static final void c(@Nullable String str, @Nullable String str2, @Nullable Throwable th, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712916947")) {
            iSurgeon.surgeon$dispatch("-712916947", new Object[]{str, str2, th, objArr});
        } else if (b) {
            a.a(str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @JvmStatic
    public static final void d(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277607040")) {
            iSurgeon.surgeon$dispatch("-1277607040", new Object[]{str, str2, objArr});
        } else if (b) {
            a.a(str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void a(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483303088")) {
            return;
        }
        if (str == null && objArr == null) {
            return;
        }
        StringBuilder sb = new StringBuilder(64);
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        if (objArr != null) {
            for (Object obj : objArr) {
                sb.append(", ");
                sb.append(String.valueOf(obj));
            }
        }
        i.e(sb.toString(), "builder.toString()");
    }

    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107037980")) {
            iSurgeon.surgeon$dispatch("2107037980", new Object[]{this, Boolean.valueOf(z)});
        } else {
            b = z;
        }
    }
}
