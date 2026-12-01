package is0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f56575a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f56576b = Log.isLoggable("MemLogger", 2);

    public final void a(@NotNull String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053796869")) {
            iSurgeon.surgeon$dispatch("2053796869", new Object[]{this, str, str2, objArr});
            return;
        }
        if (f56576b && Log.isLoggable("MemLogger", 3)) {
            System.out.println((Object) (b(str) + ": " + ((Object) he.d.a(str2, Arrays.copyOf(objArr, objArr.length)))));
        }
    }

    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "993278188") ? (String) iSurgeon.surgeon$dispatch("993278188", new Object[]{this, str}) : i.l(str, "MemLogger::");
    }

    public final void c(@NotNull String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839420982")) {
            iSurgeon.surgeon$dispatch("-839420982", new Object[]{this, str, str2, objArr});
            return;
        }
        if (f56576b) {
            System.out.println((Object) (b(str) + ": " + ((Object) he.d.a(str2, Arrays.copyOf(objArr, objArr.length)))));
        }
    }

    public final void d(@NotNull String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489839721")) {
            iSurgeon.surgeon$dispatch("-1489839721", new Object[]{this, str, str2, objArr});
            return;
        }
        if (f56576b && Log.isLoggable("MemLogger", 2)) {
            System.out.println((Object) (b(str) + ": " + ((Object) he.d.a(str2, Arrays.copyOf(objArr, objArr.length)))));
        }
    }

    public final void e(@NotNull String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209489832")) {
            iSurgeon.surgeon$dispatch("-1209489832", new Object[]{this, str, str2, objArr});
            return;
        }
        if (f56576b) {
            System.err.println(b(str) + ": " + ((Object) he.d.a(str2, Arrays.copyOf(objArr, objArr.length))));
        }
    }
}
