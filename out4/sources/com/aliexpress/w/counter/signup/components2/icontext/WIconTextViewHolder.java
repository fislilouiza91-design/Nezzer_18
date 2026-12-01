package com.aliexpress.w.counter.signup.components2.icontext;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/components2/icontext/WIconTextViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcd1/a;", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WIconTextViewHolder extends WalletHomeBaseViewHolder<cd1.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IconTextView c;

    public static final class a extends st.a<cd1.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WSignUpCounterFragment2 a;

        public a(@NotNull WSignUpCounterFragment2 wSignUpCounterFragment2) {
            this.a = wSignUpCounterFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-649413625")) {
                return (WIconTextViewHolder) iSurgeon.surgeon$dispatch("-649413625", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560986, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new WIconTextViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WIconTextViewHolder(@NotNull View view, @NotNull WSignUpCounterFragment2 wSignUpCounterFragment2) {
        super(view, wSignUpCounterFragment2);
        i.f(wSignUpCounterFragment2, "openContext");
        IconTextView iconTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363879);
        i.e(iconTextViewFindViewById, "itemView.findViewById(R.id.icon_text_view)");
        this.c = iconTextViewFindViewById;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        cd1.a aVar2 = (cd1.a) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658149041")) {
            iSurgeon.surgeon$dispatch("-1658149041", new Object[]{this, aVar2});
            return;
        }
        if (aVar2 == null) {
            return;
        }
        IconTextData iconTextDataT0 = aVar2.T0();
        if (iconTextDataT0 != null) {
            iconTextDataT0.iconWidth = 15;
            iconTextDataT0.iconHeight = 15;
        } else {
            iconTextDataT0 = null;
        }
        IconTextView iconTextView = this.c;
        IconTextView.bindData$default(iconTextView, iconTextDataT0, (View.OnClickListener) null, 2, (Object) null);
        ViewGroup.LayoutParams layoutParams = ((ViewGroup) iconTextView.findViewById(2131364543)).getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 2.0f);
        }
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 2.0f);
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        cd1.a aVar2 = (cd1.a) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1241608792")) {
            iSurgeon.surgeon$dispatch("-1241608792", new Object[]{this, aVar2});
        }
    }
}
