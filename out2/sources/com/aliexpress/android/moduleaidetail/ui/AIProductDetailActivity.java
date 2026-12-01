package com.aliexpress.android.moduleaidetail.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g2;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.searchframework.rcmd.database.DetailIPVVIewModel;
import com.aliexpress.framework.api.pojo.TrafficLandingBizType;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.feedback.service.interf.IFeedback;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004JE\u0010\"\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00162\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u001e2\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/AIProductDetailActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/module/feedback/service/interf/IFeedback;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", InitSecurityBridge.BLANK_STRING, "isActivityTranslucentFullScreen", "()Z", "onDestroy", "Lcom/aliexpress/framework/api/pojo/TrafficLandingBizType;", "getBizType", "()Lcom/aliexpress/framework/api/pojo/TrafficLandingBizType;", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "needSpmTrack", "needMaxStackSizeControl", InitSecurityBridge.BLANK_STRING, "getMaxStackSize", "()I", InitSecurityBridge.BLANK_STRING, "getKvMap", "()Ljava/util/Map;", "onBackPressed", "position", InitSecurityBridge.BLANK_STRING, "thumbnailImgUrls", "imgUrls", "buyerFeedback", "onProductEvaluationImageViewClick", "(I[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIProductDetailActivity extends AEBasicActivity implements IFeedback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static WindowInsetsCompat n(View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570062322")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1570062322", new Object[]{view, view2, windowInsetsCompat});
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), windowInsetsCompat.a.f(2).d);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.h.c(view);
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
    public static WindowInsets o(View view, AIProductDetailActivity aIProductDetailActivity, View view2, WindowInsets windowInsets) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870616551")) {
            return (WindowInsets) iSurgeon.surgeon$dispatch("-1870616551", new Object[]{view, aIProductDetailActivity, view2, windowInsets});
        }
        view.setSystemUiVisibility(1280);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (windowInsets.getClass().getMethod("getDisplayCutout", new Class[0]).invoke(windowInsets, new Object[0]) != null) {
                    aIProductDetailActivity.getWindow().clearFlags(67108864);
                    aIProductDetailActivity.getWindow().clearFlags(Integer.MIN_VALUE);
                }
            } catch (Exception unused) {
            }
        }
        view.setOnApplyWindowInsetsListener(null);
        return view2.onApplyWindowInsets(windowInsets);
    }

    @NotNull
    public TrafficLandingBizType getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-75594439") ? (TrafficLandingBizType) iSurgeon.surgeon$dispatch("-75594439", new Object[]{this}) : TrafficLandingBizType.ProductDetail;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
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
    @NotNull
    public Map<String, String> getKvMap() {
        String stringExtra;
        Bundle extras;
        String string;
        String stringExtra2;
        String stringExtra3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682498698")) {
            return (Map) iSurgeon.surgeon$dispatch("-682498698", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = getIntent();
        if (intent != null && (stringExtra3 = intent.getStringExtra("productId")) != null) {
            if (kotlin.text.w.E(stringExtra3)) {
                stringExtra3 = null;
            }
            if (stringExtra3 != null) {
                linkedHashMap.put("productId", stringExtra3);
            }
        }
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("ugcchannel")) != null) {
            if (kotlin.text.w.E(stringExtra2)) {
                stringExtra2 = null;
            }
            if (stringExtra2 != null) {
                linkedHashMap.put("ugcchannel", stringExtra2);
            }
        }
        Intent intent3 = getIntent();
        if (intent3 == null || (stringExtra = intent3.getStringExtra("requestId")) == null) {
            stringExtra = "N/A";
        } else {
            if (kotlin.text.w.E(stringExtra)) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                stringExtra = "N/A";
            }
        }
        linkedHashMap.put("_rid", stringExtra);
        Intent intent4 = getIntent();
        if (intent4 != null && (extras = intent4.getExtras()) != null && (string = extras.getString("_t")) != null) {
            String str = kotlin.text.w.E(string) ? null : string;
            if (str != null) {
                linkedHashMap.put("_t", str);
            }
        }
        return linkedHashMap;
    }

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759180826")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-759180826", new Object[]{this})).intValue();
        }
        return 2;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1864679433") ? (String) iSurgeon.surgeon$dispatch("-1864679433", new Object[]{this}) : "Detail";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public boolean isActivityTranslucentFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418535721")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1418535721", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707074608")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1707074608", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570550735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1570550735", new Object[]{this})).booleanValue();
        }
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
    public void onBackPressed() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037259566")) {
            iSurgeon.surgeon$dispatch("-2037259566", new Object[]{this});
            return;
        }
        if (getSupportFragmentManager().D() > 0) {
            super.onBackPressed();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2129024951")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2129024951", new Object[]{this})).booleanValue();
        } else {
            List activities = BaseApplication.getActivities();
            if (activities != null && activities.size() == 1) {
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue) {
            super.onBackPressed();
            return;
        }
        finish();
        Nav.d(this).z("https://m.aliexpress.com/home.htm");
        ke.i.u("APPLINK_ENTER_DETAIL_THEN_MAIN_ACTIVITY", new HashMap());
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
        Uri data;
        String string;
        boolean zBooleanValue;
        g2.d bVar;
        g2.d dVar;
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137082445")) {
            iSurgeon.surgeon$dispatch("-1137082445", new Object[]{this, savedInstanceState});
            return;
        }
        androidx.fragment.app.h0.c(-1, getWindow());
        super.onCreate(savedInstanceState);
        com.aliexpress.android.moduleaidetail.nav.a.a.a(getIntent());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1644069695")) {
            iSurgeon2.surgeon$dispatch("-1644069695", new Object[]{this});
        } else {
            try {
                Intent intent = getIntent();
                if (intent != null && (data = intent.getData()) != null && (string = data.toString()) != null) {
                    String strP = kotlin.text.t.p(string, "//", "/");
                    ITrafficService iTrafficService = (ITrafficService) com.alibaba.droid.ripper.c.getServiceInstance(ITrafficService.class);
                    if (iTrafficService != null) {
                        iTrafficService.trackAffUrl(this, strP);
                    }
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("AIProductDetailActivity", e, new Object[0]);
            }
        }
        setContentView(2131558484);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1591827490")) {
            iSurgeon3.surgeon$dispatch("1591827490", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1685231875")) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1685231875", new Object[]{this})).booleanValue();
            } else {
                zBooleanValue = (getResources().getConfiguration().uiMode & 48) == 32;
            }
            getWindow().clearFlags(134217728);
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(0);
            getWindow().setNavigationBarColor(zBooleanValue ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : -1);
            androidx.core.view.h1.a(getWindow(), false);
            Window window = getWindow();
            View decorView = getWindow().getDecorView();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                dVar = new g2.d(window);
            } else {
                if (i >= 26) {
                    bVar = new g2.c(window, decorView);
                } else {
                    bVar = i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                }
                dVar = bVar;
            }
            dVar.a(!zBooleanValue);
            if (Build.VERSION.SDK_INT >= 35) {
                try {
                    getWindow().getClass().getMethod("setStatusBarContrastEnforced", Boolean.TYPE).invoke(getWindow(), Boolean.FALSE);
                } catch (Exception unused) {
                }
            } else {
                final View decorView2 = getWindow().getDecorView();
                decorView2.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.aliexpress.android.moduleaidetail.ui.d0
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return AIProductDetailActivity.o(decorView2, this, view, windowInsets);
                    }
                });
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2017966091")) {
            iSurgeon5.surgeon$dispatch("2017966091", new Object[]{this});
        } else {
            try {
                View viewFindViewById = findViewById(2131363641);
                com.alibaba.global.payment.ui.widgets.k kVar = new com.alibaba.global.payment.ui.widgets.k(viewFindViewById);
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.u(viewFindViewById, kVar);
            } catch (Exception unused2) {
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1106297449")) {
            iSurgeon6.surgeon$dispatch("1106297449", new Object[]{this});
        } else {
            try {
                Intent intent2 = getIntent();
                stringExtra = intent2 != null ? intent2.getStringExtra("pageFrom") : null;
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d("AIProductDetailActivity", e2, new Object[0]);
            }
            if (com.aliexpress.service.utils.x.c(stringExtra)) {
                stringExtra = "native";
            }
            ((AEBasicActivity) this).fromPage = stringExtra;
        }
        DetailIPVVIewModel.g.b(this);
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "911987494")) {
            iSurgeon7.surgeon$dispatch("911987494", new Object[]{this});
        } else {
            try {
                HashMap map = new HashMap();
                map.put("sub_scene", "pdp");
                ga0.c.a.a(ga0.b.a.a(getIntent())).b(map).a();
            } catch (Exception e3) {
                com.aliexpress.service.utils.l.d("AIProductDetailActivity", e3, new Object[0]);
            }
        }
        if (savedInstanceState == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
            ((androidx.fragment.app.p0) bVarA).p = true;
            AIProductDetailFragment aIProductDetailFragment = new AIProductDetailFragment();
            Intent intent3 = getIntent();
            aIProductDetailFragment.setArguments(intent3 != null ? intent3.getExtras() : null);
            kotlin.l lVar = kotlin.l.a;
            bVarA.j(2131363641, aIProductDetailFragment, "AIProductDetailFragment");
            bVarA.o(false);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282207821")) {
            iSurgeon.surgeon$dispatch("-1282207821", new Object[]{this});
            return;
        }
        super.onDestroy();
        com.aliexpress.service.utils.l.e("AIProductDetailActivity", "onDestroy " + this, new Object[0]);
        qe.c.c().a();
        com.aliexpress.android.moduleaisku.util.l.b();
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
    public void onProductEvaluationImageViewClick(int position, @Nullable String[] thumbnailImgUrls, @Nullable String[] imgUrls, @Nullable String buyerFeedback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939965229")) {
            iSurgeon.surgeon$dispatch("-1939965229", new Object[]{this, Integer.valueOf(position), thumbnailImgUrls, imgUrls, buyerFeedback});
            return;
        }
        l60.e eVar = l60.e.a;
        Intent intent = getIntent();
        eVar.a(this, intent != null ? intent.getStringExtra("productId") : null, position, thumbnailImgUrls, imgUrls, buyerFeedback);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
