package com.aliexpress.w.counter.signup.components2.navigationBar;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import nk.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/components2/navigationBar/NavigationBarVH;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/counter/signup/components2/navigationBar/a;", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationBarVH extends WalletHomeBaseViewHolder<com.aliexpress.w.counter.signup.components2.navigationBar.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final c c;

    public static final class a extends st.a<com.aliexpress.w.counter.signup.components2.navigationBar.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WSignUpCounterFragment2 a;

        @Nullable
        public final c b;

        public a(@NotNull WSignUpCounterFragment2 wSignUpCounterFragment2, @Nullable c cVar) {
            this.a = wSignUpCounterFragment2;
            this.b = cVar;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-336517331")) {
                return (NavigationBarVH) iSurgeon.surgeon$dispatch("-336517331", new Object[]{this, viewGroup});
            }
            i.f(viewGroup, "parent");
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, 0));
            return new NavigationBarVH(view, this.b, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBarVH(@NotNull View view, @Nullable c cVar, @NotNull WSignUpCounterFragment2 wSignUpCounterFragment2) {
        super(view, wSignUpCounterFragment2);
        i.f(wSignUpCounterFragment2, "openContext");
        this.c = cVar;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final NavToolbarData navToolbarDataT0;
        com.aliexpress.w.counter.signup.components2.navigationBar.a aVar2 = (com.aliexpress.w.counter.signup.components2.navigationBar.a) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720675499")) {
            iSurgeon.surgeon$dispatch("-720675499", new Object[]{this, aVar2});
            return;
        }
        if (aVar2 == null || (navToolbarDataT0 = aVar2.T0()) == null) {
            return;
        }
        c cVar = this.c;
        if (cVar != null) {
            cVar.setBarTitle(navToolbarDataT0.title, (NavToolbarData) null);
        }
        if (cVar != null) {
            cVar.setImgTitle(navToolbarDataT0.titleImage, (NavToolbarData) null);
        }
        if (cVar != null) {
            cVar.setBackIcon(navToolbarDataT0.canBack, (kv1.a) null);
        }
        if (cVar != null) {
            cVar.setCloseIcon(cVar.isCloseIconEnable(), new kv1.a<Boolean>() { // from class: com.aliexpress.w.counter.signup.components2.navigationBar.NavigationBarVH$onBindImpl$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m1invoke() {
                    boolean z = false;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1955186913")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("1955186913", new Object[]{this});
                    }
                    String str = navToolbarDataT0.redirectUrl;
                    if (str != null && true == (!w.E(str))) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            });
        }
    }
}
