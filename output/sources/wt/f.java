package wt;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72473a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a(@NotNull Context context, float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1948037897")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1948037897", new Object[]{this, context, Float.valueOf(f12)})).intValue();
            }
            kotlin.jvm.internal.i.f(context, "context");
            try {
                return (int) ((f12 * context.getResources().getDisplayMetrics().density) + 0.5f);
            } catch (Exception unused) {
                return (int) (f12 + 0.5f);
            }
        }

        public final int b(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1839250897")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1839250897", new Object[]{this, context})).intValue();
            }
            kotlin.jvm.internal.i.f(context, "context");
            return context.getResources().getDisplayMetrics().widthPixels;
        }
    }
}
