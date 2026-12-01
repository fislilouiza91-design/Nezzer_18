package com.aliexpress.anc.core.container.vh;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import dt.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Ldt/a;", "T", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", AHEWrapperView.DATA, "Lkotlin/l;", "bind", "(Ldt/a;)V", "viewModel", "onBind", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ANCHolder<T extends a> extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANCHolder(@NotNull View view) {
        super(view);
        i.f(view, "itemView");
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public void bind(@Nullable a data) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586893898")) {
            iSurgeon.surgeon$dispatch("1586893898", new Object[]{this, data});
            return;
        }
        try {
            System.currentTimeMillis();
            if (data == null) {
                data = null;
            }
            onBind(data);
            System.currentTimeMillis();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            i.l(th2, "bind error ");
        }
    }

    public abstract void onBind(@Nullable T viewModel);
}
