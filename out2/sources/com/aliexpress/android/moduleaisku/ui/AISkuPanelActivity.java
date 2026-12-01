package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.searchframework.rcmd.database.DetailIPVVIewModel;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.feedback.service.interf.IFeedback;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J)\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000f2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuPanelActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/module/feedback/service/interf/IFeedback;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lkotlin/l;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", InitSecurityBridge.BLANK_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "position", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "thumbnailImgUrls", "imgUrls", "buyerFeedback", "onProductEvaluationImageViewClick", "(I[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuPanelActivity extends AEBasicActivity implements IFeedback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public AISkuPanelFragment a;

    @Nullable
    public String b;

    public static void n(AISkuPanelActivity aISkuPanelActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329465841")) {
            iSurgeon.surgeon$dispatch("-1329465841", new Object[]{aISkuPanelActivity, view});
        } else {
            aISkuPanelActivity.finish();
        }
    }

    public static WindowInsetsCompat o(View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839873998")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-839873998", new Object[]{view, view2, windowInsetsCompat});
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), windowInsetsCompat.a.f(2).d);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.h.c(view);
        return windowInsetsCompat;
    }

    public static void p(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139035131")) {
            iSurgeon.surgeon$dispatch("1139035131", new Object[]{view});
        }
    }

    public void attachBaseContext(@Nullable Context newBase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429655978")) {
            iSurgeon.surgeon$dispatch("-1429655978", new Object[]{this, newBase});
        } else {
            super.attachBaseContext(newBase);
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
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137877708")) {
            iSurgeon.surgeon$dispatch("137877708", new Object[]{this});
            return;
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        if (aISkuPanelFragment != null) {
            kotlin.jvm.internal.i.d(aISkuPanelFragment, "null cannot be cast to non-null type com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment");
            aISkuPanelFragment.q3();
        }
        super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
        com.aliexpress.android.moduleaisku.util.a0.a.b();
        DetailIPVVIewModel.g.e(this);
        overridePendingTransition(2130772096, 2130772096);
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Fragment fragmentB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667132111")) {
            iSurgeon.surgeon$dispatch("-1667132111", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 290 && resultCode == -1 && (fragmentB = getSupportFragmentManager().B("AISkuPanelFragment")) != null) {
            fragmentB.onActivityResult(requestCode, resultCode, data);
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
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130993712")) {
            iSurgeon.surgeon$dispatch("1130993712", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        com.aliexpress.android.moduleaisku.util.a0.a.d();
        setContentView(2131558689);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1358509883")) {
            iSurgeon2.surgeon$dispatch("-1358509883", new Object[]{this});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1771903992")) {
            iSurgeon3.surgeon$dispatch("-1771903992", new Object[]{this});
        } else {
            try {
                View viewFindViewById = findViewById(2131366105);
                com.alibaba.global.verifysdk.sms.j jVar = new com.alibaba.global.verifysdk.sms.j(viewFindViewById, 1);
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.u(viewFindViewById, jVar);
            } catch (Exception unused) {
            }
        }
        findViewById(2131366105).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        AISkuPanelActivity.n(this, view);
                        break;
                    case 1:
                        SkyCreatePasskeyActivity.s(this, view);
                        break;
                    default:
                        PasskeyDebugToolActivity.r(this, view);
                        break;
                }
            }
        });
        View viewFindViewById2 = findViewById(2131363641);
        viewFindViewById2.setOnClickListener(new q1());
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Bundle bundle = extras.getBundle("detailArgs");
        boolean z = bundle != null ? bundle.getBoolean("fromNewUltronPdp") : false;
        String string = extras.getString("productId");
        if (string == null) {
            string = bundle != null ? bundle.getString("productId") : null;
        }
        this.b = string;
        this.a = new AISkuPanelFragment();
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (z) {
            if (layoutParams2 != null) {
                layoutParams2.O = 0.8f;
            }
        } else if (layoutParams2 != null) {
            layoutParams2.O = 0.96f;
        }
        if (layoutParams2 != null) {
            viewFindViewById2.setLayoutParams(layoutParams2);
        }
        extras.putString("uri", getIntent().getDataString());
        String string2 = extras.getString("spm");
        if (string2 != null) {
            ke.i.M(string2, this);
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        if (aISkuPanelFragment != null) {
            aISkuPanelFragment.setArguments(extras);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            ((androidx.fragment.app.p0) bVar).p = true;
            bVar.j(2131363641, aISkuPanelFragment, "AISkuPanelFragment");
            bVar.o(false);
        }
        overridePendingTransition(2130772095, 2130772095);
        if (!com.aliexpress.android.moduleaisku.util.z.a.k1() || z) {
            return;
        }
        ga0.c.a.a(ga0.b.a.a(getIntent())).b(androidx.appcompat.widget.k.b("sub_scene", "skupopup")).a();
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
        if (InstrumentAPI.support(iSurgeon, "-1393932618")) {
            iSurgeon.surgeon$dispatch("-1393932618", new Object[]{this, Integer.valueOf(position), thumbnailImgUrls, imgUrls, buyerFeedback});
            return;
        }
        if (getSupportFragmentManager().B("FeedbackFragment") == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("originModule", 257);
        bundle.putString("productId", this.b);
        bundle.putString("filterValue", InitSecurityBridge.BLANK_STRING);
        bundle.putInt("position", position);
        bundle.putStringArray("imgUrls", imgUrls);
        bundle.putStringArray("thumbnails", thumbnailImgUrls);
        bundle.putBoolean("needTrack", true);
        bundle.putString("titleText", buyerFeedback);
        bundle.putString("page", "ProductFullImg");
        try {
            Nav.d(this).C(bundle).z("https://m.aliexpress.com/app/pic_view.html");
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("AISkuPanelActivity", e, new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
