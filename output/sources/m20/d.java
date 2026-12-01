package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f61609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f61610b = new d();

    public final void a(@NotNull String tag, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902692272")) {
            iSurgeon.surgeon$dispatch("902692272", new Object[]{this, tag, objArr});
            return;
        }
        i.g(tag, "tag");
        if (f61609a) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "337907518")) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : objArrCopyOf) {
                if (obj != null) {
                    sb2.append("->");
                    sb2.append(obj.toString());
                }
            }
            i.b(sb2.toString(), "builder.toString()");
        }
    }

    public final void b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842170838")) {
            iSurgeon.surgeon$dispatch("1842170838", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f61609a = z12;
        }
    }
}
