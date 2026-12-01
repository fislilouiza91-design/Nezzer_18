package su;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Nullable
    public static ArrayList b;

    @Nullable
    public static CartSummaryModel c;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057541075")) {
            iSurgeon.surgeon$dispatch("1057541075", new Object[]{this});
        } else {
            b = null;
            c = null;
        }
    }

    @Nullable
    public final List<com.aliexpress.android.aeaicart.viewmodel.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1738414435") ? (List) iSurgeon.surgeon$dispatch("-1738414435", new Object[]{this}) : b;
    }

    @Nullable
    public final CartSummaryModel c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "107929") ? (CartSummaryModel) iSurgeon.surgeon$dispatch("107929", new Object[]{this}) : c;
    }

    public final void d(@NotNull ArrayList arrayList, @Nullable CartSummaryModel cartSummaryModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942760676")) {
            iSurgeon.surgeon$dispatch("1942760676", new Object[]{this, arrayList, cartSummaryModel});
            return;
        }
        i.f(arrayList, "body");
        b = arrayList;
        c = cartSummaryModel;
    }
}
