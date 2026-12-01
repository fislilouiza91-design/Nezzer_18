package com.aliexpress.w.library.page.home.component.base2;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.base.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zd1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lzd1/a;", "VM", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WalletHomeBaseViewHolder<VM extends a> extends ANCHolder<VM> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @Nullable
    public VM b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletHomeBaseViewHolder(@NotNull View view, @NotNull d dVar) {
        super(view);
        i.f(view, "itemView");
        i.f(dVar, "openContext");
        this.a = dVar;
    }

    @NotNull
    public final d S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-274727472") ? (d) iSurgeon.surgeon$dispatch("-274727472", new Object[]{this}) : this.a;
    }

    public abstract void T(@Nullable VM vm);

    public void U(@Nullable VM vm) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010561258")) {
            iSurgeon.surgeon$dispatch("-2010561258", new Object[]{this, vm});
        }
    }

    public final void onBind(dt.a aVar) {
        VM vm = (VM) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616232015")) {
            iSurgeon.surgeon$dispatch("1616232015", new Object[]{this, vm});
            return;
        }
        U(this.b);
        this.b = vm;
        T(vm);
    }
}
