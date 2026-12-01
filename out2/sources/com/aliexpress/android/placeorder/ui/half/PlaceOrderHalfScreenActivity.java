package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPrivateCodePresenter;
import com.aliexpress.android.moduleaisku.viewmodel.u0;
import com.aliexpress.android.moduleaisku.viewmodel.v0;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.android.placeorder.ui.ValidatePhoneManager;
import com.aliexpress.android.placeorder.ui.ahe.PlaceOrderAHEAdapterDelegate;
import com.aliexpress.android.placeorder.usecase.half.LaunchDecision;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.placeorder.biz.ui.dialog.PageErrorDialog;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.fragments.SkyRuBanLoginDialogFragment;
import com.aliexpress.sky.user.ui.fragments.base.SkySnsFragment;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.tao.log.TLog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010!0(H\u0016¢\u0006\u0004\b)\u0010*R\u001f\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001f\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002010,\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b2\u0010/R\u0011\u00105\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b4\u0010'¨\u00068"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/half/PlaceOrderHalfScreenActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/service/eventcenter/EventBean;", "eventBean", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", InitSecurityBridge.BLANK_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "onBackPressed", "Lcom/aliexpress/anc/core/container/ANCAdapterHelper;", "helper", "Lcom/aliexpress/android/placeorder/ui/ahe/PlaceOrderAHEAdapterDelegate;", "registerSubPageFloorDelegates", "(Lcom/aliexpress/anc/core/container/ANCAdapterHelper;)Lcom/aliexpress/android/placeorder/ui/ahe/PlaceOrderAHEAdapterDelegate;", "registerSemiComponents", "closeWithExitAnimation$harness_placeorder_release", "closeWithExitAnimation", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "getSPM_B", InitSecurityBridge.BLANK_STRING, "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, "getKvMap", "()Ljava/util/Map;", "Landroidx/lifecycle/LiveData;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "getBottomSticky", "()Landroidx/lifecycle/LiveData;", "bottomSticky", "Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "getAheTemplates", "aheTemplates", "getHasKrAgreementFloor", "hasKrAgreementFloor", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PlaceOrderHalfScreenActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public SemiRenderViewModel b;

    @Nullable
    public FrameLayout d;
    public boolean e;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.f f;
    public ValidatePhoneManager g;

    @Nullable
    public com.aliexpress.android.placeorder.ui.popup.i h;

    @Nullable
    public d90.e i;

    @Nullable
    public SemiNavigationView j;

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.half.d a = new com.aliexpress.android.placeorder.usecase.half.d();

    @NotNull
    public final Handler c = new Handler(Looper.getMainLooper());

    public static final class b implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PlaceOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1 a;

        public b(PlaceOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1 placeOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1) {
            this.a = placeOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-607953436")) {
                iSurgeon.surgeon$dispatch("-607953436", new Object[]{this, animation});
            } else {
                invoke();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-176330992")) {
                iSurgeon.surgeon$dispatch("-176330992", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1632499651")) {
                iSurgeon.surgeon$dispatch("-1632499651", new Object[]{this, animation});
            }
        }
    }

    public static final void access$handleDialogAction(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, DialogData.ActionBtn actionBtn, DialogData dialogData, String str, final d90.e eVar) {
        placeOrderHalfScreenActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717556270")) {
            iSurgeon.surgeon$dispatch("1717556270", new Object[]{placeOrderHalfScreenActivity, actionBtn, dialogData, str, eVar});
            return;
        }
        SemiRenderViewModel semiRenderViewModel = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = semiRenderViewModel.e1();
        if (gVarE1 == null) {
            return;
        }
        SemiRenderViewModel semiRenderViewModel2 = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.usecase.b bVarG1 = semiRenderViewModel2.g1();
        if (bVarG1 != null ? bVarG1.a(gVarE1, actionBtn, dialogData, str, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$handleDialogAction$shouldDismiss$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m892invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m892invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "625950257")) {
                    iSurgeon2.surgeon$dispatch("625950257", new Object[]{this});
                } else {
                    eVar.c();
                }
            }
        }) : false) {
            eVar.c();
        }
    }

    public static final void access$trackDialogButtonClick(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, DialogData.ActionBtn actionBtn) {
        ke.f fVarE;
        WithUtParams.UtParams utParams;
        String str;
        placeOrderHalfScreenActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089931138")) {
            iSurgeon.surgeon$dispatch("-2089931138", new Object[]{placeOrderHalfScreenActivity, actionBtn});
            return;
        }
        SemiRenderViewModel semiRenderViewModel = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = semiRenderViewModel.e1();
        if (gVarE1 == null || (fVarE = gVarE1.e()) == null || (utParams = actionBtn.utParams) == null || (str = utParams.clickName) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            HashMap<String, String> map = utParams.args;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            ke.i.F(fVarE.getPage(), str, linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void n(d80.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930638404")) {
            iSurgeon.surgeon$dispatch("930638404", new Object[]{eVar});
            return;
        }
        if (eVar instanceof d80.e.c) {
            TLog.logw("placeOrder", "SemiRender", "semi render loading");
            return;
        }
        if (eVar instanceof d80.e.d) {
            TLog.logw("placeOrder", "SemiRender", "semi render rendered");
            return;
        }
        if (eVar instanceof d80.e.b) {
            TLog.logw("placeOrder", "SemiRender", "semi render loaded");
        } else if (eVar instanceof d80.e.a) {
            TLog.loge("placeOrder", "SemiRender", "semi render empty: " + ((d80.e.a) eVar).a());
        }
    }

    public static void o(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929571094")) {
            iSurgeon.surgeon$dispatch("-1929571094", new Object[]{placeOrderHalfScreenActivity, view});
        } else {
            placeOrderHalfScreenActivity.closeWithExitAnimation$harness_placeorder_release();
        }
    }

    public static WindowInsetsCompat p(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203537597")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-203537597", new Object[]{view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "view");
        o1.b bVarF = windowInsetsCompat.a.f(7);
        kotlin.jvm.internal.i.e(bVarF, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), bVarF.d);
        return windowInsetsCompat;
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
    public static void q(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793113569")) {
            iSurgeon.surgeon$dispatch("793113569", new Object[]{placeOrderHalfScreenActivity, bool});
            return;
        }
        kotlin.jvm.internal.i.e(bool, InsAccessToken.CREATED);
        if (bool.booleanValue()) {
            Intent intent = new Intent();
            intent.putExtra(PlaceOrderActivity.EXTRA_FILL_CARD_ORDER_SUCCESS, true);
            placeOrderHalfScreenActivity.setResult(-1, intent);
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
    public static void r(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, PlaceOrderViewModel.b bVar) {
        Bundle extras;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741136400")) {
            iSurgeon.surgeon$dispatch("-741136400", new Object[]{placeOrderHalfScreenActivity, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        SemiRenderViewModel semiRenderViewModel = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel.p1().m((Object) null);
        Intent intent = new Intent((Context) placeOrderHalfScreenActivity, (Class<?>) PlaceOrderActivity.class);
        Intent intent2 = placeOrderHalfScreenActivity.getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            intent.putExtras(extras);
        }
        intent.putExtra("asyncCacheId", bVar.a());
        intent.putExtra("methodCode", bVar.c());
        intent.putExtra("checkoutMode", bVar.b());
        placeOrderHalfScreenActivity.startActivityForResult(intent, PlaceOrderActivity.REQUEST_CODE_FILL_CARD);
    }

    public static void s(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193882454")) {
            iSurgeon.surgeon$dispatch("1193882454", new Object[]{placeOrderHalfScreenActivity, dialogData});
            return;
        }
        if (dialogData != null) {
            placeOrderHalfScreenActivity.w(dialogData);
            SemiRenderViewModel semiRenderViewModel = placeOrderHalfScreenActivity.b;
            if (semiRenderViewModel != null) {
                semiRenderViewModel.h1().m((Object) null);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void t(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1492382426")) {
            iSurgeon.surgeon$dispatch("1492382426", new Object[]{placeOrderHalfScreenActivity, map});
            return;
        }
        if (map == null) {
            return;
        }
        SemiRenderViewModel semiRenderViewModel = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel.Q().m((Object) null);
        SemiRenderViewModel semiRenderViewModel2 = placeOrderHalfScreenActivity.b;
        if (semiRenderViewModel2 != null) {
            semiRenderViewModel2.P1(map);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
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
    public static boolean u(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526359126")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-526359126", new Object[]{placeOrderHalfScreenActivity, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.m) {
            Toast.makeText((Context) placeOrderHalfScreenActivity, (CharSequence) ((e80.a.m) aVar).a(), 0).show();
            return true;
        }
        if (aVar instanceof e80.a.l) {
            placeOrderHalfScreenActivity.w(((e80.a.l) aVar).a());
            return true;
        }
        if (!(aVar instanceof e80.a.i)) {
            return false;
        }
        placeOrderHalfScreenActivity.finish();
        return true;
    }

    public static void v(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561242215")) {
            iSurgeon.surgeon$dispatch("-1561242215", new Object[]{placeOrderHalfScreenActivity, pageConfig});
            return;
        }
        SemiNavigationView semiNavigationView = placeOrderHalfScreenActivity.j;
        if (semiNavigationView != null) {
            String mTopHeadTitle = pageConfig.getMTopHeadTitle();
            if (mTopHeadTitle == null || w.E(mTopHeadTitle)) {
                mTopHeadTitle = null;
            }
            semiNavigationView.bindTitle(mTopHeadTitle);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1, kv1.a] */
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
    public final void closeWithExitAnimation$harness_placeorder_release() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261511173")) {
            iSurgeon.surgeon$dispatch("-261511173", new Object[]{this});
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        FrameLayout frameLayout = this.d;
        Animation animation = null;
        if (frameLayout != null) {
            try {
                obj = Result.constructor-impl(AnimationUtils.loadAnimation(this, 2130772130));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            animation = (Animation) (Result.isFailure-impl(obj) ? null : obj);
        }
        ?? r2 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$closeWithExitAnimation$finishWithoutWindowTransition$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m891invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m891invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1606545804")) {
                    iSurgeon2.surgeon$dispatch("1606545804", new Object[]{this});
                } else {
                    this.this$0.finish();
                    this.this$0.overridePendingTransition(0, 0);
                }
            }
        };
        if (frameLayout == null || animation == null) {
            r2.invoke();
        } else {
            animation.setAnimationListener(new b(r2));
            frameLayout.startAnimation(animation);
        }
    }

    @Nullable
    public final LiveData<List<AHETemplateItem>> getAheTemplates() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234008308")) {
            return (LiveData) iSurgeon.surgeon$dispatch("234008308", new Object[]{this});
        }
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            return null;
        }
        if (semiRenderViewModel != null) {
            return semiRenderViewModel.c1();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    @Nullable
    public final LiveData<List<IAncItemModel>> getBottomSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705460325")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-705460325", new Object[]{this});
        }
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            return null;
        }
        if (semiRenderViewModel != null) {
            return semiRenderViewModel.H();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public final boolean getHasKrAgreementFloor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003627948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1003627948", new Object[]{this})).booleanValue();
        }
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            return false;
        }
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        List list = (List) semiRenderViewModel.L().d();
        if (list != null) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((IAncItemModel) it.next()) instanceof j80.a) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618426801")) {
            return (Map) iSurgeon.surgeon$dispatch("-618426801", new Object[]{this});
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("saasRegion", "aeg")});
        linkedHashMapK.put("ai_po", "true");
        try {
            SemiRenderViewModel semiRenderViewModel = this.b;
            if (semiRenderViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            linkedHashMapK.putAll(semiRenderViewModel.E1(null));
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMapK;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMapK;
        }
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-421128560") ? (String) iSurgeon.surgeon$dispatch("-421128560", new Object[]{this}) : "PlaceOrder";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1018008888") ? (String) iSurgeon.surgeon$dispatch("-1018008888", new Object[]{this}) : "placeorder";
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477931716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1477931716", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730078297")) {
            iSurgeon.surgeon$dispatch("-1730078297", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 9043 || resultCode != -1) {
            SemiRenderViewModel semiRenderViewModel = this.b;
            if (semiRenderViewModel != null) {
                semiRenderViewModel.j1().a(new e80.a.C0106a(requestCode, resultCode, data));
                return;
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
        if (data != null ? data.getBooleanExtra(PlaceOrderActivity.EXTRA_FILL_CARD_ORDER_SUCCESS, false) : false) {
            finish();
            return;
        }
        Serializable serializableExtra = data != null ? data.getSerializableExtra(PlaceOrderActivity.EXTRA_FILL_CARD_ROLLBACK) : null;
        Map<String, String> map = serializableExtra instanceof Map ? (Map) serializableExtra : null;
        if (map != null) {
            SemiRenderViewModel semiRenderViewModel2 = this.b;
            if (semiRenderViewModel2 != null) {
                semiRenderViewModel2.P1(map);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966394919")) {
            iSurgeon.surgeon$dispatch("-1966394919", new Object[]{this});
            return;
        }
        d90.e eVar = this.i;
        if (eVar != null) {
            eVar.c();
        }
        this.i = null;
        if (getSupportFragmentManager().D() < 1) {
            closeWithExitAnimation$harness_placeorder_release();
            return;
        }
        try {
            getSupportFragmentManager().P();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Map<String, String> linkedHashMap;
        Bundle extras;
        int iIntValue;
        g2.d cVar;
        String string;
        IProcedure activityProcedure;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820559750")) {
            iSurgeon.surgeon$dispatch("-1820559750", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1049172228")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-1049172228", new Object[]{this});
        } else {
            linkedHashMap = new LinkedHashMap<>();
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                for (String str : extras.keySet()) {
                    kotlin.jvm.internal.i.e(str, "key");
                    Object obj = extras.get(str);
                    linkedHashMap.put(str, obj != null ? obj.toString() : null);
                }
            }
        }
        com.aliexpress.android.placeorder.usecase.half.d dVar = this.a;
        dVar.c(linkedHashMap);
        if (dVar.b(j61.a.b().k()) == LaunchDecision.NEED_LOGIN) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "533293156")) {
                iSurgeon3.surgeon$dispatch("533293156", new Object[]{this});
            } else {
                try {
                    j61.a.b().s(this, new e());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        setContentView(2131559429);
        boolean z = savedInstanceState == null;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1239922622")) {
            iSurgeon4.surgeon$dispatch("-1239922622", new Object[]{this, Boolean.valueOf(z)});
        } else {
            FrameLayout frameLayout = (FrameLayout) findViewById(2131365452);
            FrameLayout frameLayout2 = (FrameLayout) findViewById(2131365445);
            this.d = frameLayout2;
            SemiNavigationView semiNavigationView = (SemiNavigationView) findViewById(2131365447);
            this.j = semiNavigationView;
            semiNavigationView.setOnCloseClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$initSemiContainer$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m893invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m893invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1370044817")) {
                        iSurgeon5.surgeon$dispatch("1370044817", new Object[]{this});
                    } else {
                        this.this$0.closeWithExitAnimation$harness_placeorder_release();
                    }
                }
            });
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1655221271")) {
                iIntValue = ((Integer) iSurgeon5.surgeon$dispatch("1655221271", new Object[]{this})).intValue();
            } else {
                int i2 = getResources().getDisplayMetrics().heightPixels;
                int dimensionPixelSize = getResources().getDimensionPixelSize(2131165933);
                iIntValue = ((int) ((i2 - dimensionPixelSize) * 0.8f)) + dimensionPixelSize;
            }
            layoutParams.height = iIntValue;
            frameLayout2.setLayoutParams(layoutParams);
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.half.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            PlaceOrderHalfScreenActivity.o((PlaceOrderHalfScreenActivity) this, view);
                            break;
                        case 1:
                            SkyRuBanLoginDialogFragment.E2((SkyRuBanLoginDialogFragment) this, view);
                            break;
                        case 2:
                            SkySnsFragment.O2((SkySnsFragment) this, view);
                            break;
                        default:
                            PageErrorDialog.I2((PageErrorDialog) this, view);
                            break;
                    }
                }
            });
            if (z) {
                try {
                    frameLayout2.startAnimation(AnimationUtils.loadAnimation(this, 2130772129));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1434461180")) {
            iSurgeon6.surgeon$dispatch("-1434461180", new Object[]{this});
        } else {
            oi.d.g(this);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-921542110")) {
            iSurgeon7.surgeon$dispatch("-921542110", new Object[]{this});
        } else if (Build.VERSION.SDK_INT >= 35) {
            Window window = getWindow();
            View decorView = getWindow().getDecorView();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                cVar = new g2.d(window);
            } else {
                cVar = i3 >= 26 ? new g2.c(window, decorView) : i3 >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
            }
            cVar.a(true);
            FrameLayout frameLayout3 = this.d;
            if (frameLayout3 != null) {
                bn0.p pVar = new bn0.p();
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.u(frameLayout3, pVar);
            }
        }
        try {
            if (j61.a.b().k() && (activityProcedure = ProcedureManagerProxy.PROXY.getActivityProcedure(this)) != null) {
                LoginInfo loginInfoC = j61.a.b().c();
                String str2 = loginInfoC != null ? loginInfoC.adminSeq : null;
                if (str2 == null) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                activityProcedure.addProperty(InitSecurityBridge.ARGS_USER_ID, str2);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
        c80.a aVar = c80.a.a;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "applicationContext");
        this.b = aVar.j(applicationContext, aVar.b());
        AEFrontPaymentEngine aEFrontPaymentEngine = new AEFrontPaymentEngine();
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel.u1().b0(aEFrontPaymentEngine);
        com.aliexpress.android.placeorder.usecase.f fVar = new com.aliexpress.android.placeorder.usecase.f(getWhiteScreenRecorder());
        this.f = fVar;
        SemiRenderViewModel semiRenderViewModel2 = this.b;
        if (semiRenderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel2.M1(fVar);
        com.aliexpress.android.placeorder.usecase.f fVar2 = this.f;
        if (fVar2 != null) {
            fVar2.d(false);
        }
        SemiRenderViewModel semiRenderViewModel3 = this.b;
        if (semiRenderViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        this.g = new ValidatePhoneManager(this, semiRenderViewModel3.j1());
        SemiRenderViewModel semiRenderViewModel4 = this.b;
        if (semiRenderViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel4.K1(new kv1.l<PageConfig.CODInfo, Boolean>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity.onCreate.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(@Nullable PageConfig.CODInfo cODInfo) {
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "-980295016")) {
                    return (Boolean) iSurgeon8.surgeon$dispatch("-980295016", new Object[]{this, cODInfo});
                }
                ValidatePhoneManager validatePhoneManager = PlaceOrderHalfScreenActivity.this.g;
                if (validatePhoneManager != null) {
                    return Boolean.valueOf(validatePhoneManager.a(cODInfo));
                }
                kotlin.jvm.internal.i.o("validatePhoneManager");
                throw null;
            }
        });
        com.aliexpress.android.placeorder.ui.popup.i iVar = new com.aliexpress.android.placeorder.ui.popup.i();
        iVar.e(new kv1.a<com.aliexpress.android.placeorder.viewmodel.g>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$onCreate$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.placeorder.viewmodel.g m894invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "-151965182")) {
                    return (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon8.surgeon$dispatch("-151965182", new Object[]{this});
                }
                SemiRenderViewModel semiRenderViewModel5 = this.this$0.b;
                if (semiRenderViewModel5 != null) {
                    return semiRenderViewModel5.e1();
                }
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        });
        iVar.f();
        this.h = iVar;
        Nav.o(iVar, 3);
        PlaceOrderFragment placeOrderFragment = new PlaceOrderFragment();
        SemiRenderViewModel semiRenderViewModel5 = this.b;
        if (semiRenderViewModel5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderFragment.O2(semiRenderViewModel5);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131363641, placeOrderFragment, (String) null);
        bVar.o(false);
        registerSemiComponents();
        SemiRenderViewModel semiRenderViewModel6 = this.b;
        if (semiRenderViewModel6 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        d80.h hVarU1 = semiRenderViewModel6.u1();
        SemiRenderViewModel semiRenderViewModel7 = this.b;
        if (semiRenderViewModel7 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel6.J1(new com.aliexpress.android.placeorder.ui.g(hVarU1, semiRenderViewModel7.j1(), this, this));
        SemiRenderViewModel semiRenderViewModel8 = this.b;
        if (semiRenderViewModel8 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel8.X1(dVar.a());
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1300986673")) {
            iSurgeon8.surgeon$dispatch("1300986673", new Object[]{this});
        } else {
            JSONObject jSONObject = new JSONObject();
            Intent intent2 = getIntent();
            Bundle extras2 = intent2 != null ? intent2.getExtras() : null;
            if (extras2 != null) {
                for (String str3 : extras2.keySet()) {
                    Object obj2 = extras2.get(str3);
                    if (obj2 == null || (string = obj2.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject.put(str3, string);
                }
                try {
                    ke.i.B(this, false, i0.g(new Pair[]{new Pair("intentParams", jSONObject.toString())}));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th4) {
                    Result.constructor-impl(kotlin.g.a(th4));
                }
            }
        }
        try {
            IProcedure activityProcedure2 = ProcedureManagerProxy.PROXY.getActivityProcedure(this);
            kotlin.jvm.internal.i.e(activityProcedure2, "PROXY.getActivityProcedure(this)");
            for (Map.Entry<String, String> entry : f80.e.a.a().entrySet()) {
                activityProcedure2.addProperty(entry.getKey(), entry.getValue());
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "1086985965")) {
            iSurgeon9.surgeon$dispatch("1086985965", new Object[]{this});
        } else {
            SemiRenderViewModel semiRenderViewModel9 = this.b;
            if (semiRenderViewModel9 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel9.r1().f(this, new com.alibaba.global.verifysdk.password.b(this, 1));
            SemiRenderViewModel semiRenderViewModel10 = this.b;
            if (semiRenderViewModel10 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel10.j1().e(new e80.b() { // from class: com.aliexpress.android.placeorder.ui.half.a
                @Override // e80.b
                public final boolean G0(e80.a aVar2) {
                    return PlaceOrderHalfScreenActivity.u(this.a, aVar2);
                }
            });
            SemiRenderViewModel semiRenderViewModel11 = this.b;
            if (semiRenderViewModel11 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel11.h1().f(this, new com.alibaba.global.verifysdk.password.d(this, 1));
            SemiRenderViewModel semiRenderViewModel12 = this.b;
            if (semiRenderViewModel12 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel12.p1().f(this, new com.alibaba.global.verifysdk.password.e(this, 2));
            SemiRenderViewModel semiRenderViewModel13 = this.b;
            if (semiRenderViewModel13 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel13.R0().f(this, new u0(this, 1));
            SemiRenderViewModel semiRenderViewModel14 = this.b;
            if (semiRenderViewModel14 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel14.Q().f(this, new v0(this, 1));
            SemiRenderViewModel semiRenderViewModel15 = this.b;
            if (semiRenderViewModel15 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            semiRenderViewModel15.H0().f(this, new com.aliexpress.android.placeorder.ui.half.b());
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountName", AHEPrivateCodePresenter.GET_COUPON_SUCCESS_EVENT_ID), EventType.build("tax_dialog_event", 0), EventType.build("PlaceOrderEvent", 101), EventType.build("UpdateShippingMethodEvent", 101), EventType.build("appPreOrderPopxRealTimeNotification", 0), EventType.build("PLACE_ORDER_PAYMENT_COMPONENT_VISIBLE", 0), EventType.build("clearance_retain_coupon_continue", 0)});
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832374214")) {
            iSurgeon.surgeon$dispatch("-832374214", new Object[]{this});
            return;
        }
        this.c.removeCallbacksAndMessages(null);
        d90.e eVar = this.i;
        if (eVar != null) {
            eVar.c();
        }
        Nav.o((Nav.c) null, 3);
        this.h = null;
        EventCenter.b().f(this);
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AEFrontPaymentEngine aEFrontPaymentEngineU = semiRenderViewModel.u1().u();
        if (aEFrontPaymentEngineU != null) {
            aEFrontPaymentEngineU.E();
        }
        SemiRenderViewModel semiRenderViewModel2 = this.b;
        if (semiRenderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        semiRenderViewModel2.u1().I();
        ValidatePhoneManager validatePhoneManager = this.g;
        if (validatePhoneManager != null) {
            if (validatePhoneManager == null) {
                kotlin.jvm.internal.i.o("validatePhoneManager");
                throw null;
            }
            validatePhoneManager.b();
        }
        super.onDestroy();
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        com.aliexpress.android.placeorder.usecase.f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44655220")) {
            iSurgeon.surgeon$dispatch("44655220", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "appPreOrderPopxRealTimeNotification")) {
            Object object = eventBean.getObject();
            JSONObject jSONObject = object instanceof JSONObject ? (JSONObject) object : null;
            if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("action") : null, "receiveSuccess")) {
                SemiRenderViewModel semiRenderViewModel = this.b;
                if (semiRenderViewModel != null) {
                    semiRenderViewModel.j1().a(new e80.a.o(com.alibaba.global.payment.cards.d.a("actionType", "REFRESH")));
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "PLACE_ORDER_PAYMENT_COMPONENT_VISIBLE") && (fVar = this.f) != null) {
            fVar.a();
        }
        SemiRenderViewModel semiRenderViewModel2 = this.b;
        if (semiRenderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        d80.g gVarJ1 = semiRenderViewModel2.j1();
        String eventName = eventBean.getEventName();
        kotlin.jvm.internal.i.e(eventName, "bean.eventName");
        gVarJ1.a(new e80.a.f(eventName, eventBean.getEventId(), eventBean.getObject()));
    }

    public void onPause() {
        View view;
        Object objFindViewById;
        RecyclerView recyclerView;
        int childCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758402174")) {
            iSurgeon.surgeon$dispatch("1758402174", new Object[]{this});
            return;
        }
        super.onPause();
        Fragment fragmentA = getSupportFragmentManager().A(2131363641);
        if (fragmentA != null && (view = fragmentA.getView()) != null && (objFindViewById = view.findViewById(2131362218)) != null) {
            ANCContainerView aNCContainerView = objFindViewById instanceof ANCContainerView ? (ANCContainerView) objFindViewById : null;
            if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
                childCount = recyclerView.getChildCount();
            }
        }
        com.aliexpress.android.placeorder.usecase.f fVar = this.f;
        if (fVar != null) {
            fVar.c(childCount);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323679049")) {
            iSurgeon.surgeon$dispatch("323679049", new Object[]{this});
        } else {
            super.onResume();
            Nav.o(this.h, 3);
        }
    }

    public void registerSemiComponents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390484050")) {
            iSurgeon.surgeon$dispatch("-1390484050", new Object[]{this});
        }
    }

    @Nullable
    public final PlaceOrderAHEAdapterDelegate registerSubPageFloorDelegates(@NotNull ANCAdapterHelper helper) {
        x0 x0VarL2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069893286")) {
            return (PlaceOrderAHEAdapterDelegate) iSurgeon.surgeon$dispatch("-1069893286", new Object[]{this, helper});
        }
        kotlin.jvm.internal.i.f(helper, "helper");
        PlaceOrderFragment placeOrderFragmentA = getSupportFragmentManager().A(2131363641);
        PlaceOrderFragment placeOrderFragment = placeOrderFragmentA instanceof PlaceOrderFragment ? placeOrderFragmentA : null;
        if (placeOrderFragment == null || (x0VarL2 = placeOrderFragment.L2()) == null) {
            return null;
        }
        return com.aliexpress.android.placeorder.ui.i.a.b(helper, x0VarL2, new kv1.a<com.aliexpress.android.placeorder.viewmodel.g>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity.registerSubPageFloorDelegates.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.placeorder.viewmodel.g m895invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1236414404")) {
                    return (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon2.surgeon$dispatch("-1236414404", new Object[]{this});
                }
                if (PlaceOrderHalfScreenActivity.this.b == null) {
                    return null;
                }
                SemiRenderViewModel semiRenderViewModel = PlaceOrderHalfScreenActivity.this.b;
                if (semiRenderViewModel != null) {
                    return semiRenderViewModel.e1();
                }
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        });
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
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
    public final void w(DialogData dialogData) {
        ArrayList arrayList;
        ke.f fVarE;
        WithUtParams.UtParams utParams;
        String str;
        HashMap<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634246562")) {
            iSurgeon.surgeon$dispatch("-1634246562", new Object[]{this, dialogData});
            return;
        }
        List<DialogData.ActionBtn> actionBtns = dialogData.getActionBtns();
        if (actionBtns != null) {
            List<DialogData.ActionBtn> list = actionBtns;
            arrayList = new ArrayList(s.m(list));
            for (DialogData.ActionBtn actionBtn : list) {
                arrayList.add(new d90.e.a(actionBtn.getTitle(), actionBtn.getStyle()));
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        boolean z = kotlin.jvm.internal.i.a(dialogData.getSceneCode(), DialogData.SCENE_CODE_ADDRESS_NEED_REPLENISH) || kotlin.jvm.internal.i.a(dialogData.getSceneCode(), DialogData.SCENE_CODE_BRAZIL_CPF_IS_NULL);
        d90.e eVar = dialogData.getBtnAlignType() == 1 ? new d90.e(this) : new d90.b(this);
        d90.e.p(d90.e.q(eVar.y(8388611, dialogData.getTitle()), dialogData.getContent(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$showDialog$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1040607471")) {
                    iSurgeon2.surgeon$dispatch("1040607471", new Object[]{this, str2});
                } else {
                    kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
                    Nav.d(this.this$0).z(str2);
                }
            }
        }, 0, 4).x(dialogData.getHelpText(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity$showDialog$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1051923598")) {
                    iSurgeon2.surgeon$dispatch("1051923598", new Object[]{this, str2});
                } else {
                    kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
                    Nav.d(this.this$0).z(str2);
                }
            }
        }), true, 2).n(z).t(arrayList, new d(dialogData, this, z, eVar)).z();
        this.i = eVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-663199188")) {
            iSurgeon2.surgeon$dispatch("-663199188", new Object[]{this, dialogData});
            return;
        }
        SemiRenderViewModel semiRenderViewModel = this.b;
        if (semiRenderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = semiRenderViewModel.e1();
        if (gVarE1 == null || (fVarE = gVarE1.e()) == null || (utParams = dialogData.utParams) == null || (str = utParams.expName) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            WithUtParams.UtParams utParams2 = dialogData.utParams;
            if (utParams2 != null && (map = utParams2.args) != null) {
                linkedHashMap.putAll(map);
            }
            ke.i.f(fVarE.getPage(), str, linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
