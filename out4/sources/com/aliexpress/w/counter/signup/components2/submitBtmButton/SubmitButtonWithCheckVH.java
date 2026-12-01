package com.aliexpress.w.counter.signup.components2.submitBtmButton;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.global.payment.ui.widgets.n1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.bottombar.g;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.components.submitBtmButton.DTO4SubmitBtmButton;
import com.aliexpress.w.counter.signup.model.SubmitEvent;
import com.aliexpress.w.library.page.base.d;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/components2/submitBtmButton/SubmitButtonWithCheckVH;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/counter/signup/components2/submitBtmButton/c;", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SubmitButtonWithCheckVH extends WalletHomeBaseViewHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final View c;
    public final boolean d;

    @NotNull
    public final bd1.c e;

    public static final class a extends st.a<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Fragment a;
        public final boolean b;

        public a(@NotNull d dVar, boolean z) {
            this.a = (Fragment) dVar;
            this.b = z;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-641470769")) {
                return (SubmitButtonWithCheckVH) iSurgeon.surgeon$dispatch("-641470769", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560990, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new SubmitButtonWithCheckVH(viewB, this.a, this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitButtonWithCheckVH(@NotNull View view, @NotNull d dVar, boolean z) {
        super(view, dVar);
        i.f(dVar, "openContext");
        this.c = view;
        this.d = z;
        bd1.c cVarA = bd1.c.a(view);
        i.e(cVarA, "bind(mView)");
        this.e = cVarA;
    }

    public static void V(c cVar, SubmitButtonWithCheckVH submitButtonWithCheckVH, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892361730")) {
            iSurgeon.surgeon$dispatch("1892361730", new Object[]{cVar, submitButtonWithCheckVH, view});
            return;
        }
        i.f(submitButtonWithCheckVH, "this$0");
        cVar.W0(!cVar.T0());
        submitButtonWithCheckVH.Y(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH$onBindImpl$1$3$1] */
    public static void W(final c cVar, final SubmitButtonWithCheckVH submitButtonWithCheckVH, DTO4SubmitBtmButton dTO4SubmitBtmButton, View view) {
        String verificationPageUrl;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876147968")) {
            iSurgeon.surgeon$dispatch("-876147968", new Object[]{cVar, submitButtonWithCheckVH, dTO4SubmitBtmButton, view});
            return;
        }
        i.f(submitButtonWithCheckVH, "this$0");
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV0 = cVar.V0();
        JSONObject ut = dTO4SubmitBtmButtonV0 != null ? dTO4SubmitBtmButtonV0.getUt() : null;
        Map<String, Object> mapC = submitButtonWithCheckVH.S().c();
        q.c(ut, (String) null, i0.k(new Pair[]{new Pair(CounterActivity.KEY_PURCHASE_MODE, (mapC == null || (obj = mapC.get(CounterActivity.KEY_PURCHASE_MODE)) == null) ? null : obj.toString()), new Pair("agreementSelected", String.valueOf(cVar.T0()))}));
        if (!submitButtonWithCheckVH.d || cVar.T0() || i.a(cVar.V0().getNeedSkipVerifyAgreement(), Boolean.TRUE)) {
            if (!Boolean.TRUE.equals(dTO4SubmitBtmButton.getCardVerification()) || (verificationPageUrl = dTO4SubmitBtmButton.getVerificationPageUrl()) == null || verificationPageUrl.length() <= 0) {
                cVar.dispatch(new SubmitEvent("submit_btm_button", cVar));
                return;
            }
            Context context = submitButtonWithCheckVH.c.getContext();
            i.e(context, "mView.context");
            String verificationPageUrl2 = dTO4SubmitBtmButton.getVerificationPageUrl();
            i.c(verificationPageUrl2);
            cVar.X0(context, verificationPageUrl2);
            return;
        }
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV1 = cVar.V0();
        i.e(view, "v");
        ?? r5 = new kv1.a<l>() { // from class: com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH$onBindImpl$1$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1197379652")) {
                    iSurgeon2.surgeon$dispatch("1197379652", new Object[]{this});
                    return;
                }
                cVar.W0(true);
                SubmitButtonWithCheckVH submitButtonWithCheckVH2 = submitButtonWithCheckVH;
                c cVar2 = cVar;
                int i = SubmitButtonWithCheckVH.f;
                submitButtonWithCheckVH2.Y(cVar2);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-371630144")) {
            iSurgeon2.surgeon$dispatch("-371630144", new Object[]{submitButtonWithCheckVH, dTO4SubmitBtmButtonV1, view, r5});
            return;
        }
        DTO4SubmitBtmButton.AgreementAlert agreementAlert = dTO4SubmitBtmButtonV1.getAgreementAlert();
        if (agreementAlert == null) {
            return;
        }
        String title = agreementAlert.getTitle();
        String contentText = agreementAlert.getContentText();
        String buttonText = agreementAlert.getButtonText();
        kk.a aVar = new kk.a(view.getContext(), new com.aliexpress.w.counter.signup.components2.submitBtmButton.a(r5), 0);
        aVar.c();
        aVar.b(8);
        aVar.h(title);
        aVar.f(contentText);
        aVar.d(buttonText);
        aVar.i();
    }

    public static void X(SubmitButtonWithCheckVH submitButtonWithCheckVH, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902987499")) {
            iSurgeon.surgeon$dispatch("-902987499", new Object[]{submitButtonWithCheckVH, intent});
            return;
        }
        i.f(submitButtonWithCheckVH, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1121568581")) {
            iSurgeon2.surgeon$dispatch("-1121568581", new Object[]{submitButtonWithCheckVH, intent});
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("msg") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("title") : null;
        String stringExtra3 = intent != null ? intent.getStringExtra("confirmBtnText") : null;
        View view = submitButtonWithCheckVH.c;
        if (view.getContext() != null) {
            kk.a aVar = new kk.a(view.getContext(), new b(), 1);
            aVar.h(stringExtra2);
            aVar.f(stringExtra);
            aVar.d(stringExtra3);
            aVar.a((String) null);
            aVar.c();
            aVar.i();
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV0;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337578165")) {
            iSurgeon.surgeon$dispatch("1337578165", new Object[]{this, cVar});
            return;
        }
        if (cVar == null || (dTO4SubmitBtmButtonV0 = cVar.V0()) == null) {
            return;
        }
        bd1.c cVar2 = this.e;
        cVar2.d.setText(dTO4SubmitBtmButtonV0.getBtnText());
        String btnImgUrl = dTO4SubmitBtmButtonV0.getBtnImgUrl();
        View view = this.c;
        Resources resources = view.getResources();
        Resources.Theme theme = view.getContext().getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.a.a;
        cVar2.a.load(btnImgUrl, androidx.core.content.res.a.a.a(resources, 2131232040, theme));
        cVar2.b.setVisibility((!this.d || i.a(dTO4SubmitBtmButtonV0.getNeedSkipVerifyAgreement(), Boolean.TRUE)) ? 8 : 0);
        String agreementText = dTO4SubmitBtmButtonV0.getAgreementText();
        if (agreementText == null) {
            agreementText = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(agreementText);
        TextView textView = cVar2.f;
        textView.setText(spannedFromHtml);
        id1.b.a(textView, null, 30);
        Y(cVar);
        cVar2.e.setOnClickListener(new n1(cVar, this, 2));
        x owner = getOwner();
        if (owner != null) {
            cVar.U0().l(owner);
            cVar.U0().f(owner, new g(this, 2));
        }
        View.OnClickListener aVar2 = new com.aliexpress.android.aesearch.category.module.content.floor.filter.a(cVar, this, dTO4SubmitBtmButtonV0, 1);
        FrameLayout frameLayout = cVar2.c;
        frameLayout.setOnClickListener(aVar2);
        if (Boolean.TRUE.equals(cVar.V0().getDisable())) {
            frameLayout.setEnabled(false);
            frameLayout.setAlpha(0.5f);
        } else {
            frameLayout.setEnabled(true);
            frameLayout.setAlpha(1.0f);
        }
    }

    public final void Y(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319957791")) {
            iSurgeon.surgeon$dispatch("1319957791", new Object[]{this, cVar});
        } else {
            this.e.e.setChecked(cVar.T0());
        }
    }
}
