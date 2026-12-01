package com.aliexpress.adc.ui.impl;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.t;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.alibaba.aliexpress.featuremanager.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.ui.base.BaseAdcActivity;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.y;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/adc/ui/impl/AdcHalfActivity;", "Lcom/aliexpress/adc/ui/base/BaseAdcActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", InitSecurityBridge.BLANK_STRING, "s", "setPage", "(Ljava/lang/String;)V", "getPage", "()Ljava/lang/String;", "Landroid/view/MenuItem;", "item", InitSecurityBridge.BLANK_STRING, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcHalfActivity extends BaseAdcActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String a = InitSecurityBridge.BLANK_STRING;

    /* JADX WARN: Type inference failed for: r7v1, types: [com.aliexpress.adc.ui.impl.AdcHalfActivity$initTitleBar$1$2$1$1] */
    public static void n(AdcHalfActivity adcHalfActivity, final TextView textView, FragmentManager fragmentManager, Fragment fragment) {
        AdcPageViewModel adcPageViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778464519")) {
            iSurgeon.surgeon$dispatch("778464519", new Object[]{adcHalfActivity, textView, fragmentManager, fragment});
            return;
        }
        i.f(fragmentManager, "<anonymous parameter 0>");
        if (!(fragment instanceof AdcPageFragment) || (adcPageViewModel = (AdcPageViewModel) y.a(fragment, AdcPageViewModel.class)) == null) {
            return;
        }
        e0<String> receivedTitle = adcPageViewModel.getReceivedTitle();
        final ?? r7 = new l<String, kotlin.l>() { // from class: com.aliexpress.adc.ui.impl.AdcHalfActivity$initTitleBar$1$2$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-563866237")) {
                    iSurgeon2.surgeon$dispatch("-563866237", new Object[]{this, str});
                } else if (str != null) {
                    textView.setText(str);
                }
            }
        };
        receivedTitle.f(adcHalfActivity, new f0() { // from class: com.aliexpress.adc.ui.impl.b
            public final void onChanged(Object obj) {
                AdcHalfActivity.p(r7, obj);
            }
        });
    }

    public static void o(AdcHalfActivity adcHalfActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690631700")) {
            iSurgeon.surgeon$dispatch("-690631700", new Object[]{adcHalfActivity, view});
        } else {
            adcHalfActivity.finish();
        }
    }

    public static void p(AdcHalfActivity$initTitleBar$1$2$1$1 adcHalfActivity$initTitleBar$1$2$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454756428")) {
            iSurgeon.surgeon$dispatch("454756428", new Object[]{adcHalfActivity$initTitleBar$1$2$1$1, obj});
        } else {
            adcHalfActivity$initTitleBar$1$2$1$1.invoke(obj);
        }
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772291438") ? (String) iSurgeon.surgeon$dispatch("772291438", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01c2 A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:52:0x0129, B:54:0x0133, B:56:0x013c, B:60:0x0145, B:62:0x014f, B:64:0x0158, B:93:0x01c2, B:68:0x0162, B:70:0x0168, B:72:0x016e, B:74:0x0172, B:78:0x0180, B:82:0x018d, B:87:0x019b, B:89:0x01a8, B:92:0x01b4, B:81:0x018a, B:77:0x0178), top: B:112:0x0129 }] */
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
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910291676")) {
            iSurgeon.surgeon$dispatch("1910291676", new Object[]{this, savedInstanceState});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-536599053")) {
            iSurgeon2.surgeon$dispatch("-536599053", new Object[]{this});
        } else {
            supportRequestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1934077604")) {
                iSurgeon3.surgeon$dispatch("-1934077604", new Object[]{this});
            } else {
                try {
                    Uri data = getIntent().getData();
                    int iD = (data == null || (queryParameter2 = data.getQueryParameter("adc_popup_height")) == null) ? 0 : Integer.parseInt(queryParameter2);
                    j.a aVar = j.a;
                    if (iD <= 0) {
                        Uri data2 = getIntent().getData();
                        Float fValueOf = (data2 == null || (queryParameter = data2.getQueryParameter("adc_popup_ratio")) == null) ? null : Float.valueOf(Float.parseFloat(queryParameter));
                        if (fValueOf != null && fValueOf.floatValue() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                            iD = (int) (aVar.d() * fValueOf.floatValue());
                        }
                    }
                    int iD2 = aVar.d();
                    if (1 > iD || iD > iD2) {
                        iD = iD2;
                    }
                    WindowManager.LayoutParams attributes = getWindow().getAttributes();
                    i.e(attributes, "window.attributes");
                    attributes.height = iD;
                    getWindow().setAttributes(attributes);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            getWindow().setGravity(80);
            setFinishOnTouchOutside(true);
        }
        super.onCreate(savedInstanceState);
        d.a.f();
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        setContentView(2131558540);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-364467532")) {
            iSurgeon4.surgeon$dispatch("-364467532", new Object[]{this});
        } else {
            com.aliexpress.adc.utils.c cVar = com.aliexpress.adc.utils.c.a;
            cVar.b(findViewById(2131361954));
            cVar.e(getWindow());
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-2124613656")) {
            iSurgeon5.surgeon$dispatch("-2124613656", new Object[]{this});
        } else {
            try {
                Uri data3 = getIntent().getData();
                boolean z = (data3 == null || (queryParameter4 = data3.getQueryParameter("adc_popup_show_title")) == null) ? false : Boolean.parseBoolean(queryParameter4);
                Uri data4 = getIntent().getData();
                boolean z2 = (data4 == null || (queryParameter3 = data4.getQueryParameter("adc_popup_show_close")) == null) ? false : Boolean.parseBoolean(queryParameter3);
                if (z || z2) {
                    View viewFindViewById = findViewById(2131361951);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = com.aliexpress.adc.utils.i.b(48);
                    }
                    View viewFindViewById2 = findViewById(2131361956);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    View viewFindViewById3 = viewFindViewById2.findViewById(2131364161);
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(z2 ? 0 : 4);
                        viewFindViewById3.setOnClickListener(new k(this, 1));
                    }
                    if (z) {
                        final TextView textView = (TextView) viewFindViewById2.findViewById(2131368062);
                        if (textView != null) {
                            getSupportFragmentManager().o.add(new k0() { // from class: com.aliexpress.adc.ui.impl.a
                                public final void a(FragmentManager fragmentManager, Fragment fragment) {
                                    AdcHalfActivity.n(this.a, textView, fragmentManager, fragment);
                                }
                            });
                            Result.constructor-impl(kotlin.l.a);
                        }
                    } else {
                        Result.constructor-impl(kotlin.l.a);
                    }
                } else {
                    Result.constructor-impl(kotlin.l.a);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        Uri data5 = getIntent().getData();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1446917244")) {
            iSurgeon6.surgeon$dispatch("1446917244", new Object[]{this, data5});
        } else {
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "310433776")) {
                iSurgeon7.surgeon$dispatch("310433776", new Object[]{this});
            } else {
                Bundle extras = getIntent().getExtras();
                if (extras != null) {
                    extras.putLong("pha_timestamp", System.currentTimeMillis());
                }
            }
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            extras2.putString("manifestUrl", String.valueOf(data5));
            AdcPageFragment adcPageFragment = new AdcPageFragment();
            adcPageFragment.setArguments(extras2);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            bVarA.j(2131361951, adcPageFragment, AdcPageFragment.class.getName());
            bVarA.o(true);
        }
        UprManager.a.m();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704504511")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("704504511", new Object[]{this, item})).booleanValue();
        }
        i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public void setPage(@Nullable String s) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121525968")) {
            iSurgeon.surgeon$dispatch("-2121525968", new Object[]{this, s});
            return;
        }
        super/*com.aliexpress.framework.AlgBaseActivity*/.setPage(s);
        if (s == null || TextUtils.isEmpty(s)) {
            return;
        }
        this.a = s;
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
