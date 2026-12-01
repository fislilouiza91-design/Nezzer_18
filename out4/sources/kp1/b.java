package kp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final a a;

    public static final class a {

        @JvmField
        @Nullable
        public final String a;

        @JvmField
        @Nullable
        public final String b;

        @JvmField
        public final boolean c = true;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    @JvmOverloads
    public b() {
        this(null, 3);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079160107")) {
            iSurgeon.surgeon$dispatch("1079160107", new Object[]{this});
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225490960")) {
            iSurgeon.surgeon$dispatch("225490960", new Object[]{this});
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            r.c("Page_IM_IMBADetail", "im_imba_empty_exp", "imimba", aVar.a, aVar.b, null, aVar.c);
        }
    }

    public b(a aVar, int i) {
        this.a = (i & 1) != 0 ? null : aVar;
    }
}
