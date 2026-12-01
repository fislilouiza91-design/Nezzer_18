package xm1;

import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.z;
import com.lazada.msg.ui.model.TypeData;
import com.taobao.message.opensdk.helper.TwoWeekHelper;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import pp1.e;
import wm1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends qp1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TwoWeekHelper a;

    @NotNull
    public final z b;

    public a(@NotNull TwoWeekHelper twoWeekHelper, @NotNull z zVar) {
        this.a = twoWeekHelper;
        this.b = zVar;
    }

    @Override // qp1.a
    @NotNull
    public final e<? extends TypeData> a(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920728154")) {
            return (e) iSurgeon.surgeon$dispatch("-920728154", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        return new b(viewGroup, this.a, this.b);
    }
}
