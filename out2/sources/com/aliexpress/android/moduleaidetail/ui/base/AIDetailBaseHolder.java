package com.aliexpress.android.moduleaidetail.ui.base;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import av0.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import dt.a;
import java.util.List;
import java.util.Map;
import jt.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ldt/a;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AIDetailBaseHolder<T extends a> extends ANCHolder<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;
    public boolean b;

    @Nullable
    public T c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailBaseHolder(@NotNull View view, @Nullable j50.a aVar) {
        super(view);
        i.f(view, "itemView");
        this.a = aVar;
    }

    public static void S(IGalaxyComponent iGalaxyComponent, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294931202")) {
            iSurgeon.surgeon$dispatch("1294931202", new Object[]{iGalaxyComponent, view});
        } else {
            c.e(view.getContext(), new b50.a(), iGalaxyComponent);
        }
    }

    public final void T(boolean z) {
        IGalaxyComponent data;
        j50.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223131044")) {
            iSurgeon.surgeon$dispatch("223131044", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        T t = this.c;
        b bVar = t instanceof b ? (b) t : null;
        if (bVar == null || (data = bVar.getData()) == null || (aVar = this.a) == null) {
            return;
        }
        aVar.a(data, z);
    }

    public void U(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63946259")) {
            iSurgeon.surgeon$dispatch("63946259", new Object[]{this, t});
        }
    }

    public abstract void V(@Nullable T t);

    public void W(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845851884")) {
            iSurgeon.surgeon$dispatch("-1845851884", new Object[]{this, t});
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(@Nullable T t) {
        IGalaxyComponent data;
        Map<String, List<IDMEvent>> eventMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651503854")) {
            iSurgeon.surgeon$dispatch("-1651503854", new Object[]{this, t});
            return;
        }
        this.c = t;
        if (!this.b) {
            this.b = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-294100278")) {
                iSurgeon2.surgeon$dispatch("-294100278", new Object[]{this, t});
            }
        }
        if (!this.d && x50.a.a.b()) {
            this.d = true;
            T(true);
            W(t);
        }
        U(t);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-858106233")) {
            iSurgeon3.surgeon$dispatch("-858106233", new Object[]{this, t});
        } else {
            b bVar = t instanceof b ? (b) t : null;
            if (bVar != null && (data = bVar.getData()) != null && (eventMap = data.getEventMap()) != null && eventMap.containsKey("action")) {
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new k(data, 6));
            }
        }
        V(t);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1950623714")) {
            iSurgeon4.surgeon$dispatch("-1950623714", new Object[]{this, t});
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onVisibleChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33926171")) {
            iSurgeon.surgeon$dispatch("-33926171", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super.onVisibleChanged(z);
            T(z);
        }
    }
}
