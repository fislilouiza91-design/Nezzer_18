package yy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$2;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$3;
import com.aliexpress.android.aesearch.recommend.module.waterfall.compliance.ComplianceFloorHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<b, ComplianceFloorHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$2 b;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$3 c;

    public a(@Nullable x0 x0Var, @NotNull RcmdTabPageFragment$registerDelegate$2 rcmdTabPageFragment$registerDelegate$2, @NotNull RcmdTabPageFragment$registerDelegate$3 rcmdTabPageFragment$registerDelegate$3) {
        this.a = x0Var;
        this.b = rcmdTabPageFragment$registerDelegate$2;
        this.c = rcmdTabPageFragment$registerDelegate$3;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        ComplianceFloorHolder complianceFloorHolder = (ComplianceFloorHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343388385")) {
            iSurgeon.surgeon$dispatch("-1343388385", new Object[]{this, complianceFloorHolder, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(complianceFloorHolder, "holder");
        i.f(bVar, "item");
        complianceFloorHolder.bind(bVar, i, null);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616164284")) {
            return (ComplianceFloorHolder) iSurgeon.surgeon$dispatch("1616164284", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559275, viewGroup, false);
        i.e(viewInflate, "view");
        return new ComplianceFloorHolder(viewInflate, this.a, this.b, this.c);
    }
}
