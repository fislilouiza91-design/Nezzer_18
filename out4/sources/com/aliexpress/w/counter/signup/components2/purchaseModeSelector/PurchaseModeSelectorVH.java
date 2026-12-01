package com.aliexpress.w.counter.signup.components2.purchaseModeSelector;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.components.purchaseModeSelector.DTO4PurchaseSelector;
import com.aliexpress.w.counter.signup.model.AsyncRequestEvent;
import com.aliexpress.w.counter.signup.model.StateEvent;
import com.aliexpress.w.counter.signup.ui.DTO4PurchaseSelectorItem;
import com.aliexpress.w.counter.signup.ui.PurchaseSelectorView;
import com.aliexpress.w.library.page.base.d;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/components2/purchaseModeSelector/PurchaseModeSelectorVH;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/counter/signup/components2/purchaseModeSelector/a;", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PurchaseModeSelectorVH extends WalletHomeBaseViewHolder<com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PurchaseSelectorView c;

    public static final class a extends st.a<com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Fragment a;

        public a(@NotNull d dVar) {
            this.a = (Fragment) dVar;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1376202673")) {
                return (PurchaseModeSelectorVH) iSurgeon.surgeon$dispatch("-1376202673", new Object[]{this, viewGroup});
            }
            i.f(viewGroup, "parent");
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            PurchaseSelectorView purchaseSelectorView = new PurchaseSelectorView(context, null, 2, null);
            purchaseSelectorView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new PurchaseModeSelectorVH(purchaseSelectorView, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseModeSelectorVH(@NotNull PurchaseSelectorView purchaseSelectorView, @NotNull d dVar) {
        super(purchaseSelectorView, dVar);
        i.f(dVar, "openContext");
        this.c = purchaseSelectorView;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final DTO4PurchaseSelector dTO4PurchaseSelectorT0;
        final com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a aVar2 = (com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793139021")) {
            iSurgeon.surgeon$dispatch("-1793139021", new Object[]{this, aVar2});
        } else {
            if (aVar2 == null || (dTO4PurchaseSelectorT0 = aVar2.T0()) == null) {
                return;
            }
            PurchaseSelectorView.setData$default(this.c, dTO4PurchaseSelectorT0.getItems(), new l<DTO4PurchaseSelectorItem, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.components2.purchaseModeSelector.PurchaseModeSelectorVH$onBindImpl$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((DTO4PurchaseSelectorItem) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull DTO4PurchaseSelectorItem dTO4PurchaseSelectorItem) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-373861767")) {
                        iSurgeon2.surgeon$dispatch("-373861767", new Object[]{this, dTO4PurchaseSelectorItem});
                        return;
                    }
                    i.f(dTO4PurchaseSelectorItem, "item");
                    q.c(aVar2.T0().getUt(), (String) null, i0.k(new Pair[]{new Pair(CounterActivity.KEY_PURCHASE_MODE, dTO4PurchaseSelectorItem.getPurchaseMode()), new Pair("plan", dTO4PurchaseSelectorItem.getPlan())}));
                    if (dTO4PurchaseSelectorT0.getSelectedMode() == null || !i.a(dTO4PurchaseSelectorT0.getSelectedMode(), dTO4PurchaseSelectorItem.getPurchaseMode())) {
                        a aVar3 = aVar2;
                        StateEvent stateEvent = new StateEvent(StateEvent.SWITCH, aVar2);
                        ((eg0.a) stateEvent).strArg0 = dTO4PurchaseSelectorItem.getPurchaseMode();
                        aVar3.dispatch(stateEvent);
                        return;
                    }
                    if (dTO4PurchaseSelectorT0.getSelectedPlan() == null || !i.a(dTO4PurchaseSelectorT0.getSelectedPlan(), dTO4PurchaseSelectorItem.getPlan())) {
                        aVar2.getData().writeFields("selectedMode", dTO4PurchaseSelectorItem.getPurchaseMode());
                        aVar2.getData().writeFields("selectedPlan", dTO4PurchaseSelectorItem.getPlan());
                        a aVar4 = aVar2;
                        AsyncRequestEvent asyncRequestEvent = new AsyncRequestEvent("purchase_mode_selector", aVar4);
                        ((eg0.a) asyncRequestEvent).strArg0 = dTO4PurchaseSelectorItem.getPlan();
                        aVar4.dispatch(asyncRequestEvent);
                    }
                }
            }, null, 4, null);
        }
    }
}
