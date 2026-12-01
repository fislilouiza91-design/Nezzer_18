package com.aliexpress.android.placeorder.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.t;
import com.alibaba.global.payment.ui.viewholder2.v;
import com.alibaba.global.payment.ui.viewholder2.x;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPrivateCodePresenter;
import com.aliexpress.android.placeorder.repo.o;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.types.popup.GlobalPopupData;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;
import com.aliexpress.android.placeorder.ui.widget.dialog.TransactionCommonDialog;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.global.payment.front.AECardFormPaymentEngine;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bonus.rep.BonusHistoryRepository;
import com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.tao.log.TLog;
import java.io.Serializable;
import java.util.ArrayList;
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
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001bJ\u001d\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0!H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/PlaceOrderActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/service/eventcenter/EventBean;", "eventBean", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", InitSecurityBridge.BLANK_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "onBackPressed", InitSecurityBridge.BLANK_STRING, "onSupportNavigateUp", "()Z", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "getSPM_B", "needTrack", InitSecurityBridge.BLANK_STRING, "getKvMap", "()Ljava/util/Map;", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PlaceOrderActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EXTRA_FILL_CARD_ORDER_SUCCESS = "fillCardOrderSuccess";

    @NotNull
    public static final String EXTRA_FILL_CARD_ROLLBACK = "fillCardRollbackParams";

    @NotNull
    public static final String GLOBAL_URL = "https://m.aliexpress.com/app/place_order.html";

    @NotNull
    public static final String REDIRECT_TO_STEP_PO_KEY = "redirectToStepPo";
    public static final int REQUEST_CODE_FILL_CARD = 9043;

    @NotNull
    public static final String STEP_MODE_KEY = "showStepMode";
    public PlaceOrderViewModel a;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.f b;

    @Nullable
    public com.aliexpress.android.placeorder.ui.popup.i c;
    public PlaceOrderHeaderView d;

    @Nullable
    public PopupWindow e;
    public m g;

    @Nullable
    public d90.e h;

    @Nullable
    public Pair<String, ? extends View> j;

    @Nullable
    public TransactionCommonDialog k;
    public ValidatePhoneManager l;

    @NotNull
    public final Handler f = new Handler(Looper.getMainLooper());

    @NotNull
    public final e0<String> i = new e0<>();

    @NotNull
    public Map<String, ? extends Object> m = i0.e();

    public static final class b implements d90.e.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ DialogData a;
        public final /* synthetic */ PlaceOrderActivity b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ d90.e d;

        public b(DialogData dialogData, PlaceOrderActivity placeOrderActivity, boolean z, d90.e eVar) {
            this.a = dialogData;
            this.b = placeOrderActivity;
            this.c = z;
            this.d = eVar;
        }

        @Override // d90.e.b
        public final void a(int i, @NotNull d90.e.a aVar) {
            DialogData.ActionBtn actionBtn;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1929633878")) {
                iSurgeon.surgeon$dispatch("1929633878", new Object[]{this, Integer.valueOf(i), aVar});
                return;
            }
            DialogData dialogData = this.a;
            List<DialogData.ActionBtn> actionBtns = dialogData.getActionBtns();
            if (actionBtns == null || (actionBtn = (DialogData.ActionBtn) y.J(i, actionBtns)) == null) {
                return;
            }
            PlaceOrderActivity placeOrderActivity = this.b;
            PlaceOrderActivity.access$trackDialogButtonClick(placeOrderActivity, actionBtn);
            d90.e eVar = this.d;
            PlaceOrderActivity.access$handleDialogAction(placeOrderActivity, actionBtn, dialogData, this.c ? eVar.e() : InitSecurityBridge.BLANK_STRING, eVar);
        }
    }

    public static WindowInsetsCompat A(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192403303")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1192403303", new Object[]{view, windowInsetsCompat});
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
    public static void C(PlaceOrderActivity placeOrderActivity, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189213771")) {
            iSurgeon.surgeon$dispatch("189213771", new Object[]{placeOrderActivity, bool});
            return;
        }
        kotlin.jvm.internal.i.e(bool, InsAccessToken.CREATED);
        if (bool.booleanValue()) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_FILL_CARD_ORDER_SUCCESS, true);
            placeOrderActivity.setResult(-1, intent);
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
    public static void D(PlaceOrderActivity placeOrderActivity, d80.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811763096")) {
            iSurgeon.surgeon$dispatch("-1811763096", new Object[]{placeOrderActivity, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel.o1().m((Object) null);
        Intent intent = new Intent((Context) placeOrderActivity, (Class<?>) PlaceOrderActivity.class);
        Map<String, Object> mapA = d80.b.f.a(bVar, placeOrderActivity.m);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1961834163")) {
            iSurgeon2.surgeon$dispatch("1961834163", new Object[]{placeOrderActivity, intent, mapA});
        } else {
            for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    intent.putExtra(key, (String) value);
                } else if (value instanceof Boolean) {
                    intent.putExtra(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    intent.putExtra(key, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    intent.putExtra(key, ((Number) value).longValue());
                } else if (value instanceof Serializable) {
                    intent.putExtra(key, (Serializable) value);
                } else if (value != null) {
                    intent.putExtra(key, value.toString());
                }
            }
        }
        placeOrderActivity.startActivity(intent);
    }

    public static final void access$handleDialogAction(PlaceOrderActivity placeOrderActivity, DialogData.ActionBtn actionBtn, DialogData dialogData, String str, final d90.e eVar) {
        placeOrderActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685322106")) {
            iSurgeon.surgeon$dispatch("-685322106", new Object[]{placeOrderActivity, actionBtn, dialogData, str, eVar});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        if (gVarE1 == null) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel2 = placeOrderActivity.a;
        if (placeOrderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.usecase.b bVarG1 = placeOrderViewModel2.g1();
        if (bVarG1 != null ? bVarG1.a(gVarE1, actionBtn, dialogData, str, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$handleDialogAction$shouldDismiss$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m867invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m867invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-28353831")) {
                    iSurgeon2.surgeon$dispatch("-28353831", new Object[]{this});
                } else {
                    eVar.c();
                }
            }
        }) : false) {
            eVar.c();
        }
    }

    public static final void access$trackDialogButtonClick(PlaceOrderActivity placeOrderActivity, DialogData.ActionBtn actionBtn) {
        WithUtParams.UtParams utParams;
        String str;
        placeOrderActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786843434")) {
            iSurgeon.surgeon$dispatch("-786843434", new Object[]{placeOrderActivity, actionBtn});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null || (utParams = actionBtn.utParams) == null || (str = utParams.clickName) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            HashMap<String, String> map = utParams.args;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            ke.i.F(fVar.getPage(), str, linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void n(PlaceOrderActivity placeOrderActivity, DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034401334")) {
            iSurgeon.surgeon$dispatch("1034401334", new Object[]{placeOrderActivity, dialogData});
            return;
        }
        if (dialogData != null) {
            placeOrderActivity.F(dialogData);
            PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
            if (placeOrderViewModel != null) {
                placeOrderViewModel.h1().m((Object) null);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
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
    public static void o(PlaceOrderActivity placeOrderActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5844944")) {
            iSurgeon.surgeon$dispatch("5844944", new Object[]{placeOrderActivity, str});
            return;
        }
        placeOrderActivity.H("GetViewByData_HouyiPop");
        placeOrderActivity.j = null;
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (iGlobalHouyiFacadeService != null) {
            iGlobalHouyiFacadeService.showPopLayerByData(placeOrderActivity, str, new e(placeOrderActivity, str));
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
    public static void p(PlaceOrderActivity placeOrderActivity, GlobalPopupData globalPopupData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107695655")) {
            iSurgeon.surgeon$dispatch("107695655", new Object[]{placeOrderActivity, globalPopupData});
            return;
        }
        if (globalPopupData != null) {
            Bundle bundle = new Bundle();
            bundle.putString("floatFragDataKey", globalPopupData.popupData);
            Nav.d(placeOrderActivity).C(bundle).z("https://m.aliexpress.com/trade/bottom_sheet/ahe.html");
            PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
            if (placeOrderViewModel != null) {
                placeOrderViewModel.s1().m((Object) null);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void q(PlaceOrderActivity placeOrderActivity, OrderTotalData.PriceReminder priceReminder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974061317")) {
            iSurgeon.surgeon$dispatch("-974061317", new Object[]{placeOrderActivity, priceReminder});
            return;
        }
        m mVar = placeOrderActivity.g;
        if (mVar != null) {
            mVar.d(priceReminder);
        } else {
            kotlin.jvm.internal.i.o("priceReminderManager");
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
    public static void r(PlaceOrderActivity placeOrderActivity, PageConfig pageConfig) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63264269")) {
            iSurgeon.surgeon$dispatch("-63264269", new Object[]{placeOrderActivity, pageConfig});
            return;
        }
        kotlin.jvm.internal.i.e(pageConfig, ManifestProperty.FetchType.CONFIG);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "793423393")) {
            iSurgeon2.surgeon$dispatch("793423393", new Object[]{placeOrderActivity, pageConfig});
        } else {
            String stringExtra = placeOrderActivity.getIntent().getStringExtra(STEP_MODE_KEY);
            PlaceOrderHeaderView placeOrderHeaderView = placeOrderActivity.d;
            if (placeOrderHeaderView == null) {
                kotlin.jvm.internal.i.o("headerView");
                throw null;
            }
            String mTopHeadTitle = pageConfig.getMTopHeadTitle();
            if (mTopHeadTitle == null || mTopHeadTitle.length() == 0) {
                mTopHeadTitle = null;
            }
            if (mTopHeadTitle == null) {
                mTopHeadTitle = placeOrderActivity.getString(2131891316);
            }
            placeOrderHeaderView.initToolBar(mTopHeadTitle, pageConfig.getSecurity_title(), pageConfig.getTopHeadCarousel(), stringExtra);
        }
        PageConfig.BubblePopupReminder orderPromotionReminder = pageConfig.getOrderPromotionReminder();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-338710198")) {
            iSurgeon3.surgeon$dispatch("-338710198", new Object[]{placeOrderActivity, orderPromotionReminder});
        } else {
            Handler handler = placeOrderActivity.f;
            handler.removeCallbacksAndMessages(null);
            PopupWindow popupWindow = placeOrderActivity.e;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            placeOrderActivity.e = null;
            if (orderPromotionReminder != null) {
                Long userStayTime = orderPromotionReminder.getUserStayTime();
                handler.postDelayed(new com.aliexpress.android.aeaicart.usecase.g(placeOrderActivity, orderPromotionReminder, i), userStayTime != null ? userStayTime.longValue() : 0L);
            }
        }
        String houyiParam = pageConfig.getHouyiParam();
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        d80.h hVarU1 = placeOrderViewModel.u1();
        if (houyiParam != null) {
            e0<String> e0Var = placeOrderActivity.i;
            if (houyiParam.equals(e0Var.d()) || hVarU1.m() || hVarU1.l()) {
                return;
            }
            e0Var.m(houyiParam);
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
    public static void s(PlaceOrderActivity placeOrderActivity, PlaceOrderViewModel.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400482030")) {
            iSurgeon.surgeon$dispatch("-400482030", new Object[]{placeOrderActivity, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel.p1().m((Object) null);
        Intent intent = new Intent((Context) placeOrderActivity, (Class<?>) PlaceOrderActivity.class);
        for (Map.Entry<String, ? extends Object> entry : placeOrderActivity.m.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                intent.putExtra(key, (String) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                intent.putExtra(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                intent.putExtra(key, ((Number) value).longValue());
            } else if (value instanceof Serializable) {
                intent.putExtra(key, (Serializable) value);
            } else if (value != null) {
                intent.putExtra(key, value.toString());
            }
        }
        intent.putExtra("asyncCacheId", bVar.a());
        intent.putExtra("methodCode", bVar.c());
        intent.putExtra("checkoutMode", bVar.b());
        placeOrderActivity.startActivityForResult(intent, REQUEST_CODE_FILL_CARD);
    }

    public static void t(PlaceOrderActivity placeOrderActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574067087")) {
            iSurgeon.surgeon$dispatch("1574067087", new Object[]{placeOrderActivity});
            return;
        }
        PopupWindow popupWindow = placeOrderActivity.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackRetainDialog$default(PlaceOrderActivity placeOrderActivity, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = i0.e();
        }
        placeOrderActivity.L(str, map);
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
    public static void u(PlaceOrderActivity placeOrderActivity, PageConfig.BubblePopupReminder bubblePopupReminder) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172531575")) {
            iSurgeon.surgeon$dispatch("-1172531575", new Object[]{placeOrderActivity, bubblePopupReminder});
            return;
        }
        if (placeOrderActivity.isFinishing() || placeOrderActivity.isDestroyed()) {
            return;
        }
        Fragment fragmentA = placeOrderActivity.getSupportFragmentManager().A(2131363641);
        View viewFindViewWithTag = (fragmentA == null || (view = fragmentA.getView()) == null) ? null : view.findViewWithTag("tag_pay_button");
        if (viewFindViewWithTag == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1852413498")) {
            iSurgeon2.surgeon$dispatch("-1852413498", new Object[]{placeOrderActivity, bubblePopupReminder, viewFindViewWithTag});
        } else if (!placeOrderActivity.isFinishing() && !placeOrderActivity.isDestroyed()) {
            View viewInflate = LayoutInflater.from(placeOrderActivity).inflate(2131559492, (ViewGroup) null);
            boolean zA = kotlin.jvm.internal.i.a(bubblePopupReminder.getImageHover(), Boolean.TRUE);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364713);
            ImageView imageView = (ImageView) viewInflate.findViewById(2131364272);
            if (zA) {
                linearLayout.setVisibility(8);
                imageView.setVisibility(0);
            } else {
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            }
            float f = zA ? 12.0f : 4.0f;
            float f2 = placeOrderActivity.getResources().getDisplayMetrics().density;
            Drawable background = viewInflate.findViewById(2131364613).getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(f * f2);
            }
            EmptyList itemImages = bubblePopupReminder.getItemImages();
            if (itemImages == null) {
                itemImages = EmptyList.INSTANCE;
            }
            if (zA) {
                String str = (String) y.J(0, itemImages);
                if (str != null) {
                    kotlin.jvm.internal.i.e(imageView, "ivHover");
                    placeOrderActivity.E(imageView, str, (int) (80 * f2), (int) (74 * f2));
                }
            } else {
                ImageView imageView2 = (ImageView) viewInflate.findViewById(2131364270);
                View viewFindViewById = viewInflate.findViewById(2131363511);
                ImageView imageView3 = (ImageView) viewInflate.findViewById(2131364271);
                TextView textView = (TextView) viewInflate.findViewById(2131367821);
                int i = (int) (45 * f2);
                String str2 = (String) y.J(0, itemImages);
                if (str2 != null) {
                    kotlin.jvm.internal.i.e(imageView2, "iv1");
                    placeOrderActivity.E(imageView2, str2, i, i);
                }
                if (itemImages.size() >= 2) {
                    viewFindViewById.setVisibility(0);
                    String str3 = (String) y.J(1, itemImages);
                    if (str3 != null) {
                        kotlin.jvm.internal.i.e(imageView3, "iv2");
                        placeOrderActivity.E(imageView3, str3, i, i);
                    }
                    String remainingGoodsNumText = bubblePopupReminder.getRemainingGoodsNumText();
                    if (remainingGoodsNumText != null && remainingGoodsNumText.length() != 0) {
                        textView.setVisibility(0);
                        textView.setText(bubblePopupReminder.getRemainingGoodsNumText());
                    }
                }
            }
            TextView textView2 = (TextView) viewInflate.findViewById(2131367828);
            if (zA) {
                textView2.setMaxLines(2);
                textView2.setMaxWidth(Integer.MAX_VALUE);
            } else {
                textView2.setMaxLines(2);
                textView2.setMaxWidth(com.aliexpress.service.utils.a.a(placeOrderActivity, 170.0f));
            }
            String reminder = bubblePopupReminder.getReminder();
            if (reminder != null) {
                textView2.setText(com.aliexpress.htmlspannable.a.a(textView2, reminder));
            }
            viewInflate.findViewById(2131364161).setOnClickListener(new be1.e(placeOrderActivity, 1));
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int[] iArr = new int[2];
            viewFindViewWithTag.getLocationInWindow(iArr);
            int measuredHeight = (iArr[1] - viewInflate.getMeasuredHeight()) - ((int) (2 * f2));
            View viewFindViewById2 = viewInflate.findViewById(2131364098);
            if (viewFindViewById2 != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd((int) ((viewFindViewWithTag.getWidth() / 2) - (4 * f2)));
                    viewFindViewById2.setLayoutParams(layoutParams);
                }
            }
            int dimensionPixelOffset = placeOrderActivity.getResources().getDimensionPixelOffset(2131166312);
            if (com.aliexpress.service.utils.a.p(placeOrderActivity)) {
                popupWindow.showAtLocation(viewFindViewWithTag, 8388659, dimensionPixelOffset, measuredHeight);
            } else {
                popupWindow.showAtLocation(viewFindViewWithTag, 8388661, dimensionPixelOffset, measuredHeight);
            }
            placeOrderActivity.e = popupWindow;
            placeOrderActivity.J("OrderPromotionReminder_Expose", false);
        }
        Long keepTime = bubblePopupReminder.getKeepTime();
        long jLongValue = keepTime != null ? keepTime.longValue() : 0L;
        if (jLongValue > 0) {
            placeOrderActivity.f.postDelayed(new com.aliexpress.android.moduleaidetail.ui.bottombar.m(placeOrderActivity, 1), jLongValue);
        }
    }

    public static void v(PlaceOrderActivity placeOrderActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042900334")) {
            iSurgeon.surgeon$dispatch("-2042900334", new Object[]{placeOrderActivity, view});
            return;
        }
        placeOrderActivity.J("OrderPromotionReminder_Close", true);
        PopupWindow popupWindow = placeOrderActivity.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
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
    public static void w(PlaceOrderActivity placeOrderActivity, d80.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102911635")) {
            iSurgeon.surgeon$dispatch("-102911635", new Object[]{placeOrderActivity, eVar});
        } else if (eVar instanceof d80.e.a) {
            placeOrderActivity.setResult(0);
            placeOrderActivity.finish();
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
    public static void x(PlaceOrderActivity placeOrderActivity, d80.k kVar) {
        Bundle bundle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293618271")) {
            iSurgeon.surgeon$dispatch("293618271", new Object[]{placeOrderActivity, kVar});
            return;
        }
        if (kVar == null) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel.q1().m((Object) null);
        placeOrderActivity.finish();
        Nav navD = Nav.d(placeOrderActivity);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "168046694")) {
            bundle = (Bundle) iSurgeon2.surgeon$dispatch("168046694", new Object[]{placeOrderActivity, kVar});
        } else {
            LinkedHashMap linkedHashMapM = i0.m(i0.m(i0.j("checkoutMode", placeOrderActivity.m), i0.i(new Pair[]{new Pair(REDIRECT_TO_STEP_PO_KEY, "true"), new Pair("features", kVar.b())})), d80.b.f.b(kVar.a(), kVar.c(), kVar.d()));
            Bundle bundle2 = new Bundle();
            for (Map.Entry entry : linkedHashMapM.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    bundle2.putString(str, (String) value);
                } else if (value instanceof Boolean) {
                    bundle2.putBoolean(str, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    bundle2.putInt(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    bundle2.putLong(str, ((Number) value).longValue());
                } else if (value instanceof Serializable) {
                    bundle2.putSerializable(str, (Serializable) value);
                } else if (value != null) {
                    bundle2.putString(str, value.toString());
                }
            }
            bundle = bundle2;
        }
        navD.C(bundle).z("https://m.aliexpress.com/app/place_order.html?redirectToStepPo=true");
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
    public static void y(PlaceOrderActivity placeOrderActivity, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403508421")) {
            iSurgeon.surgeon$dispatch("403508421", new Object[]{placeOrderActivity, map});
            return;
        }
        if (map == null) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel.Q().m((Object) null);
        Intent intent = new Intent();
        intent.putExtra(EXTRA_FILL_CARD_ROLLBACK, new HashMap(map));
        placeOrderActivity.setResult(-1, intent);
        placeOrderActivity.finish();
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
    public static boolean z(PlaceOrderActivity placeOrderActivity, e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707484648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("707484648", new Object[]{placeOrderActivity, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.m) {
            Toast.makeText((Context) placeOrderActivity, (CharSequence) ((e80.a.m) aVar).a(), 0).show();
            return true;
        }
        if (aVar instanceof e80.a.l) {
            placeOrderActivity.F(((e80.a.l) aVar).a());
            return true;
        }
        if (!(aVar instanceof e80.a.i)) {
            return false;
        }
        PlaceOrderViewModel placeOrderViewModel = placeOrderActivity.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (placeOrderViewModel.u1().E()) {
            PlaceOrderViewModel placeOrderViewModel2 = placeOrderActivity.a;
            if (placeOrderViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (kotlin.jvm.internal.i.a(placeOrderViewModel2.R0().d(), Boolean.TRUE)) {
                Intent intent = new Intent();
                intent.putExtra(EXTRA_FILL_CARD_ORDER_SUCCESS, true);
                placeOrderActivity.setResult(-1, intent);
            }
        }
        placeOrderActivity.finish();
        return true;
    }

    public final void E(ImageView imageView, String str, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049719522")) {
            iSurgeon.surgeon$dispatch("-2049719522", new Object[]{this, imageView, str, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            te.g.n().q(imageView, RequestParams.p().O0(str).S0(i).P(i2).h0());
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
    public final void F(DialogData dialogData) {
        ArrayList arrayList;
        WithUtParams.UtParams utParams;
        String str;
        HashMap<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304640694")) {
            iSurgeon.surgeon$dispatch("1304640694", new Object[]{this, dialogData});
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
        d90.e.p(d90.e.q(eVar.y(8388611, dialogData.getTitle()), dialogData.getContent(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showDialog$1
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
                if (InstrumentAPI.support(iSurgeon2, "-375449193")) {
                    iSurgeon2.surgeon$dispatch("-375449193", new Object[]{this, str2});
                } else {
                    kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
                    Nav.d(this.this$0).z(str2);
                }
            }
        }, 0, 4).x(dialogData.getHelpText(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showDialog$2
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
                if (InstrumentAPI.support(iSurgeon2, "-364133066")) {
                    iSurgeon2.surgeon$dispatch("-364133066", new Object[]{this, str2});
                } else {
                    kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
                    Nav.d(this.this$0).z(str2);
                }
            }
        }), true, 2).n(z).t(arrayList, new b(dialogData, this, z, eVar)).z();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "182743764")) {
            iSurgeon2.surgeon$dispatch("182743764", new Object[]{this, dialogData});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null || (utParams = dialogData.utParams) == null || (str = utParams.expName) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            WithUtParams.UtParams utParams2 = dialogData.utParams;
            if (utParams2 != null && (map = utParams2.args) != null) {
                linkedHashMap.putAll(map);
            }
            ke.i.f(fVar.getPage(), str, linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void G(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339849596")) {
            iSurgeon.surgeon$dispatch("339849596", new Object[]{this, str});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        String page = fVarE != null ? fVarE.getPage() : null;
        if (page == null) {
            page = "PlaceOrder";
        }
        try {
            ke.i.t(page, "CannotPreload", h0.b(new Pair("reason", str)));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void H(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296242240")) {
            iSurgeon.surgeon$dispatch("-1296242240", new Object[]{this, str});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        try {
            ke.i.t(fVar.getPage(), str, new LinkedHashMap());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void J(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476986571")) {
            iSurgeon.surgeon$dispatch("476986571", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (z) {
                ke.i.F(fVar.getPage(), str, linkedHashMap);
            } else {
                ke.i.f(fVar.getPage(), str, linkedHashMap);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void L(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976637398")) {
            iSurgeon.surgeon$dispatch("976637398", new Object[]{this, str, map});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
        ke.f fVarE = gVarE1 != null ? gVarE1.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null) {
            return;
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("contextID", fVarE.getPageId())});
        linkedHashMapK.putAll(map);
        ke.i.e(fVarE.getPage(), str, (String) null, linkedHashMapK);
    }

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155834535")) {
            return (Map) iSurgeon.surgeon$dispatch("1155834535", new Object[]{this});
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("saasRegion", "aeg")});
        linkedHashMapK.put("ai_po", "true");
        try {
            PlaceOrderViewModel placeOrderViewModel = this.a;
            if (placeOrderViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            linkedHashMapK.putAll(placeOrderViewModel.E1(null));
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
        return InstrumentAPI.support(iSurgeon, "-458001176") ? (String) iSurgeon.surgeon$dispatch("-458001176", new Object[]{this}) : "PlaceOrder";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2133907312") ? (String) iSurgeon.surgeon$dispatch("2133907312", new Object[]{this}) : "placeorder";
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653330068")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1653330068", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538668545")) {
            iSurgeon.surgeon$dispatch("-538668545", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 9043 && resultCode == -1) {
            if (data != null ? data.getBooleanExtra(EXTRA_FILL_CARD_ORDER_SUCCESS, false) : false) {
                finish();
                return;
            }
            Serializable serializableExtra = data != null ? data.getSerializableExtra(EXTRA_FILL_CARD_ROLLBACK) : null;
            Map<String, String> map = serializableExtra instanceof Map ? (Map) serializableExtra : null;
            if (map != null) {
                PlaceOrderViewModel placeOrderViewModel = this.a;
                if (placeOrderViewModel != null) {
                    placeOrderViewModel.P1(map);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
            return;
        }
        if (requestCode == 20002) {
            PlaceOrderViewModel placeOrderViewModel2 = this.a;
            if (placeOrderViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (placeOrderViewModel2.B1()) {
                PlaceOrderViewModel placeOrderViewModel3 = this.a;
                if (placeOrderViewModel3 != null) {
                    placeOrderViewModel3.z1(resultCode, data);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
        }
        PlaceOrderViewModel placeOrderViewModel4 = this.a;
        if (placeOrderViewModel4 != null) {
            placeOrderViewModel4.j1().a(new e80.a.C0106a(requestCode, resultCode, data));
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x03be  */
    /* JADX WARN: Code duplicated, block: B:248:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:271:0x0620  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$6] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v32, types: [com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$helper$1] */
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
    public void onBackPressed() {
        DialogData dialogDataA;
        Object obj;
        int i;
        List<d90.e.a> listG;
        Object obj2;
        LinearLayout linearLayout;
        List list;
        Object obj3;
        Object obj4;
        JSONArray jSONArray;
        boolean zBooleanValue = false;
        ?? r4 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615078529")) {
            iSurgeon.surgeon$dispatch("615078529", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "801202933")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("801202933", new Object[]{this})).booleanValue();
        } else {
            PlaceOrderViewModel placeOrderViewModel = this.a;
            if (placeOrderViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel.e1();
            if (gVarE1 != null) {
                PlaceOrderViewModel placeOrderViewModel2 = this.a;
                if (placeOrderViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                d80.h hVarU1 = placeOrderViewModel2.u1();
                if (hVarU1.m() || hVarU1.l()) {
                    zBooleanValue = false;
                } else {
                    Pair<String, ? extends View> pair = this.j;
                    if (pair == null || !kotlin.jvm.internal.i.a(pair.getFirst(), this.i.d())) {
                        String rightsData = gVarE1.c().getRightsData();
                        if (rightsData != null) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-262333719")) {
                                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-262333719", new Object[]{this, rightsData})).booleanValue();
                            } else {
                                try {
                                    dialogDataA = DialogData.INSTANCE.a(rightsData);
                                } catch (Exception unused) {
                                    dialogDataA = null;
                                }
                                if (dialogDataA == null) {
                                    PlaceOrderViewModel placeOrderViewModel3 = this.a;
                                    if (placeOrderViewModel3 == null) {
                                        kotlin.jvm.internal.i.o("viewModel");
                                        throw null;
                                    }
                                    placeOrderViewModel3.u1().V();
                                    finish();
                                } else {
                                    PlaceOrderViewModel placeOrderViewModel4 = this.a;
                                    if (placeOrderViewModel4 == null) {
                                        kotlin.jvm.internal.i.o("viewModel");
                                        throw null;
                                    }
                                    placeOrderViewModel4.u1().V();
                                    PlaceOrderViewModel placeOrderViewModel5 = this.a;
                                    if (placeOrderViewModel5 == null) {
                                        kotlin.jvm.internal.i.o("viewModel");
                                        throw null;
                                    }
                                    com.aliexpress.android.placeorder.usecase.b bVarG1 = placeOrderViewModel5.g1();
                                    d80.j jVarE = bVarG1 != null ? bVarG1.e(rightsData) : null;
                                    try {
                                        obj = Result.constructor-impl(JSON.parseObject(rightsData));
                                    } catch (Throwable th) {
                                        obj = Result.constructor-impl(kotlin.g.a(th));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    JSONObject jSONObject = (JSONObject) obj;
                                    boolean z = (jVarE == null || jSONObject == null) ? false : true;
                                    JSONObject ext = dialogDataA.getExt();
                                    List<DialogData.RightBean> array = (ext == null || (jSONArray = ext.getJSONArray("rights")) == null) ? null : JSON.parseArray(jSONArray.toJSONString(), DialogData.RightBean.class);
                                    JSONObject jSONObject2 = ext != null ? ext.getJSONObject("primaryRights") : null;
                                    List<DialogData.ActionBtn> actionBtns = dialogDataA.getActionBtns();
                                    List<DialogData.ActionBtn> list2 = actionBtns;
                                    if (list2 == null || list2.isEmpty()) {
                                        i = 2;
                                        listG = r.g(new d90.e.a[]{new d90.e.a(getString(2131890235), 1), new d90.e.a(getString(2131890242), 0)});
                                    } else {
                                        List<DialogData.ActionBtn> list3 = actionBtns;
                                        ArrayList arrayList = new ArrayList(s.m(list3));
                                        for (DialogData.ActionBtn actionBtn : list3) {
                                            arrayList.add(new d90.e.a(actionBtn.getTitle(), actionBtn.getStyle()));
                                        }
                                        i = 2;
                                        listG = arrayList;
                                    }
                                    d90.e eVarT = d90.e.p(d90.e.q(new d90.e(this).y(17, dialogDataA.getTitle()), dialogDataA.getContent(), null, 17, i).x(dialogDataA.getHelpText(), dialogDataA.getHelpText() != null ? new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$dialog$1
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                            invoke((String) obj5);
                                            return kotlin.l.a;
                                        }

                                        public final void invoke(@NotNull String str) {
                                            ISurgeon iSurgeon4 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon4, "-1831499022")) {
                                                iSurgeon4.surgeon$dispatch("-1831499022", new Object[]{this, str});
                                                return;
                                            }
                                            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                                            this.this$0.L("SureToLeave_LetUsKnow", h0.b(new Pair(DialogData.ActionBtn.ACTION_URL, str)));
                                            this.this$0.finish();
                                        }
                                    } : null), false, i).t(listG, new f(this, actionBtns));
                                    this.h = eVarT;
                                    if (z) {
                                        int iB = o6.d.b(327.0f, this);
                                        int iB2 = o6.d.b(12.0f, this);
                                        eVarT.s(iB);
                                        ViewParent parent = ((FrameLayout) eVarT.i().findViewById(2131363027)).getParent();
                                        LinearLayout linearLayout2 = parent instanceof LinearLayout ? (LinearLayout) parent : null;
                                        if (linearLayout2 != null) {
                                            linearLayout2.setPadding(0, linearLayout2.getPaddingTop(), 0, linearLayout2.getPaddingBottom());
                                        }
                                        TextView textView = (TextView) eVarT.i().findViewById(2131368062);
                                        if (textView != null) {
                                            textView.getLayoutParams().width = -1;
                                            textView.setPadding(iB2, textView.getPaddingTop(), iB2, textView.getPaddingBottom());
                                        }
                                        TextView textView2 = (TextView) eVarT.i().findViewById(2131367211);
                                        if (textView2 != null) {
                                            textView2.getLayoutParams().width = -1;
                                            textView2.setPadding(iB2, textView2.getPaddingTop(), iB2, textView2.getPaddingBottom());
                                        }
                                        TextView textView3 = (TextView) eVarT.i().findViewById(2131367111);
                                        if (textView3 != null) {
                                            textView3.getLayoutParams().width = -1;
                                            textView3.setPadding(iB2, textView3.getPaddingTop(), iB2, textView3.getPaddingBottom());
                                        }
                                        FrameLayout frameLayout = (FrameLayout) eVarT.i().findViewById(2131364063);
                                        if (frameLayout != null) {
                                            frameLayout.setPadding(iB2, 0, iB2, 0);
                                        }
                                        View childAt = ((FrameLayout) eVarT.i().findViewById(2131364063)).getChildAt(0);
                                        LinearLayout linearLayout3 = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                                        if (linearLayout3 != null) {
                                            int childCount = linearLayout3.getChildCount();
                                            for (int i2 = 0; i2 < childCount; i2++) {
                                                View childAt2 = linearLayout3.getChildAt(i2);
                                                ViewGroup.LayoutParams layoutParams = childAt2 != null ? childAt2.getLayoutParams() : null;
                                                if (layoutParams != null) {
                                                    layoutParams.width = -1;
                                                }
                                            }
                                        }
                                        final FrameLayout frameLayout2 = new FrameLayout(this);
                                        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(iB, -2));
                                        com.aliexpress.android.placeorder.ui.popup.m mVar = new com.aliexpress.android.placeorder.ui.popup.m(this, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$helper$1
                                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m874invoke();
                                                return kotlin.l.a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m874invoke() {
                                                kotlin.l lVar;
                                                ISurgeon iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-2114101630")) {
                                                    iSurgeon4.surgeon$dispatch("-2114101630", new Object[]{this});
                                                    return;
                                                }
                                                try {
                                                    d90.e eVar = this.this$0.h;
                                                    if (eVar != null) {
                                                        eVar.c();
                                                        lVar = kotlin.l.a;
                                                    } else {
                                                        lVar = null;
                                                    }
                                                    Result.constructor-impl(lVar);
                                                } catch (Throwable th2) {
                                                    Result.constructor-impl(kotlin.g.a(th2));
                                                }
                                            }
                                        });
                                        kotlin.jvm.internal.i.c(jSONObject);
                                        kotlin.jvm.internal.i.c(jVarE);
                                        mVar.d(frameLayout2, jSONObject, jVarE, View.MeasureSpec.makeMeasureSpec(iB, 1073741824), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$6
                                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m872invoke();
                                                return kotlin.l.a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m872invoke() {
                                                ISurgeon iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-330805275")) {
                                                    iSurgeon4.surgeon$dispatch("-330805275", new Object[]{this});
                                                } else {
                                                    frameLayout2.requestLayout();
                                                }
                                            }
                                        }, PlaceOrderActivity$showBenefitDialog$7.INSTANCE);
                                        eVarT.r(frameLayout2);
                                        int iA = c1.c.a(12.0f);
                                        FrameLayout frameLayout3 = (FrameLayout) eVarT.i().findViewById(2131363027);
                                        if (frameLayout3 != null) {
                                            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
                                            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                                            if (layoutParams3 != null) {
                                                layoutParams3.topMargin = iA;
                                                layoutParams3.bottomMargin = iA;
                                                frameLayout3.setLayoutParams(layoutParams3);
                                            }
                                        }
                                        FrameLayout frameLayout4 = (FrameLayout) eVarT.i().findViewById(2131364063);
                                        if (frameLayout4 != null) {
                                            ViewGroup.LayoutParams layoutParams4 = frameLayout4.getLayoutParams();
                                            LinearLayout.LayoutParams layoutParams5 = layoutParams4 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams4 : null;
                                            if (layoutParams5 != null) {
                                                layoutParams5.topMargin = 0;
                                                frameLayout4.setLayoutParams(layoutParams5);
                                            }
                                        }
                                    } else {
                                        ISurgeon iSurgeon4 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon4, "-1821144344")) {
                                            linearLayout = (LinearLayout) iSurgeon4.surgeon$dispatch("-1821144344", new Object[]{this, array, jSONObject2});
                                        } else {
                                            View viewInflate = LayoutInflater.from(this).inflate(2131559496, (ViewGroup) null, false);
                                            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                                            LinearLayout linearLayout4 = (LinearLayout) viewInflate;
                                            PlaceOrderViewModel placeOrderViewModel6 = this.a;
                                            if (placeOrderViewModel6 == null) {
                                                kotlin.jvm.internal.i.o("viewModel");
                                                throw null;
                                            }
                                            com.aliexpress.android.placeorder.viewmodel.g gVarE2 = placeOrderViewModel6.e1();
                                            PageConfig pageConfigC = gVarE2 != null ? gVarE2.c() : null;
                                            if (kotlin.jvm.internal.i.a(pageConfigC != null ? pageConfigC.getCustomType() : null, "US")) {
                                                linearLayout4.setBackground(null);
                                                linearLayout4.setPadding(0, 0, 0, 0);
                                            } else if (kotlin.jvm.internal.i.a(pageConfigC != null ? pageConfigC.getRetainDialogStyle() : null, "v2")) {
                                                linearLayout4.setBackground(null);
                                                linearLayout4.setPadding(0, 0, 0, 0);
                                            }
                                            if (jSONObject2 == null || (list = array) == null || list.isEmpty()) {
                                                List list4 = array;
                                                if (list4 != null && !list4.isEmpty()) {
                                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon5, "-611938497")) {
                                                        iSurgeon5.surgeon$dispatch("-611938497", new Object[]{this, linearLayout4, array});
                                                    } else {
                                                        LinearLayout linearLayout5 = (LinearLayout) linearLayout4.findViewById(2131366515);
                                                        LinearLayout linearLayout6 = (LinearLayout) linearLayout4.findViewById(2131363682);
                                                        if (linearLayout5 != null && linearLayout6 != null) {
                                                            linearLayout5.setVisibility(0);
                                                            linearLayout6.setVisibility(8);
                                                            int size = array.size();
                                                            float f = size != 2 ? size != 3 ? 280.0f : 80.0f : 111.0f;
                                                            PlaceOrderViewModel placeOrderViewModel7 = this.a;
                                                            if (placeOrderViewModel7 == null) {
                                                                kotlin.jvm.internal.i.o("viewModel");
                                                                throw null;
                                                            }
                                                            com.aliexpress.android.placeorder.viewmodel.g gVarE3 = placeOrderViewModel7.e1();
                                                            PageConfig pageConfigC2 = gVarE3 != null ? gVarE3.c() : null;
                                                            for (DialogData.RightBean rightBean : array) {
                                                                View viewInflate2 = LayoutInflater.from(this).inflate(2131559432, linearLayout5, (boolean) r4);
                                                                viewInflate2.findViewById(2131363920).load(rightBean.getIcon());
                                                                TextView textView4 = (TextView) viewInflate2.findViewById(2131366812);
                                                                textView4.setText(rightBean.getText());
                                                                textView4.setMaxWidth(c1.c.a(f));
                                                                String color = rightBean.getColor();
                                                                if (color != null) {
                                                                    try {
                                                                        textView4.setTextColor(Color.parseColor(color));
                                                                        obj2 = Result.constructor-impl(kotlin.l.a);
                                                                    } catch (Throwable th2) {
                                                                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                                                                    }
                                                                    Result.box-impl(obj2);
                                                                }
                                                                if (kotlin.jvm.internal.i.a(pageConfigC2 != null ? pageConfigC2.getCustomType() : null, "US")) {
                                                                    viewInflate2.setMinimumHeight(c1.c.a(59.0f));
                                                                    viewInflate2.setPadding(r4, r4, r4, r4);
                                                                } else if (kotlin.jvm.internal.i.a(pageConfigC2 != null ? pageConfigC2.getRetainDialogStyle() : null, "v2")) {
                                                                    viewInflate2.setMinimumHeight(c1.c.a(59.0f));
                                                                    viewInflate2.setPadding(r4, r4, r4, r4);
                                                                }
                                                                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(r4, -2, 1.0f);
                                                                layoutParams6.setMarginStart(c1.c.a(4.0f));
                                                                layoutParams6.setMarginEnd(c1.c.a(4.0f));
                                                                kotlin.l lVar = kotlin.l.a;
                                                                linearLayout5.addView(viewInflate2, layoutParams6);
                                                                r4 = 0;
                                                            }
                                                        }
                                                    }
                                                }
                                                linearLayout = linearLayout4;
                                            } else {
                                                ISurgeon iSurgeon6 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon6, "1844660084")) {
                                                    iSurgeon6.surgeon$dispatch("1844660084", new Object[]{this, linearLayout4, array, jSONObject2});
                                                } else {
                                                    LinearLayout linearLayout7 = (LinearLayout) linearLayout4.findViewById(2131363682);
                                                    LinearLayout linearLayout8 = (LinearLayout) linearLayout4.findViewById(2131366515);
                                                    linearLayout7.setVisibility(0);
                                                    linearLayout8.setVisibility(8);
                                                    RemoteImageView remoteImageViewFindViewById = linearLayout7.findViewById(2131364340);
                                                    String string = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                                                    if (string != null && string.length() != 0) {
                                                        remoteImageViewFindViewById.load(string);
                                                    }
                                                    DialogData.RightBean rightBean2 = (DialogData.RightBean) y.J(0, array);
                                                    DialogData.RightBean rightBean3 = (DialogData.RightBean) y.J(1, array);
                                                    if (rightBean2 != null) {
                                                        linearLayout7.findViewById(2131364245).load(rightBean2.getIcon());
                                                        TextView textView5 = (TextView) linearLayout7.findViewById(2131367437);
                                                        textView5.setText(rightBean2.getText());
                                                        String color2 = rightBean2.getColor();
                                                        if (color2 != null) {
                                                            try {
                                                                textView5.setTextColor(Color.parseColor(color2));
                                                                obj4 = Result.constructor-impl(kotlin.l.a);
                                                            } catch (Throwable th3) {
                                                                obj4 = Result.constructor-impl(kotlin.g.a(th3));
                                                            }
                                                            Result.box-impl(obj4);
                                                        }
                                                    }
                                                    if (rightBean3 != null) {
                                                        linearLayout7.findViewById(2131364246).load(rightBean3.getIcon());
                                                        TextView textView6 = (TextView) linearLayout7.findViewById(2131367438);
                                                        textView6.setText(rightBean3.getText());
                                                        String color3 = rightBean3.getColor();
                                                        if (color3 != null) {
                                                            try {
                                                                textView6.setTextColor(Color.parseColor(color3));
                                                                obj3 = Result.constructor-impl(kotlin.l.a);
                                                            } catch (Throwable th4) {
                                                                obj3 = Result.constructor-impl(kotlin.g.a(th4));
                                                            }
                                                            Result.box-impl(obj3);
                                                        }
                                                    }
                                                    if (rightBean2 == null || rightBean3 == null) {
                                                        linearLayout7.findViewById(2131363680).setVisibility(8);
                                                    }
                                                }
                                            }
                                            linearLayout = linearLayout4;
                                        }
                                        if (linearLayout.getChildCount() > 0) {
                                            eVarT.r(linearLayout);
                                        }
                                        String string2 = jSONObject2 != null ? jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null;
                                        if (string2 != null && string2.length() != 0) {
                                            eVarT.w(string2);
                                        }
                                    }
                                    eVarT.z();
                                    trackRetainDialog$default(this, "SureToLeave_Window", null, 2, null);
                                }
                            }
                        } else {
                            zBooleanValue = false;
                        }
                    } else {
                        View view = (View) pair.getSecond();
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-433833826")) {
                            iSurgeon7.surgeon$dispatch("-433833826", new Object[]{this, view});
                        } else {
                            H("SureToLeave_HouyiPop");
                            TransactionCommonDialog transactionCommonDialogB = new TransactionCommonDialog(this, view).c(TransactionCommonDialog.DiyDialogGravity.GRAVITY_CENTER).b();
                            this.k = transactionCommonDialogB;
                            if (transactionCommonDialogB != null) {
                                transactionCommonDialogB.e();
                            }
                            PlaceOrderViewModel placeOrderViewModel8 = this.a;
                            if (placeOrderViewModel8 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            placeOrderViewModel8.u1().W();
                        }
                    }
                    zBooleanValue = true;
                }
            }
        }
        if (zBooleanValue) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.fastjson.JSONObject */
    /* JADX WARN: Code duplicated, block: B:136:0x0323  */
    /* JADX WARN: Code duplicated, block: B:184:0x0545  */
    /* JADX WARN: Code duplicated, block: B:185:0x054e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0559  */
    /* JADX WARN: Code duplicated, block: B:188:0x055e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0563  */
    /* JADX WARN: Code duplicated, block: B:194:0x0571  */
    /* JADX WARN: Code duplicated, block: B:198:0x0583  */
    /* JADX WARN: Code duplicated, block: B:205:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:207:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:209:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:211:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:212:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:214:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:216:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:220:0x060c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0617  */
    /* JADX WARN: Code duplicated, block: B:223:0x061c  */
    /* JADX WARN: Code duplicated, block: B:225:0x062c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0647  */
    /* JADX WARN: Code duplicated, block: B:230:0x0658  */
    /* JADX WARN: Code duplicated, block: B:232:0x0668  */
    /* JADX WARN: Code duplicated, block: B:234:0x0679  */
    /* JADX WARN: Code duplicated, block: B:236:0x0689  */
    /* JADX WARN: Code duplicated, block: B:238:0x069a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0707  */
    /* JADX WARN: Code duplicated, block: B:242:0x070b  */
    /* JADX WARN: Code duplicated, block: B:244:0x070f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0713  */
    /* JADX WARN: Code duplicated, block: B:248:0x0717  */
    /* JADX WARN: Code duplicated, block: B:250:0x071b  */
    /* JADX WARN: Code duplicated, block: B:252:0x071f  */
    /* JADX WARN: Code duplicated, block: B:254:0x0723  */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.aliexpress.android.placeorder.ui.PlaceOrderActivity$onCreate$6] */
    /* JADX WARN: Type inference failed for: r3v27, types: [com.aliexpress.android.placeorder.ui.PlaceOrderActivity$onCreate$7] */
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
    public void onCreate(@Nullable Bundle savedInstanceState) throws JSONObject {
        g2.d cVar;
        Map<String, ? extends Object> linkedHashMap;
        Bundle extras;
        char c;
        char c2;
        JSONObject jSONObjectA;
        char c3;
        ISurgeon iSurgeon;
        JSONObject jSONObject;
        Intent intent;
        JSONObject extras2;
        Object obj;
        String string;
        ISurgeon iSurgeon2;
        PlaceOrderViewModel placeOrderViewModel;
        PlaceOrderViewModel placeOrderViewModel2;
        PlaceOrderViewModel placeOrderViewModel3;
        PlaceOrderViewModel placeOrderViewModel4;
        PlaceOrderViewModel placeOrderViewModel5;
        PlaceOrderViewModel placeOrderViewModel6;
        PlaceOrderViewModel placeOrderViewModel7;
        PlaceOrderViewModel placeOrderViewModel8;
        PlaceOrderViewModel placeOrderViewModel9;
        PlaceOrderViewModel placeOrderViewModel10;
        PlaceOrderViewModel placeOrderViewModel11;
        JSONObject selectedItemsData;
        IShopCartService iShopCartService;
        IProcedure activityProcedure;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-781035230")) {
            iSurgeon3.surgeon$dispatch("-781035230", new Object[]{this, savedInstanceState});
            return;
        }
        Intent intent2 = getIntent();
        JSONObject jSONObject2 = null;
        if (kotlin.jvm.internal.i.a(intent2 != null ? intent2.getStringExtra("checkoutMode") : null, "fillCardPage")) {
            setTheme(2131952275);
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558511);
        try {
            if (j61.a.b().k() && (activityProcedure = ProcedureManagerProxy.PROXY.getActivityProcedure(this)) != null) {
                LoginInfo loginInfoC = j61.a.b().c();
                String str = loginInfoC != null ? loginInfoC.adminSeq : null;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                activityProcedure.addProperty(InitSecurityBridge.ARGS_USER_ID, str);
            }
        } catch (Throwable unused) {
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1147012268")) {
            iSurgeon4.surgeon$dispatch("1147012268", new Object[]{this});
        } else {
            oi.d.g(this);
            int iB = oi.d.b(this);
            View viewFindViewById = findViewById(2131365470);
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(0, iB, 0, 0);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-958414726")) {
            iSurgeon5.surgeon$dispatch("-958414726", new Object[]{this});
        } else if (Build.VERSION.SDK_INT >= 35) {
            Window window = getWindow();
            View decorView = getWindow().getDecorView();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                cVar = new g2.d(window);
            } else {
                cVar = i >= 26 ? new g2.c(window, decorView) : i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
            }
            cVar.a(true);
            View viewFindViewById2 = findViewById(2131363641);
            if (viewFindViewById2 != null) {
                c cVar2 = new c();
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.u(viewFindViewById2, cVar2);
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-760643893")) {
            iSurgeon6.surgeon$dispatch("-760643893", new Object[]{this});
        } else {
            View viewFindViewById3 = findViewById(2131365468);
            kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.po_header_view)");
            PlaceOrderHeaderView placeOrderHeaderView = (PlaceOrderHeaderView) viewFindViewById3;
            this.d = placeOrderHeaderView;
            placeOrderHeaderView.setOnBackClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$initHeaderView$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m868invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m868invoke() {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-1903945392")) {
                        iSurgeon7.surgeon$dispatch("-1903945392", new Object[]{this});
                    } else {
                        this.this$0.onBackPressed();
                    }
                }
            });
            String stringExtra = getIntent().getStringExtra(STEP_MODE_KEY);
            PlaceOrderHeaderView placeOrderHeaderView2 = this.d;
            if (placeOrderHeaderView2 == null) {
                kotlin.jvm.internal.i.o("headerView");
                throw null;
            }
            placeOrderHeaderView2.initToolBar(getString(2131891316), null, null, stringExtra);
        }
        c80.a aVar = c80.a.a;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "applicationContext");
        this.a = aVar.k(applicationContext);
        Intent intent3 = getIntent();
        if (kotlin.jvm.internal.i.a(intent3 != null ? intent3.getStringExtra("checkoutMode") : null, "fillCardPage")) {
            new AECardFormPaymentEngine();
        } else {
            new AEFrontPaymentEngine();
        }
        com.aliexpress.android.placeorder.usecase.f fVar = new com.aliexpress.android.placeorder.usecase.f(getWhiteScreenRecorder());
        this.b = fVar;
        PlaceOrderViewModel placeOrderViewModel12 = this.a;
        if (placeOrderViewModel12 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel12.M1(fVar);
        PlaceOrderViewModel placeOrderViewModel13 = this.a;
        if (placeOrderViewModel13 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        this.l = new ValidatePhoneManager(this, placeOrderViewModel13.j1());
        PlaceOrderViewModel placeOrderViewModel14 = this.a;
        if (placeOrderViewModel14 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel14.K1(new kv1.l<PageConfig.CODInfo, Boolean>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity.onCreate.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(@Nullable PageConfig.CODInfo cODInfo) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-11790815")) {
                    return (Boolean) iSurgeon7.surgeon$dispatch("-11790815", new Object[]{this, cODInfo});
                }
                ValidatePhoneManager validatePhoneManager = PlaceOrderActivity.this.l;
                if (validatePhoneManager != null) {
                    return Boolean.valueOf(validatePhoneManager.a(cODInfo));
                }
                kotlin.jvm.internal.i.o("validatePhoneManager");
                throw null;
            }
        });
        com.aliexpress.android.placeorder.ui.popup.i iVar = new com.aliexpress.android.placeorder.ui.popup.i();
        iVar.e(new kv1.a<com.aliexpress.android.placeorder.viewmodel.g>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity$onCreate$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.placeorder.viewmodel.g m869invoke() {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "693957593")) {
                    return (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon7.surgeon$dispatch("693957593", new Object[]{this});
                }
                PlaceOrderViewModel placeOrderViewModel15 = this.this$0.a;
                if (placeOrderViewModel15 != null) {
                    return placeOrderViewModel15.e1();
                }
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        });
        this.c = iVar;
        Nav.o(iVar, 3);
        if (savedInstanceState == null) {
            PlaceOrderFragment placeOrderFragment = new PlaceOrderFragment();
            PlaceOrderViewModel placeOrderViewModel15 = this.a;
            if (placeOrderViewModel15 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            placeOrderFragment.O2(placeOrderViewModel15);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.j(2131363641, placeOrderFragment, (String) null);
            bVar.o(false);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "12853266")) {
            linkedHashMap = (Map) iSurgeon7.surgeon$dispatch("12853266", new Object[]{this});
        } else {
            linkedHashMap = new LinkedHashMap<>();
            Intent intent4 = getIntent();
            if (intent4 != null && (extras = intent4.getExtras()) != null) {
                for (String str2 : extras.keySet()) {
                    kotlin.jvm.internal.i.e(str2, "key");
                    linkedHashMap.put(str2, extras.get(str2));
                    jSONObject2 = jSONObject2;
                }
            }
        }
        JSONObject jSONObject3 = jSONObject2;
        this.m = linkedHashMap;
        b80.d dVarH = aVar.h();
        com.aliexpress.android.placeorder.usecase.f fVar2 = this.b;
        if (fVar2 != null) {
            fVar2.d(dVarH.b());
        }
        boolean zA = kotlin.jvm.internal.i.a(this.m.get("checkoutMode"), "fillCardPage");
        boolean z = kotlin.jvm.internal.i.a(this.m.get("checkoutMode"), "fastPay") || kotlin.jvm.internal.i.a(this.m.get("fromFastPay"), "1");
        if (zA || z) {
            c = 2;
            c2 = 0;
            jSONObjectA = jSONObject3;
        } else {
            Map<String, ? extends Object> map = this.m;
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "2059735416")) {
                jSONObjectA = (d80.i) iSurgeon8.surgeon$dispatch("2059735416", new Object[]{this, map, dVarH});
            } else if (dVarH.b()) {
                ISurgeon iSurgeon9 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon9, "-1789727092")) {
                    selectedItemsData = (JSONObject) iSurgeon9.surgeon$dispatch("-1789727092", new Object[]{this, map});
                } else {
                    Object obj2 = map.get("shopcartIds");
                    JSONObject jSONObject4 = obj2 instanceof String ? (String) obj2 : jSONObject3;
                    if (jSONObject4 == null) {
                        selectedItemsData = jSONObject3;
                    } else {
                        if (jSONObject4.length() <= 0) {
                            jSONObject4 = jSONObject3;
                        }
                        if (jSONObject4 == null) {
                            selectedItemsData = jSONObject3;
                        } else {
                            List listM = w.M(jSONObject4, new String[]{","}, 0, 6);
                            ArrayList arrayList = new ArrayList(s.m(listM));
                            Iterator it = listM.iterator();
                            while (it.hasNext()) {
                                arrayList.add(w.X((String) it.next()).toString());
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : arrayList) {
                                if (((String) obj3).length() > 0) {
                                    arrayList2.add(obj3);
                                }
                            }
                            if (arrayList2.isEmpty() || (iShopCartService = (IShopCartService) com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class)) == null) {
                                selectedItemsData = jSONObject3;
                            } else {
                                Object obj4 = map.get("cartUniqueId");
                                selectedItemsData = iShopCartService.getSelectedItemsData(obj4 instanceof String ? (String) obj4 : jSONObject3, arrayList2);
                            }
                        }
                    }
                }
                e90.a aVarF = aVar.f(dVarH);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map.size()));
                Iterator<T> it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    linkedHashMap2.put(key, value instanceof String ? (String) value : jSONObject3);
                }
                c = 2;
                c2 = 0;
                jSONObjectA = aVarF.a(selectedItemsData, linkedHashMap2);
                if (jSONObjectA == null) {
                    G("parseParamsFailed");
                }
            } else {
                G("notHitABTest");
                jSONObjectA = jSONObject3;
            }
            c = 2;
            c2 = 0;
        }
        PlaceOrderViewModel placeOrderViewModel16 = this.a;
        if (placeOrderViewModel16 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel16.L1(jSONObjectA != null);
        PlaceOrderViewModel placeOrderViewModel17 = this.a;
        if (placeOrderViewModel17 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel17.D1(this.m);
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon10, "1319247626")) {
            if (jSONObjectA != null) {
                Context applicationContext2 = getApplicationContext();
                kotlin.jvm.internal.i.e(applicationContext2, "applicationContext");
                o oVarG = aVar.g(applicationContext2);
                oVarG.b();
                y80.b bVarC = aVar.c();
                String string2 = getString(2131890762);
                kotlin.jvm.internal.i.e(string2, "getString(R.string.ship_to_shipping_address_label)");
                String string3 = getString(2131890871);
                kotlin.jvm.internal.i.e(string3, "getString(R.string.shopcart_total)");
                String string4 = getString(2131889958);
                kotlin.jvm.internal.i.e(string4, "getString(R.string.order_place_text)");
                String string5 = getString(2131890872);
                kotlin.jvm.internal.i.e(string5, "getString(R.string.shopc…otal_summary_layer_title)");
                String string6 = getString(2131891204);
                kotlin.jvm.internal.i.e(string6, "getString(R.string.summary_origin_total_price)");
                String string7 = getString(2131891202);
                kotlin.jvm.internal.i.e(string7, "getString(R.string.summa…_item_discount_total_fee)");
                String string8 = getString(2131891203);
                c3 = 3;
                kotlin.jvm.internal.i.e(string8, "getString(R.string.summary_item_total_fee)");
                String string9 = getString(2131889957);
                kotlin.jvm.internal.i.e(string9, "getString(R.string.order_place_saved)");
                String string10 = getString(2131886564);
                kotlin.jvm.internal.i.e(string10, "getString(R.string.ae_coupon_code_summary_title)");
                String string11 = getString(2131889999);
                kotlin.jvm.internal.i.e(string11, "getString(R.string.page_po_order_shipping_fee)");
                String string12 = getString(2131889956);
                kotlin.jvm.internal.i.e(string12, "getString(R.string.order_place_charges)");
                String string13 = getString(2131886466);
                kotlin.jvm.internal.i.e(string13, "getString(R.string.addon…ice_summary_shipping_fee)");
                String string14 = getString(2131890836);
                kotlin.jvm.internal.i.e(string14, "getString(R.string.shopcart_free_shipping)");
                String string15 = getString(2131891555);
                kotlin.jvm.internal.i.e(string15, "getString(R.string.us_delivery_company_text)");
                String string16 = getString(2131890323);
                kotlin.jvm.internal.i.e(string16, "getString(R.string.po_delivery_date_display)");
                String string17 = getString(2131890336);
                kotlin.jvm.internal.i.e(string17, "getString(R.string.po_shipping_method_title)");
                String string18 = getString(2131891556);
                kotlin.jvm.internal.i.e(string18, "getString(R.string.us_group_product_detail_title)");
                String string19 = getString(2131887259);
                kotlin.jvm.internal.i.e(string19, "getString(R.string.clearance_title)");
                String string20 = getString(2131887258);
                kotlin.jvm.internal.i.e(string20, "getString(R.string.clearance_fill_tip)");
                try {
                    jt.a aVarA = bVarC.a(jSONObjectA, oVarG, new y80.e(string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20));
                    PlaceOrderViewModel placeOrderViewModel18 = this.a;
                    if (placeOrderViewModel18 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw jSONObject3;
                    }
                    placeOrderViewModel18.H1(aVarA);
                } catch (RuntimeException e) {
                    Pair pair = new Pair("print", e.toString());
                    Pair[] pairArr = new Pair[1];
                    pairArr[c2] = pair;
                    try {
                        ke.i.u("PlaceOrderPreRenderError", i0.g(pairArr));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-394126887")) {
                Object[] objArr = new Object[1];
                objArr[c2] = this;
                iSurgeon.surgeon$dispatch("-394126887", objArr);
            } else {
                jSONObject = new JSONObject();
                intent = getIntent();
                if (intent != null) {
                    extras2 = intent.getExtras();
                } else {
                    extras2 = jSONObject3;
                }
                if (extras2 != null) {
                    for (String str3 : extras2.keySet()) {
                        obj = extras2.get(str3);
                        if (obj != null || (string = obj.toString()) == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        jSONObject.put(str3, string);
                    }
                    try {
                        Pair pair2 = new Pair("intentParams", jSONObject.toString());
                        Pair[] pairArr2 = new Pair[1];
                        pairArr2[c2] = pair2;
                        ke.i.B(this, false, i0.g(pairArr2));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
            if (zA) {
                placeOrderViewModel9 = this.a;
                if (placeOrderViewModel9 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw jSONObject3;
                }
                final int i2 = 0;
                placeOrderViewModel9.Q().f(this, new f0() { // from class: com.aliexpress.android.placeorder.ui.a
                    public final void onChanged(Object obj5) {
                        switch (i2) {
                            case 0:
                                PlaceOrderActivity.y((PlaceOrderActivity) this, (Map) obj5);
                                break;
                            default:
                                ANCMyAEMixFragment.O2((ANCMyAEMixFragment.initModel.2) this, obj5);
                                break;
                        }
                    }
                });
                placeOrderViewModel10 = this.a;
                if (placeOrderViewModel10 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw jSONObject3;
                }
                placeOrderViewModel10.H0().f(this, new com.aliexpress.android.aesearch.category.page.b(this, 1));
                placeOrderViewModel11 = this.a;
                if (placeOrderViewModel11 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw jSONObject3;
                }
                placeOrderViewModel11.R0().f(this, new com.aliexpress.android.aesearch.category.page.c(this, 2));
            }
            this.g = new m(this, new kv1.a<View>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity.onCreate.6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final View m870invoke() {
                    View view;
                    ISurgeon iSurgeon11 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon11, "-579370220")) {
                        return (View) iSurgeon11.surgeon$dispatch("-579370220", new Object[]{this});
                    }
                    Fragment fragmentA = PlaceOrderActivity.this.getSupportFragmentManager().A(2131363641);
                    if (fragmentA == null || (view = fragmentA.getView()) == null) {
                        return null;
                    }
                    return view.findViewWithTag("tag_order_total_price_anchor");
                }
            }, new kv1.a<ke.f>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity.onCreate.7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                public final ke.f invoke() {
                    ISurgeon iSurgeon11 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon11, "1829138860")) {
                        return (ke.f) iSurgeon11.surgeon$dispatch("1829138860", new Object[]{this});
                    }
                    PlaceOrderViewModel placeOrderViewModel19 = PlaceOrderActivity.this.a;
                    if (placeOrderViewModel19 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel19.e1();
                    if (gVarE1 != null) {
                        return gVarE1.e();
                    }
                    return null;
                }
            });
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2109902760")) {
                iSurgeon2.surgeon$dispatch("2109902760", new Object[]{this});
            } else {
                placeOrderViewModel = this.a;
                if (placeOrderViewModel != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw jSONObject3;
                }
                placeOrderViewModel.r1().f(this, new x(this, 1));
                placeOrderViewModel2 = this.a;
                if (placeOrderViewModel2 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw jSONObject3;
                }
                placeOrderViewModel2.t1().f(this, new com.aliexpress.adc.ui.impl.page.a(this, 1));
                final int i3 = 0;
                this.i.f(this, new f0() { // from class: com.aliexpress.android.placeorder.ui.b
                    public final void onChanged(Object obj5) {
                        switch (i3) {
                            case 0:
                                PlaceOrderActivity.o((PlaceOrderActivity) this, (String) obj5);
                                break;
                            case 1:
                                ANCMyAEMixFragment.J2((ANCMyAEMixFragment.initModel.5) this, obj5);
                                break;
                            case 2:
                                com.aliexpress.w.library.page.bonus.rep.a.a((BonusHistoryRepository.queryBonusHistory.1.1) this, obj5);
                                break;
                            default:
                                OpenPadVerifyEmailModel.O0((OpenPadVerifyEmailModel.loadingState.1.2) this, obj5);
                                break;
                        }
                    }
                });
            }
            placeOrderViewModel3 = this.a;
            if (placeOrderViewModel3 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel3.p1().f(this, new com.alibaba.global.payment.ui.viewholder2.r(this, 2));
            placeOrderViewModel4 = this.a;
            if (placeOrderViewModel4 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel4.o1().f(this, new com.alibaba.global.payment.ui.viewholder2.s(this, 2));
            placeOrderViewModel5 = this.a;
            if (placeOrderViewModel5 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel5.q1().f(this, new t(this, 1));
            placeOrderViewModel6 = this.a;
            if (placeOrderViewModel6 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel6.j1().e(new e80.b() { // from class: com.aliexpress.android.placeorder.ui.d
                @Override // e80.b
                public final boolean G0(e80.a aVar2) {
                    return PlaceOrderActivity.z(this.a, aVar2);
                }
            });
            placeOrderViewModel7 = this.a;
            if (placeOrderViewModel7 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel7.h1().f(this, new v(this, 2));
            placeOrderViewModel8 = this.a;
            if (placeOrderViewModel8 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel8.s1().f(this, new com.alibaba.global.payment.ui.viewholder2.w(this, 2));
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("AccountName", AHEPrivateCodePresenter.GET_COUPON_SUCCESS_EVENT_ID);
            EventType eventTypeBuild2 = EventType.build("tax_dialog_event", 0);
            EventType eventTypeBuild3 = EventType.build("PlaceOrderEvent", 101);
            EventType eventTypeBuild4 = EventType.build("UpdateShippingMethodEvent", 101);
            EventType eventTypeBuild5 = EventType.build("appPreOrderPopxRealTimeNotification", 0);
            EventType eventTypeBuild6 = EventType.build("PLACE_ORDER_PAYMENT_COMPONENT_VISIBLE", 0);
            EventType eventTypeBuild7 = EventType.build("clearance_retain_coupon_continue", 0);
            EventType eventTypeBuild8 = EventType.build("PLACE_ORDER_FAST_PAY_RENDER_SUCCESS", 0);
            EventType[] eventTypeArr = new EventType[8];
            eventTypeArr[0] = eventTypeBuild;
            eventTypeArr[1] = eventTypeBuild2;
            eventTypeArr[2] = eventTypeBuild3;
            eventTypeArr[c3] = eventTypeBuild4;
            eventTypeArr[4] = eventTypeBuild5;
            eventTypeArr[5] = eventTypeBuild6;
            eventTypeArr[6] = eventTypeBuild7;
            eventTypeArr[7] = eventTypeBuild8;
            eventCenterB.e(this, eventTypeArr);
        }
        Object[] objArr2 = new Object[3];
        objArr2[c2] = this;
        objArr2[1] = jSONObjectA;
        objArr2[c] = dVarH;
        iSurgeon10.surgeon$dispatch("1319247626", objArr2);
        c3 = 3;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394126887")) {
            Object[] objArr3 = new Object[1];
            objArr3[c2] = this;
            iSurgeon.surgeon$dispatch("-394126887", objArr3);
        } else {
            jSONObject = new JSONObject();
            intent = getIntent();
            if (intent != null) {
                extras2 = intent.getExtras();
            } else {
                extras2 = jSONObject3;
            }
            if (extras2 != null) {
                while (r3.hasNext()) {
                    obj = extras2.get(str3);
                    if (obj != null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    } else {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject.put(str3, string);
                }
                Pair pair3 = new Pair("intentParams", jSONObject.toString());
                Pair[] pairArr3 = new Pair[1];
                pairArr3[c2] = pair3;
                ke.i.B(this, false, i0.g(pairArr3));
                Result.constructor-impl(kotlin.l.a);
            }
        }
        if (zA) {
            placeOrderViewModel9 = this.a;
            if (placeOrderViewModel9 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            final int i4 = 0;
            placeOrderViewModel9.Q().f(this, new f0() { // from class: com.aliexpress.android.placeorder.ui.a
                public final void onChanged(Object obj5) {
                    switch (i4) {
                        case 0:
                            PlaceOrderActivity.y((PlaceOrderActivity) this, (Map) obj5);
                            break;
                        default:
                            ANCMyAEMixFragment.O2((ANCMyAEMixFragment.initModel.2) this, obj5);
                            break;
                    }
                }
            });
            placeOrderViewModel10 = this.a;
            if (placeOrderViewModel10 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel10.H0().f(this, new com.aliexpress.android.aesearch.category.page.b(this, 1));
            placeOrderViewModel11 = this.a;
            if (placeOrderViewModel11 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel11.R0().f(this, new com.aliexpress.android.aesearch.category.page.c(this, 2));
        }
        this.g = new m(this, new kv1.a<View>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity.onCreate.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final View m870invoke() {
                View view;
                ISurgeon iSurgeon11 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon11, "-579370220")) {
                    return (View) iSurgeon11.surgeon$dispatch("-579370220", new Object[]{this});
                }
                Fragment fragmentA = PlaceOrderActivity.this.getSupportFragmentManager().A(2131363641);
                if (fragmentA == null || (view = fragmentA.getView()) == null) {
                    return null;
                }
                return view.findViewWithTag("tag_order_total_price_anchor");
            }
        }, new kv1.a<ke.f>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderActivity.onCreate.7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final ke.f invoke() {
                ISurgeon iSurgeon11 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon11, "1829138860")) {
                    return (ke.f) iSurgeon11.surgeon$dispatch("1829138860", new Object[]{this});
                }
                PlaceOrderViewModel placeOrderViewModel19 = PlaceOrderActivity.this.a;
                if (placeOrderViewModel19 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                com.aliexpress.android.placeorder.viewmodel.g gVarE1 = placeOrderViewModel19.e1();
                if (gVarE1 != null) {
                    return gVarE1.e();
                }
                return null;
            }
        });
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2109902760")) {
            iSurgeon2.surgeon$dispatch("2109902760", new Object[]{this});
        } else {
            placeOrderViewModel = this.a;
            if (placeOrderViewModel != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel.r1().f(this, new x(this, 1));
            placeOrderViewModel2 = this.a;
            if (placeOrderViewModel2 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw jSONObject3;
            }
            placeOrderViewModel2.t1().f(this, new com.aliexpress.adc.ui.impl.page.a(this, 1));
            final int i5 = 0;
            this.i.f(this, new f0() { // from class: com.aliexpress.android.placeorder.ui.b
                public final void onChanged(Object obj5) {
                    switch (i5) {
                        case 0:
                            PlaceOrderActivity.o((PlaceOrderActivity) this, (String) obj5);
                            break;
                        case 1:
                            ANCMyAEMixFragment.J2((ANCMyAEMixFragment.initModel.5) this, obj5);
                            break;
                        case 2:
                            com.aliexpress.w.library.page.bonus.rep.a.a((BonusHistoryRepository.queryBonusHistory.1.1) this, obj5);
                            break;
                        default:
                            OpenPadVerifyEmailModel.O0((OpenPadVerifyEmailModel.loadingState.1.2) this, obj5);
                            break;
                    }
                }
            });
        }
        placeOrderViewModel3 = this.a;
        if (placeOrderViewModel3 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel3.p1().f(this, new com.alibaba.global.payment.ui.viewholder2.r(this, 2));
        placeOrderViewModel4 = this.a;
        if (placeOrderViewModel4 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel4.o1().f(this, new com.alibaba.global.payment.ui.viewholder2.s(this, 2));
        placeOrderViewModel5 = this.a;
        if (placeOrderViewModel5 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel5.q1().f(this, new t(this, 1));
        placeOrderViewModel6 = this.a;
        if (placeOrderViewModel6 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel6.j1().e(new e80.b() { // from class: com.aliexpress.android.placeorder.ui.d
            @Override // e80.b
            public final boolean G0(e80.a aVar2) {
                return PlaceOrderActivity.z(this.a, aVar2);
            }
        });
        placeOrderViewModel7 = this.a;
        if (placeOrderViewModel7 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel7.h1().f(this, new v(this, 2));
        placeOrderViewModel8 = this.a;
        if (placeOrderViewModel8 != null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw jSONObject3;
        }
        placeOrderViewModel8.s1().f(this, new com.alibaba.global.payment.ui.viewholder2.w(this, 2));
        EventCenter eventCenterB2 = EventCenter.b();
        EventType eventTypeBuild9 = EventType.build("AccountName", AHEPrivateCodePresenter.GET_COUPON_SUCCESS_EVENT_ID);
        EventType eventTypeBuild10 = EventType.build("tax_dialog_event", 0);
        EventType eventTypeBuild11 = EventType.build("PlaceOrderEvent", 101);
        EventType eventTypeBuild12 = EventType.build("UpdateShippingMethodEvent", 101);
        EventType eventTypeBuild13 = EventType.build("appPreOrderPopxRealTimeNotification", 0);
        EventType eventTypeBuild14 = EventType.build("PLACE_ORDER_PAYMENT_COMPONENT_VISIBLE", 0);
        EventType eventTypeBuild15 = EventType.build("clearance_retain_coupon_continue", 0);
        EventType eventTypeBuild16 = EventType.build("PLACE_ORDER_FAST_PAY_RENDER_SUCCESS", 0);
        EventType[] eventTypeArr2 = new EventType[8];
        eventTypeArr2[0] = eventTypeBuild9;
        eventTypeArr2[1] = eventTypeBuild10;
        eventTypeArr2[2] = eventTypeBuild11;
        eventTypeArr2[c3] = eventTypeBuild12;
        eventTypeArr2[4] = eventTypeBuild13;
        eventTypeArr2[5] = eventTypeBuild14;
        eventTypeArr2[6] = eventTypeBuild15;
        eventTypeArr2[7] = eventTypeBuild16;
        eventCenterB2.e(this, eventTypeArr2);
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
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331331298")) {
            iSurgeon.surgeon$dispatch("331331298", new Object[]{this});
            return;
        }
        this.f.removeCallbacksAndMessages(null);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        m mVar = this.g;
        if (mVar != null) {
            mVar.e();
        }
        Intent intent = getIntent();
        if (!kotlin.jvm.internal.i.a(intent != null ? intent.getStringExtra("checkoutMode") : null, "fillCardPage")) {
            Nav.o((Nav.c) null, 3);
        }
        EventCenter.b().f(this);
        PlaceOrderViewModel placeOrderViewModel = this.a;
        if (placeOrderViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AEFrontPaymentEngine aEFrontPaymentEngineU = placeOrderViewModel.u1().u();
        if (aEFrontPaymentEngineU == null) {
            aEFrontPaymentEngineU = null;
        }
        if (aEFrontPaymentEngineU != null) {
            aEFrontPaymentEngineU.E();
        }
        PlaceOrderViewModel placeOrderViewModel2 = this.a;
        if (placeOrderViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        placeOrderViewModel2.u1().I();
        ValidatePhoneManager validatePhoneManager = this.l;
        if (validatePhoneManager != null) {
            validatePhoneManager.b();
        }
        super.onDestroy();
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        boolean zF;
        com.aliexpress.android.placeorder.usecase.f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062237388")) {
            iSurgeon.surgeon$dispatch("1062237388", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "appPreOrderPopxRealTimeNotification")) {
            Object object = eventBean.getObject();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-614021075")) {
                iSurgeon2.surgeon$dispatch("-614021075", new Object[]{this, object});
                return;
            }
            TransactionCommonDialog transactionCommonDialog = this.k;
            if (transactionCommonDialog != null) {
                transactionCommonDialog.a();
            }
            this.k = null;
            JSONObject jSONObject = object instanceof JSONObject ? (JSONObject) object : null;
            if (jSONObject != null && (!jSONObject.isEmpty()) && kotlin.jvm.internal.i.a(jSONObject.getString("action"), "receiveSuccess")) {
                PlaceOrderViewModel placeOrderViewModel = this.a;
                if (placeOrderViewModel != null) {
                    placeOrderViewModel.j1().a(new e80.a.o(com.alibaba.global.payment.cards.d.a("actionType", "REFRESH")));
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "PLACE_ORDER_PAYMENT_COMPONENT_VISIBLE") && (fVar = this.b) != null) {
            fVar.a();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-53317555")) {
            zF = ((Boolean) iSurgeon3.surgeon$dispatch("-53317555", new Object[]{this, eventBean})).booleanValue();
        } else {
            com.aliexpress.android.placeorder.viewmodel.d.a aVar = com.aliexpress.android.placeorder.viewmodel.d.h;
            String eventName = eventBean.getEventName();
            Object object2 = eventBean.getObject();
            PlaceOrderViewModel placeOrderViewModel2 = this.a;
            if (placeOrderViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            zF = aVar.f(object2, eventName, placeOrderViewModel2.f1());
            if (zF) {
                finish();
            } else if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "PLACE_ORDER_FAST_PAY_RENDER_SUCCESS")) {
                StringBuilder sb = new StringBuilder("fastPay render-success close event ignored: token=");
                sb.append(eventBean.getObject());
                sb.append(", self=");
                PlaceOrderViewModel placeOrderViewModel3 = this.a;
                if (placeOrderViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                sb.append(placeOrderViewModel3.f1());
                TLog.loge("placeOrder", "PlaceOrderActivity", sb.toString());
            }
        }
        if (zF) {
            return;
        }
        PlaceOrderViewModel placeOrderViewModel4 = this.a;
        if (placeOrderViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        d80.g gVarJ1 = placeOrderViewModel4.j1();
        String eventName2 = eventBean.getEventName();
        kotlin.jvm.internal.i.e(eventName2, "bean.eventName");
        gVarJ1.a(new e80.a.f(eventName2, eventBean.getEventId(), eventBean.getObject()));
    }

    public void onPause() {
        View view;
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        int childCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409098458")) {
            iSurgeon.surgeon$dispatch("-1409098458", new Object[]{this});
            return;
        }
        super.onPause();
        Fragment fragmentA = getSupportFragmentManager().A(2131363641);
        if (fragmentA != null && (view = fragmentA.getView()) != null && (aNCContainerView = (ANCContainerView) view.findViewById(2131362218)) != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
            childCount = recyclerView.getChildCount();
        }
        com.aliexpress.android.placeorder.usecase.f fVar = this.b;
        if (fVar != null) {
            fVar.c(childCount);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915407265")) {
            iSurgeon.surgeon$dispatch("915407265", new Object[]{this});
        } else {
            super.onResume();
            Nav.o(this.c, 3);
        }
    }

    public boolean onSupportNavigateUp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682849637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("682849637", new Object[]{this})).booleanValue();
        }
        finish();
        return true;
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
