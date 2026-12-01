package com.aliexpress.w.counter.signup.components2.radioitem;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import dd1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/components2/radioitem/WRadioItemViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Ldd1/b;", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WRadioItemViewHolder extends WalletHomeBaseViewHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RadioItemView c;

    public static final class a extends st.a<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WSignUpCounterFragment2 a;

        public a(@NotNull WSignUpCounterFragment2 wSignUpCounterFragment2) {
            this.a = wSignUpCounterFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-720207963")) {
                return (WRadioItemViewHolder) iSurgeon.surgeon$dispatch("-720207963", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560989, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new WRadioItemViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WRadioItemViewHolder(@NotNull View view, @NotNull WSignUpCounterFragment2 wSignUpCounterFragment2) {
        super(view, wSignUpCounterFragment2);
        i.f(wSignUpCounterFragment2, "openContext");
        RadioItemView radioItemViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365669);
        i.e(radioItemViewFindViewById, "itemView.findViewById(R.id.radio_item)");
        this.c = radioItemViewFindViewById;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699948235")) {
            iSurgeon.surgeon$dispatch("-699948235", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        RadioItem radioItemT0 = bVar.T0();
        if (radioItemT0 == null) {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
            return;
        }
        RadioItemView radioItemView = this.c;
        radioItemView.bindData(radioItemT0);
        radioItemView.setItemClickListener(new dd1.a(bVar, this));
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541454386")) {
            iSurgeon.surgeon$dispatch("-541454386", new Object[]{this, bVar});
        }
    }
}
