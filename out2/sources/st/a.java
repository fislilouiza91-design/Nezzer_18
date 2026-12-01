package st;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dt.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lst/a;", "Ldt/a;", "T", "Lcom/aliexpress/anc/adapter/multitype/h;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "<init>", "()V", "holder", "item", InitSecurityBridge.BLANK_STRING, "position", "Lkotlin/l;", "onBindViewHolder", "(Lcom/aliexpress/anc/core/container/vh/ANCHolder;Ldt/a;I)V", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "subViewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/LayoutInflater;Landroid/view/ViewGroup;I)Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "create", "(Landroid/view/ViewGroup;)Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class a<T extends dt.a> extends h<T, ANCHolder<T>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public abstract ANCHolder<T> create(@NotNull ViewGroup parent);

    @Override // com.aliexpress.anc.adapter.multitype.c
    public void onBindViewHolder(@NotNull ANCHolder<T> holder, @NotNull T item, int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865710822")) {
            iSurgeon.surgeon$dispatch("-865710822", new Object[]{this, holder, item, Integer.valueOf(position)});
            return;
        }
        i.f(holder, "holder");
        i.f(item, "item");
        holder.bind(item);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    @NotNull
    public ANCHolder<T> onCreateViewHolder(@NotNull Context context, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int subViewType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164104200")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1164104200", new Object[]{this, context, inflater, parent, Integer.valueOf(subViewType)});
        }
        i.f(context, "context");
        i.f(inflater, "inflater");
        i.f(parent, "parent");
        return create(parent);
    }
}
