package com.aliexpress.component.countrypicker;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.framework.base.AEBasicActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectCountryActivity extends AEBasicActivity implements SelectCountryFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
    @Override // com.aliexpress.component.countrypicker.SelectCountryFragment.b
    public void onCountryItemClickListener(Country country) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476670402")) {
            iSurgeon.surgeon$dispatch("1476670402", new Object[]{this, country});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("country_code", country.getC());
        intent.putExtra("country_name", country.getN());
        setResult(1, intent);
        supportFinishAfterTransition();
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
    public void onCreate(Bundle bundle) {
        Fragment fragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1492631146")) {
            iSurgeon.surgeon$dispatch("1492631146", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558987);
        e.a(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1620476676")) {
            iSurgeon2.surgeon$dispatch("-1620476676", new Object[]{this});
        } else {
            getWindow().setStatusBarColor(0);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1763299621")) {
            iSurgeon3.surgeon$dispatch("-1763299621", new Object[]{this});
        } else {
            Toolbar toolbar = (Toolbar) findViewById(2131363026);
            String stringExtra = getIntent().getStringExtra("ARG_TITLE");
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = getString(2131887373);
            }
            toolbar.setNavigationContentDescription(2131887261);
            toolbar.setTitle(stringExtra);
            toolbar.setNavigationOnClickListener(new p(this));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1313313437")) {
            iSurgeon4.surgeon$dispatch("1313313437", new Object[]{this});
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-691066589")) {
            fragment = (Fragment) iSurgeon5.surgeon$dispatch("-691066589", new Object[]{this});
        } else {
            Bundle extras = getIntent().getExtras();
            Fragment selectCountryFragment = new SelectCountryFragment();
            selectCountryFragment.setArguments(extras);
            fragment = selectCountryFragment;
        }
        bVarA.j(2131363641, fragment, (String) null);
        bVarA.k(0, 0, 0, 0);
        bVarA.o(false);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
