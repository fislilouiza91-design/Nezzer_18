package com.aliexpress.android.moduleaisku.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuAddCartToastActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAddCartToastActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<View>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuAddCartToastActivity$rootView$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final View m783invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-403805800") ? (View) iSurgeon.surgeon$dispatch("-403805800", new Object[]{this}) : this.this$0.findViewById(2131362180);
        }
    });

    @NotNull
    public final aa0.u0 b = new aa0.u0(this, 3);

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.ui.AISkuAddCartToastActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull Activity activity, @Nullable String str, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-300455593")) {
                iSurgeon.surgeon$dispatch("-300455593", new Object[]{this, activity, str, wVar});
                return;
            }
            kotlin.jvm.internal.i.f(wVar, "tracker");
            f.a.c(wVar);
            Intent intent = new Intent(activity, (Class<?>) AISkuAddCartToastActivity.class);
            intent.putExtra("aisku_add_cart_toast_title", str);
            intent.addFlags(65536);
            activity.startActivity(intent);
        }
    }

    public static void n(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722950753")) {
            iSurgeon.surgeon$dispatch("1722950753", new Object[]{view});
        }
    }

    public static void o(AISkuAddCartToastActivity aISkuAddCartToastActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27442233")) {
            iSurgeon.surgeon$dispatch("-27442233", new Object[]{aISkuAddCartToastActivity, view});
        } else {
            aISkuAddCartToastActivity.finish();
        }
    }

    public static void p(AISkuAddCartToastActivity aISkuAddCartToastActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283545362")) {
            iSurgeon.surgeon$dispatch("283545362", new Object[]{aISkuAddCartToastActivity});
        } else {
            aISkuAddCartToastActivity.finish();
        }
    }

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
    public static void q(AISkuAddCartToastActivity aISkuAddCartToastActivity, View view) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967251465")) {
            iSurgeon.surgeon$dispatch("967251465", new Object[]{aISkuAddCartToastActivity, view});
            return;
        }
        f fVar = f.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "762933254")) {
            iSurgeon2.surgeon$dispatch("762933254", new Object[]{aISkuAddCartToastActivity});
            return;
        }
        aISkuAddCartToastActivity.r().removeCallbacks(aISkuAddCartToastActivity.b);
        try {
            com.aliexpress.android.moduleaisku.util.w wVarB = fVar.b();
            if (wVarB != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarB, "Page_Detail_BDG_jiagoutoast_Btn_Click", "jiagoutoast", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        fVar.a();
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(aISkuAddCartToastActivity).z("https://m.aliexpress.com/shopcart/detail.htm")));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        aISkuAddCartToastActivity.finish();
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863684466")) {
            iSurgeon.surgeon$dispatch("-1863684466", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558710);
        String stringExtra = getIntent().getStringExtra("aisku_add_cart_toast_title");
        if (stringExtra != null && stringExtra.length() != 0) {
            z = false;
        }
        kotlin.l lVar = null;
        if (z) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            stringExtra = getString(2131888860);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(2131368062);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(2131367167);
        appCompatTextView.setText(stringExtra);
        appCompatTextView2.setText(getString(2131888859));
        appCompatTextView2.setOnClickListener(new com.alibaba.global.payment.ui.widgets.t1(this, 2));
        try {
            com.aliexpress.android.moduleaisku.util.w wVarB = f.a.b();
            if (wVarB != null) {
                com.aliexpress.android.moduleaisku.util.w.a(wVarB, "Page_Detail_BDG_jiagoutoast_Btn_Exposure", "jiagoutoast", null, null, false, 60);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        r().setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.j(this, 3));
        findViewById(2131362179).setOnClickListener(new e());
        r().postDelayed(this.b, AEDetailVideoControllerView.ControllAutoHideDuration);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680044210")) {
            iSurgeon.surgeon$dispatch("-1680044210", new Object[]{this});
            return;
        }
        r().removeCallbacks(this.b);
        f.a.a();
        super.onDestroy();
    }

    public final View r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "673109326")) {
            return (View) iSurgeon.surgeon$dispatch("673109326", new Object[]{this});
        }
        Object value = this.a.getValue();
        kotlin.jvm.internal.i.e(value, "<get-rootView>(...)");
        return (View) value;
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
