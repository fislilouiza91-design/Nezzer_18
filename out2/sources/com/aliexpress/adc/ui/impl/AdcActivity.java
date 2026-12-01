package com.aliexpress.adc.ui.impl;

import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.t;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ui.base.BaseAdcActivity;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/adc/ui/impl/AdcActivity;", "Lcom/aliexpress/adc/ui/base/BaseAdcActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/MenuItem;", "item", InitSecurityBridge.BLANK_STRING, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "finish", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcActivity extends BaseAdcActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
        if (InstrumentAPI.support(iSurgeon, "-1243548589")) {
            iSurgeon.surgeon$dispatch("-1243548589", new Object[]{this});
            return;
        }
        super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
        if (AdcConfigManager.a.b()) {
            overridePendingTransition(2130771988, 2130771991);
        }
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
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
    public final void n(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503884038")) {
            iSurgeon.surgeon$dispatch("1503884038", new Object[]{this, uri});
            return;
        }
        boolean z = (uri == null || !er.a.E(uri) || (uri != null && er.a.a.C(uri))) ? false : true;
        com.aliexpress.adc.utils.c cVar = com.aliexpress.adc.utils.c.a;
        cVar.d(findViewById(2131361951), z);
        cVar.c(getWindow());
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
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
        Fragment adcFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191576311")) {
            iSurgeon.surgeon$dispatch("-191576311", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        d.a.f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "1664610871") ? ((Boolean) iSurgeon2.surgeon$dispatch("1664610871", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_activity_rebuild_process", true)) && savedInstanceState != null) {
            setContentView(2131558536);
            n(getIntent().getData());
            return;
        }
        c cVar = c.a;
        cVar.a("createActivity");
        setContentView(2131558536);
        Uri data = getIntent().getData();
        if (data == null) {
            com.aliexpress.adc.utils.d.k(new Throwable("uri is null"));
            return;
        }
        n(data);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-630067071")) {
            iSurgeon3.surgeon$dispatch("-630067071", new Object[]{this, data});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-912434845")) {
                iSurgeon4.surgeon$dispatch("-912434845", new Object[]{this});
            } else {
                Bundle extras = getIntent().getExtras();
                if (extras != null) {
                    extras.putLong("pha_timestamp", System.currentTimeMillis());
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-914272678")) {
                adcFragment = (AdcPageFragment) iSurgeon5.surgeon$dispatch("-914272678", new Object[]{this});
            } else {
                adcFragment = AdcConfigManager.a.e("enable_to_fix_sdk_not_init", true) ? new AdcFragment() : new AdcPageFragment();
            }
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            adcFragment.setArguments(extras2);
            Bundle arguments = adcFragment.getArguments();
            if (arguments != null) {
                arguments.putString("manifestUrl", data.toString());
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            bVarA.g(2131361951, adcFragment, (String) null, 1);
            bVarA.o(true);
            cVar.a("createFragment");
        }
        UprManager.a.m();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363158990")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1363158990", new Object[]{this, item})).booleanValue();
        }
        i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066470384")) {
            iSurgeon.surgeon$dispatch("1066470384", new Object[]{this, outState});
        } else {
            i.f(outState, "outState");
            super.onSaveInstanceState(outState);
        }
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
