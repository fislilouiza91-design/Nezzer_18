package sz;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.ahe.AppBarAHEFloorHolder;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends st.a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @Nullable
    public final l<String, kotlin.l> b;

    @Nullable
    public final l<JSONObject, kotlin.l> c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@Nullable x0 x0Var, @Nullable l<? super String, kotlin.l> lVar, @Nullable l<? super JSONObject, kotlin.l> lVar2) {
        this.a = x0Var;
        this.b = lVar;
        this.c = lVar2;
    }

    @Override // st.a
    @NotNull
    public ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595404253")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1595404253", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setClickable(true);
        return new AppBarAHEFloorHolder(frameLayout, this.a, this.b, this.c);
    }

    @Nullable
    public final x0 s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1671566062") ? (x0) iSurgeon.surgeon$dispatch("-1671566062", new Object[]{this}) : this.a;
    }

    @Nullable
    public final l<JSONObject, kotlin.l> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993103590") ? (l) iSurgeon.surgeon$dispatch("1993103590", new Object[]{this}) : this.c;
    }

    @Nullable
    public final l<String, kotlin.l> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304889039") ? (l) iSurgeon.surgeon$dispatch("304889039", new Object[]{this}) : this.b;
    }
}
