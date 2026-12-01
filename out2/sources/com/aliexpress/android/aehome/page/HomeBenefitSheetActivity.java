package com.aliexpress.android.aehome.page;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aehome/page/HomeBenefitSheetActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomeBenefitSheetActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void n(HomeBenefitSheetActivity homeBenefitSheetActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933705333")) {
            iSurgeon.surgeon$dispatch("933705333", new Object[]{homeBenefitSheetActivity, view});
        } else {
            homeBenefitSheetActivity.finish();
        }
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
        Bundle extras;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512237469")) {
            iSurgeon.surgeon$dispatch("-512237469", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a)) {
            getWindow().getDecorView().setLayoutDirection(1);
        }
        setContentView(2131558497);
        View viewFindViewById = findViewById(2131363641);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.fragment_container)");
        ((FrameLayout) viewFindViewById).getLayoutParams().height = (int) (((double) wa0.c.a()) * 0.6d);
        HomeBenefitSheetFragment homeBenefitSheetFragment = new HomeBenefitSheetFragment();
        Bundle bundle = new Bundle();
        Intent intent = getIntent();
        bundle.putString(AHEWrapperView.DATA, (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("DXHTapExtraData"));
        homeBenefitSheetFragment.setArguments(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131363641, homeBenefitSheetFragment, "HomeBenefitSheetActivity");
        bVar.o(true);
        findViewById(2131366119).setOnClickListener(new b(this, 0));
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
