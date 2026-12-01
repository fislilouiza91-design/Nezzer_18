package com.aliexpress.w.counter.signup.components2.submitBtmButton;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.p004lifecycle.x;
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

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f40404f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final View f40405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final bd1.c f40407e;

    public static final class a extends st.a<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Fragment f40408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f40409b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull d dVar, boolean z12) {
            this.f40408a = (Fragment) dVar;
            this.f40409b = z12;
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [androidx.fragment.app.Fragment, com.aliexpress.w.library.page.base.d] */
        @Override // st.a
        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-641470769")) {
                return (SubmitButtonWithCheckVH) iSurgeon.surgeon$dispatch("-641470769", new Object[]{this, viewGroup});
            }
            View rootView = c8.a.b(2131560990, viewGroup, viewGroup, "parent", false);
            i.e(rootView, "rootView");
            return new SubmitButtonWithCheckVH(rootView, this.f40408a, this.f40409b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitButtonWithCheckVH(@NotNull View view, @NotNull d openContext, boolean z12) {
        super(view, openContext);
        i.f(openContext, "openContext");
        this.f40405c = view;
        this.f40406d = z12;
        bd1.c cVarA = bd1.c.a(view);
        i.e(cVarA, "bind(mView)");
        this.f40407e = cVarA;
    }

    public static void V(c cVar, SubmitButtonWithCheckVH this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892361730")) {
            iSurgeon.surgeon$dispatch("1892361730", new Object[]{cVar, this$0, view});
            return;
        }
        i.f(this$0, "this$0");
        cVar.W0(!cVar.T0());
        this$0.Y(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH$onBindImpl$1$3$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void W(final c cVar, final SubmitButtonWithCheckVH this$0, DTO4SubmitBtmButton dTO4SubmitBtmButton, View v12) {
        String verificationPageUrl;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876147968")) {
            iSurgeon.surgeon$dispatch("-876147968", new Object[]{cVar, this$0, dTO4SubmitBtmButton, v12});
            return;
        }
        i.f(this$0, "this$0");
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV0 = cVar.V0();
        JSONObject ut2 = dTO4SubmitBtmButtonV0 != null ? dTO4SubmitBtmButtonV0.getUt() : null;
        Map<String, Object> mapC = this$0.S().c();
        q.c(ut2, null, i0.k(new Pair(CounterActivity.KEY_PURCHASE_MODE, (mapC == null || (obj = mapC.get(CounterActivity.KEY_PURCHASE_MODE)) == null) ? null : obj.toString()), new Pair("agreementSelected", String.valueOf(cVar.T0()))));
        if (!this$0.f40406d || cVar.T0() || i.a(cVar.V0().getNeedSkipVerifyAgreement(), Boolean.TRUE)) {
            if (!Boolean.TRUE.equals(dTO4SubmitBtmButton.getCardVerification()) || (verificationPageUrl = dTO4SubmitBtmButton.getVerificationPageUrl()) == null || verificationPageUrl.length() <= 0) {
                cVar.dispatch(new SubmitEvent("submit_btm_button", cVar));
                return;
            }
            Context context = this$0.f40405c.getContext();
            i.e(context, "mView.context");
            String verificationPageUrl2 = dTO4SubmitBtmButton.getVerificationPageUrl();
            i.c(verificationPageUrl2);
            cVar.X0(context, verificationPageUrl2);
            return;
        }
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV1 = cVar.V0();
        i.e(v12, "v");
        ?? r6 = new kv1.a<l>() { // from class: com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH$onBindImpl$1$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1197379652")) {
                    iSurgeon2.surgeon$dispatch("1197379652", new Object[]{this});
                    return;
                }
                cVar.W0(true);
                SubmitButtonWithCheckVH submitButtonWithCheckVH = this$0;
                c cVar2 = cVar;
                int i12 = SubmitButtonWithCheckVH.f40404f;
                submitButtonWithCheckVH.Y(cVar2);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-371630144")) {
            iSurgeon2.surgeon$dispatch("-371630144", new Object[]{this$0, dTO4SubmitBtmButtonV1, v12, r6});
            return;
        }
        DTO4SubmitBtmButton.AgreementAlert agreementAlert = dTO4SubmitBtmButtonV1.getAgreementAlert();
        if (agreementAlert == null) {
            return;
        }
        String title = agreementAlert.getTitle();
        String contentText = agreementAlert.getContentText();
        String buttonText = agreementAlert.getButtonText();
        kk.a aVar = new kk.a(v12.getContext(), new com.aliexpress.w.counter.signup.components2.submitBtmButton.a(r6), 0);
        aVar.c();
        aVar.b(8);
        aVar.h(title);
        aVar.f(contentText);
        aVar.d(buttonText);
        aVar.i();
    }

    public static void X(SubmitButtonWithCheckVH this$0, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902987499")) {
            iSurgeon.surgeon$dispatch("-902987499", new Object[]{this$0, intent});
            return;
        }
        i.f(this$0, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1121568581")) {
            iSurgeon2.surgeon$dispatch("-1121568581", new Object[]{this$0, intent});
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("msg") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("title") : null;
        String stringExtra3 = intent != null ? intent.getStringExtra("confirmBtnText") : null;
        View view = this$0.f40405c;
        if (view.getContext() != null) {
            kk.a aVar = new kk.a(view.getContext(), new b(), 1);
            aVar.h(stringExtra2);
            aVar.f(stringExtra);
            aVar.d(stringExtra3);
            aVar.a(null);
            aVar.c();
            aVar.i();
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        DTO4SubmitBtmButton dTO4SubmitBtmButtonV0;
        int i12 = 1;
        int i13 = 2;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337578165")) {
            iSurgeon.surgeon$dispatch("1337578165", new Object[]{this, cVar});
            return;
        }
        if (cVar == null || (dTO4SubmitBtmButtonV0 = cVar.V0()) == null) {
            return;
        }
        bd1.c cVar2 = this.f40407e;
        cVar2.f5853d.setText(dTO4SubmitBtmButtonV0.getBtnText());
        String btnImgUrl = dTO4SubmitBtmButtonV0.getBtnImgUrl();
        View view = this.f40405c;
        Resources resources = view.getResources();
        Resources.Theme theme = view.getContext().getTheme();
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f2355a;
        cVar2.f5850a.load(btnImgUrl, androidx.core.content.res.a.C0026a.a(resources, 2131232040, theme));
        cVar2.f5851b.setVisibility((!this.f40406d || i.a(dTO4SubmitBtmButtonV0.getNeedSkipVerifyAgreement(), Boolean.TRUE)) ? 8 : 0);
        String agreementText = dTO4SubmitBtmButtonV0.getAgreementText();
        if (agreementText == null) {
            agreementText = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(agreementText);
        TextView textView = cVar2.f5855f;
        textView.setText(spannedFromHtml);
        id1.b.a(textView, null, 30);
        Y(cVar);
        cVar2.f5854e.setOnClickListener(new n1(cVar, this, i13));
        x owner = getOwner();
        if (owner != null) {
            cVar.U0().l(owner);
            cVar.U0().f(owner, new g(this, i13));
        }
        com.aliexpress.android.aesearch.category.module.content.floor.filter.a aVar2 = new com.aliexpress.android.aesearch.category.module.content.floor.filter.a(cVar, this, dTO4SubmitBtmButtonV0, i12);
        FrameLayout frameLayout = cVar2.f5852c;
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
            this.f40407e.f5854e.setChecked(cVar.T0());
        }
    }
}
