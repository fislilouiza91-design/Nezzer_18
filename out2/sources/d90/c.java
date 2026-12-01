package d90;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public static final class a implements e.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda a;
        public final /* synthetic */ b b;

        public a(kv1.a<l> aVar, b bVar) {
            this.a = (Lambda) aVar;
            this.b = bVar;
        }

        @Override // d90.e.b
        public final void a(int i, @NotNull e.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2144010476")) {
                iSurgeon.surgeon$dispatch("2144010476", new Object[]{this, Integer.valueOf(i), aVar});
                return;
            }
            if (i == 1) {
                this.a.invoke();
            }
            this.b.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    public final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "382061543")) {
            iSurgeon.surgeon$dispatch("382061543", new Object[]{this, context, str, str2, str3, str4, aVar});
            return;
        }
        b bVar = new b(context);
        if (str4 == null) {
            str4 = "Cancel";
        } else {
            if (w.E(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str4 = "Cancel";
            }
        }
        e.a aVar2 = new e.a(str4, 0);
        if (str3 == null) {
            str3 = PageConfig.AlertInfo.Action.CONFIRM;
        } else {
            if (w.E(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = PageConfig.AlertInfo.Action.CONFIRM;
            }
        }
        List<e.a> listG = r.g(new e.a[]{aVar2, new e.a(str3, 1)});
        bVar.o(false);
        bVar.t(listG, new a(aVar, bVar));
        e.q(bVar.y(8388611, str), str2, null, 8388611, 2).z();
    }
}
