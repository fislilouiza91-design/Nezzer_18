package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean a;
    public static final d b = new d();

    public final void a(@NotNull String str, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902692272")) {
            iSurgeon.surgeon$dispatch("902692272", new Object[]{this, str, objArr});
            return;
        }
        i.g(str, "tag");
        if (a) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "337907518")) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArrCopyOf) {
                if (obj != null) {
                    sb.append("->");
                    sb.append(obj.toString());
                }
            }
            i.b(sb.toString(), "builder.toString()");
        }
    }

    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842170838")) {
            iSurgeon.surgeon$dispatch("1842170838", new Object[]{this, Boolean.valueOf(z)});
        } else {
            a = z;
        }
    }
}
