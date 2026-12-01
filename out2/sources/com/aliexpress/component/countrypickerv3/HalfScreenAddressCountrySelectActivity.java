package com.aliexpress.component.countrypickerv3;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.t;
import androidx.core.view.ViewCompat;
import androidx.core.view.g0;
import androidx.core.view.g2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.a;
import com.aliexpress.app.c;
import com.aliexpress.component.countrypicker.e;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2Params;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.sky.user.ui.newloginandregister.view.v;
import java.io.Serializable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HalfScreenAddressCountrySelectActivity extends AEBasicActivity implements SelectCountryFragmentV2.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ARG_TYPE = "ARG_TYPE";
    public boolean a;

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
    public static void n(HalfScreenAddressCountrySelectActivity halfScreenAddressCountrySelectActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539227021")) {
            iSurgeon.surgeon$dispatch("539227021", new Object[]{halfScreenAddressCountrySelectActivity});
            return;
        }
        CyPrCtPickerV2ResultParams cyPrCtPickerV2ResultParamsA = new CyPrCtPickerV2ResultParams.a().e(CyPrCtPickerV2ResultParams.TYPE_SKIP).a();
        Intent intent = new Intent();
        intent.putExtra("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", cyPrCtPickerV2ResultParamsA);
        halfScreenAddressCountrySelectActivity.setResult(-1, intent);
        halfScreenAddressCountrySelectActivity.o();
    }

    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941832408")) {
            iSurgeon.surgeon$dispatch("1941832408", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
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
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313203980")) {
            iSurgeon.surgeon$dispatch("-313203980", new Object[]{this});
        } else if (!this.a) {
            supportFinishAfterTransition();
        } else {
            finish();
            overridePendingTransition(0, 2130772023);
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
    @Override // com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2.a
    public void onCountryItemClickListener(int i, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031440921")) {
            iSurgeon.surgeon$dispatch("-1031440921", new Object[]{this, Integer.valueOf(i), intent});
        } else {
            setResult(i, intent);
            o();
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
    public void onCreate(Bundle bundle) {
        boolean zIsFullScreen;
        g2.d bVar;
        g2.d dVar;
        Fragment fragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501139548")) {
            iSurgeon.surgeon$dispatch("-1501139548", new Object[]{this, bundle});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "797444868")) {
            zIsFullScreen = ((Boolean) iSurgeon2.surgeon$dispatch("797444868", new Object[]{this})).booleanValue();
        } else {
            try {
                Serializable serializableExtra = getIntent().getSerializableExtra(ShippingAddressSelectV2Activity.INSTANCE.a());
                zIsFullScreen = serializableExtra instanceof CyPrCtPickerV2Params ? ((CyPrCtPickerV2Params) serializableExtra).isFullScreen() : false;
            } catch (Exception unused) {
            }
        }
        this.a = zIsFullScreen;
        if (zIsFullScreen) {
            setTheme(2131952331);
        }
        super.onCreate(bundle);
        setContentView(2131558988);
        e.a(this);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1395974092")) {
            iSurgeon3.surgeon$dispatch("-1395974092", new Object[]{this});
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2ParamsP = p();
            if (cyPrCtPickerV2ParamsP != null && cyPrCtPickerV2ParamsP.isFullScreen()) {
                View viewFindViewById = findViewById(2131366105);
                View viewFindViewById2 = findViewById(2131366912);
                View viewFindViewById3 = findViewById(2131362945);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(-1);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1301371547")) {
                    iSurgeon4.surgeon$dispatch("1301371547", new Object[]{this, viewFindViewById3, viewFindViewById});
                } else {
                    Window window = getWindow();
                    if (window != null) {
                        window.addFlags(Integer.MIN_VALUE);
                        window.clearFlags(67108864);
                        window.setStatusBarColor(-1);
                        View decorView = window.getDecorView();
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
                        dVar.b(true);
                    }
                    if (viewFindViewById != null) {
                        WeakHashMap weakHashMap = ViewCompat.a;
                        ViewCompat.i.u(viewFindViewById, (g0) null);
                        viewFindViewById.setPadding(0, 0, 0, 0);
                    }
                    if (viewFindViewById3 != null) {
                        c cVar = new c(2);
                        WeakHashMap weakHashMap2 = ViewCompat.a;
                        ViewCompat.i.u(viewFindViewById3, cVar);
                        ViewCompat.h.c(viewFindViewById3);
                    }
                }
            } else if ("RegionSelectWithSearch".equals(getIntent().getStringExtra("ARG_TYPE"))) {
                View viewFindViewById4 = findViewById(2131366912);
                View viewFindViewById5 = findViewById(2131362945);
                if (viewFindViewById4 != null && (viewFindViewById4.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                    ((LinearLayout.LayoutParams) viewFindViewById4.getLayoutParams()).weight = 2.0f;
                }
                if (viewFindViewById5 != null && (viewFindViewById5.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                    ((LinearLayout.LayoutParams) viewFindViewById5.getLayoutParams()).weight = 8.0f;
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2131531361")) {
            iSurgeon5.surgeon$dispatch("2131531361", new Object[]{this});
        } else {
            View viewFindViewById6 = findViewById(2131362811);
            View viewFindViewById7 = findViewById(2131362290);
            TextView textView = (TextView) findViewById(2131366432);
            TextView textView2 = (TextView) findViewById(2131368062);
            String stringExtra = getIntent().getStringExtra("ARG_TITLE");
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = getString(2131887373);
            }
            try {
                textView2.setText(Html.fromHtml(stringExtra));
                viewFindViewById6.setOnClickListener(new v(this, 1));
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setOnClickListener(new a(this, 4));
                }
            } catch (RuntimeException unused2) {
            }
            if (this.a && viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(8);
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "905469759")) {
                iSurgeon6.surgeon$dispatch("905469759", new Object[]{this, textView, viewFindViewById6});
            } else if (textView != null) {
                CyPrCtPickerV2Params cyPrCtPickerV2ParamsP2 = p();
                if (cyPrCtPickerV2ParamsP2 == null || !cyPrCtPickerV2ParamsP2.getShowSkip()) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    String skipText = cyPrCtPickerV2ParamsP2.getSkipText();
                    if (!TextUtils.isEmpty(skipText)) {
                        textView.setText(skipText);
                    }
                    if (viewFindViewById6 != null) {
                        viewFindViewById6.setVisibility(8);
                    }
                    textView.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, 7));
                }
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-722922461")) {
            iSurgeon7.surgeon$dispatch("-722922461", new Object[]{this});
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1554718045")) {
            fragment = (Fragment) iSurgeon8.surgeon$dispatch("1554718045", new Object[]{this});
        } else {
            Bundle extras = getIntent().getExtras();
            Fragment selectCountryFragmentV2 = new SelectCountryFragmentV2();
            selectCountryFragmentV2.setArguments(extras);
            fragment = selectCountryFragmentV2;
        }
        bVarA.j(2131363641, fragment, (String) null);
        bVarA.k(0, 0, 0, 0);
        bVarA.o(false);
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
    public final CyPrCtPickerV2Params p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062677383")) {
            return (CyPrCtPickerV2Params) iSurgeon.surgeon$dispatch("-1062677383", new Object[]{this});
        }
        try {
            Serializable serializableExtra = getIntent().getSerializableExtra(ShippingAddressSelectV2Activity.INSTANCE.a());
            if (serializableExtra instanceof CyPrCtPickerV2Params) {
                return (CyPrCtPickerV2Params) serializableExtra;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
