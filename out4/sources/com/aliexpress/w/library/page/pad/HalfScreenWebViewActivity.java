package com.aliexpress.w.library.page.pad;

import ah0.b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.work.impl.utils.d;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.service.utils.l;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.open.fragment.HalfScreenWebViewFragment;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTPageStatus;
import hd1.e;
import java.text.MessageFormat;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qe1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated(message = "已迁移至 ADC 容器，逐步下线；开关 enable_old_half_screen_adapter_adc 开启后走 IAdcService，此处仅作兜底")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/aliexpress/w/library/page/pad/HalfScreenWebViewActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "checkLogin", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHalfScreenWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfScreenWebViewActivity.kt\ncom/aliexpress/w/library/page/pad/HalfScreenWebViewActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,231:1\n1#2:232\n215#3,2:233\n*S KotlinDebug\n*F\n+ 1 HalfScreenWebViewActivity.kt\ncom/aliexpress/w/library/page/pad/HalfScreenWebViewActivity\n*L\n207#1:233,2\n*E\n"})
public final class HalfScreenWebViewActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final AtomicInteger k = new AtomicInteger(1);
    public e g;

    @Nullable
    public a h;

    @NotNull
    public final String b = "url";

    @NotNull
    public final String c = "containerHeight";

    @NotNull
    public final String d = "screenHeight";

    @NotNull
    public final String e = "isTransparent";

    @NotNull
    public final String f = "needLogin";
    public final int i = 20;
    public final int j = 90;

    /* JADX INFO: renamed from: com.aliexpress.w.library.page.pad.HalfScreenWebViewActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public static final /* synthetic */ String access$getDIALOG_TOKEN_KEY$cp() {
        return "halfDialogToken";
    }

    public static final void access$notify(HalfScreenWebViewActivity halfScreenWebViewActivity, Activity activity, String str, JSONObject jSONObject) {
        halfScreenWebViewActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533814529")) {
            iSurgeon.surgeon$dispatch("1533814529", new Object[]{halfScreenWebViewActivity, activity, str, jSONObject});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        l.a("HalfScreenWebViewActivity", "notify native, eventName=".concat(str), new Object[0]);
        if (activity != null) {
            try {
                Intent intent = new Intent(str);
                if (jSONObject != null) {
                    for (Map.Entry entry : jSONObject.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        intent.putExtra(str2, value != null ? value.toString() : null);
                    }
                }
                l2.a.b(activity).d(intent);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        WVStandardEventCenter.postNotificationToJS(str, jSONObject != null ? jSONObject.toJSONString() : null);
        Result.constructor-impl(kotlin.l.a);
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483362747")) {
            iSurgeon.surgeon$dispatch("1483362747", new Object[]{this});
            return;
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(this.f) : null;
        if (stringExtra == null) {
            stringExtra = "true";
        }
        if (stringExtra.equals("false")) {
            return;
        }
        super.checkLogin();
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0269  */
    /* JADX WARN: Code duplicated, block: B:103:0x0279  */
    /* JADX WARN: Code duplicated, block: B:98:0x0240  */
    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String str;
        boolean zA;
        ISurgeon iSurgeon;
        Fragment halfScreenWebViewFragment;
        Fragment fragment;
        Object obj;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1160189555")) {
            iSurgeon2.surgeon$dispatch("1160189555", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        e eVarB = e.b(getLayoutInflater());
        i.e(eVarB, "inflate(layoutInflater)");
        this.g = eVarB;
        setContentView(eVarB.a());
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "351181634")) {
            iSurgeon3.surgeon$dispatch("351181634", new Object[]{this});
            return;
        }
        int iIncrementAndGet = k.incrementAndGet();
        Intent intent = getIntent();
        if (intent == null || (stringExtra3 = intent.getStringExtra(this.b)) == null) {
            str = null;
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1459294298")) {
                str = (String) iSurgeon4.surgeon$dispatch("-1459294298", new Object[]{this, stringExtra3, Integer.valueOf(iIncrementAndGet)});
            } else if (!w.u(stringExtra3, "?", false)) {
                str = stringExtra3 + "?halfDialogToken=" + iIncrementAndGet;
            } else if (w.x(stringExtra3, '&')) {
                str = stringExtra3 + "halfDialogToken=" + iIncrementAndGet;
            } else {
                str = stringExtra3 + "&halfDialogToken=" + iIncrementAndGet;
            }
        }
        Intent intent2 = getIntent();
        String stringExtra4 = intent2 != null ? intent2.getStringExtra(this.e) : null;
        Intent intent3 = getIntent();
        Integer numH = (intent3 == null || (stringExtra2 = intent3.getStringExtra(this.c)) == null) ? null : s.h(stringExtra2);
        Intent intent4 = getIntent();
        Float fG = (intent4 == null || (stringExtra = intent4.getStringExtra(this.d)) == null) ? null : s.g(stringExtra);
        if (fG != null) {
            numH = Integer.valueOf((int) (fG.floatValue() * 100));
        }
        if (numH != null && new IntRange(this.i, this.j).contains(numH.intValue())) {
            e eVar = this.g;
            if (eVar == null) {
                i.o("mBinding");
                throw null;
            }
            ConstraintLayout.LayoutParams layoutParams = eVar.b.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.O = numH.intValue() / 100;
            }
            e eVar2 = this.g;
            if (eVar2 == null) {
                i.o("mBinding");
                throw null;
            }
            eVar2.b.setLayoutParams(layoutParams2);
        }
        if (str != null && !ConnectionServiceManager.TYPE_NONE.equals(OrangeConfig.getInstance().getConfig("ae_wallet_config", "is_enable_white_list", "1")) && !b.j(str)) {
            Toast.makeText((Context) this, (CharSequence) MessageFormat.format(getString(2131891291), str), 1).show();
            finish();
            return;
        }
        if (str != null) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "378523384")) {
                fragment = (Fragment) iSurgeon5.surgeon$dispatch("378523384", new Object[]{this, str, Integer.valueOf(iIncrementAndGet)});
            } else {
                IAdcService iAdcService = (IAdcService) c.getServiceInstance(IAdcService.class);
                if (iAdcService == null) {
                    l.a("HalfScreenWebViewActivity", "IAdcService unavailable, fallback to WebView", new Object[0]);
                } else {
                    boolean config = iAdcService.getConfig("enable_old_half_screen_adapter_adc", true);
                    l.a("HalfScreenWebViewActivity", d.a("adc switch[enable_old_half_screen_adapter_adc]=", config), new Object[0]);
                    if (config) {
                        try {
                            obj = Result.constructor-impl(iAdcService.getFragment(str, (JSONObject) null));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        fragment = (Fragment) obj;
                        if (fragment == null) {
                            l.a("HalfScreenWebViewActivity", "adc getFragment failed, fallback to WebView", new Object[0]);
                        } else {
                            l.a("HalfScreenWebViewActivity", "use ADC container, token=" + iIncrementAndGet + ", url=" + str, new Object[0]);
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "1067216633")) {
                                iSurgeon6.surgeon$dispatch("1067216633", new Object[]{this, Integer.valueOf(iIncrementAndGet)});
                            } else {
                                a aVar = new a(iIncrementAndGet, this);
                                this.h = aVar;
                                z0.d.c().a(aVar);
                            }
                        }
                    }
                }
                fragment = null;
            }
            if (fragment == null) {
                zA = i.a(stringExtra4, "true");
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1947996066")) {
                    fragment = (HalfScreenWebViewFragment) iSurgeon.surgeon$dispatch("1947996066", new Object[]{this, str, Integer.valueOf(iIncrementAndGet), Boolean.valueOf(zA)});
                } else {
                    halfScreenWebViewFragment = new HalfScreenWebViewFragment();
                    halfScreenWebViewFragment.c3();
                    halfScreenWebViewFragment.M2();
                    halfScreenWebViewFragment.l3(iIncrementAndGet);
                    if (str != null) {
                        halfScreenWebViewFragment.N2(str);
                    }
                    halfScreenWebViewFragment.n3(zA);
                    fragment = halfScreenWebViewFragment;
                }
            }
        } else {
            zA = i.a(stringExtra4, "true");
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1947996066")) {
                fragment = (HalfScreenWebViewFragment) iSurgeon.surgeon$dispatch("1947996066", new Object[]{this, str, Integer.valueOf(iIncrementAndGet), Boolean.valueOf(zA)});
            } else {
                halfScreenWebViewFragment = new HalfScreenWebViewFragment();
                halfScreenWebViewFragment.c3();
                halfScreenWebViewFragment.M2();
                halfScreenWebViewFragment.l3(iIncrementAndGet);
                if (str != null) {
                    halfScreenWebViewFragment.N2(str);
                }
                halfScreenWebViewFragment.n3(zA);
                fragment = halfScreenWebViewFragment;
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.b(fragment, 2131363631);
        bVar.o(true);
        e eVar3 = this.g;
        if (eVar3 == null) {
            i.o("mBinding");
            throw null;
        }
        eVar3.d.setVisibility(8);
        if (i.a(stringExtra4, "true")) {
            e eVar4 = this.g;
            if (eVar4 == null) {
                i.o("mBinding");
                throw null;
            }
            eVar4.b.setBackground(null);
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(this, UTPageStatus.UT_H5_IN_WebView);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252206989")) {
            iSurgeon.surgeon$dispatch("-1252206989", new Object[]{this});
            return;
        }
        super.onDestroy();
        a aVar = this.h;
        if (aVar != null) {
            z0.d.c().f(aVar);
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
