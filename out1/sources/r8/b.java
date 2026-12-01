package r8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends h<IAncItemModel, RcmdAHEViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f15621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f15622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final nt.c f15624d;

    public b(@NotNull Context context, @Nullable nt.c cVar) {
        i.f(context, "context");
        this.f15621a = context;
        this.f15622b = new LinkedHashMap();
        this.f15623c = 10000;
        this.f15624d = cVar;
    }

    public final int getSubViewType(Object obj) {
        c cVar = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302206653")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1302206653", new Object[]{this, cVar})).intValue();
        }
        i.f(cVar, "item");
        if (!(cVar instanceof c)) {
            return super/*com.aliexpress.anc.adapter.multitype.c*/.getSubViewType(cVar);
        }
        LinkedHashMap linkedHashMap = this.f15622b;
        c cVar2 = cVar;
        AHEListBean aHEListBeanN0 = cVar2.N0();
        if (linkedHashMap.containsKey(aHEListBeanN0 != null ? aHEListBeanN0.getOriginItemType() : null)) {
            AHEListBean aHEListBeanN1 = cVar2.N0();
            Integer num = (Integer) linkedHashMap.get(aHEListBeanN1 != null ? aHEListBeanN1.getOriginItemType() : null);
            return num != null ? num.intValue() : super/*com.aliexpress.anc.adapter.multitype.c*/.getSubViewType(cVar);
        }
        this.f15623c++;
        AHEListBean aHEListBeanN2 = cVar2.N0();
        String originItemType = aHEListBeanN2 != null ? aHEListBeanN2.getOriginItemType() : null;
        if (originItemType == null) {
            originItemType = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put(originItemType, Integer.valueOf(this.f15623c));
        return this.f15623c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        AbstractANCViewHolder abstractANCViewHolder = (RcmdAHEViewHolder) viewHolder;
        Object obj2 = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891822830")) {
            iSurgeon.surgeon$dispatch("891822830", new Object[]{this, abstractANCViewHolder, obj2, Integer.valueOf(i10)});
            return;
        }
        i.f(abstractANCViewHolder, "holder");
        i.f(obj2, "item");
        if ((abstractANCViewHolder.itemView instanceof ViewGroup) && (obj2 instanceof c)) {
            abstractANCViewHolder.t0(this.f15621a, abstractANCViewHolder.getSectionPosition(), (w8.a) obj2);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37317203")) {
            return (RcmdAHEViewHolder) iSurgeon.surgeon$dispatch("37317203", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        BaseViewHolder baseViewHolder = (RcmdAHEViewHolder) getInitialedHolder();
        if (baseViewHolder != null) {
            return baseViewHolder;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new RcmdAHEViewHolder(frameLayout, this.f15624d);
    }
}
