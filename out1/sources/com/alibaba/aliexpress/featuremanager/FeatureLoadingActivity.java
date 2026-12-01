package com.alibaba.aliexpress.featuremanager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.Toolbar;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.adc.ui.impl.AdcHalfActivity;
import com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.AddOnGridAdapter;
import com.aliexpress.module.cart.cod.dialog.CODCapDialog;
import com.aliexpress.module.onboard.ui.cookies.LandingCookieFragment;
import com.aliexpress.module.qrcode.view.XSLayoutV2;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003¨\u0006\u001a"}, d2 = {"Lcom/alibaba/aliexpress/featuremanager/FeatureLoadingActivity;", "Lcom/aliexpress/framework/AlgBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", CodeInputView.EMPTY_TEXT, "needTrack", "()Z", CodeInputView.EMPTY_TEXT, "getPage", "()Ljava/lang/String;", "getSPM_B", CodeInputView.EMPTY_TEXT, "requestCode", "resultCode", "Landroid/content/Intent;", AHEScrollableLayout.MSG_PROPERTY_data, "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Companion", "a", "feature-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FeatureLoadingActivity extends AlgBaseActivity {
    public static final int CONFIRMATION_REQUEST_CODE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String EXTRA_COMMAND_URL = "FeatureLoadingActivity.EXTRA_commandUrl";

    @NotNull
    public static final String EXTRA_FALLBACK_URL = "FeatureLoadingActivity.EXTRA_fallbackUrl";

    @NotNull
    public static final String EXTRA_FEATURE = "FeatureLoadingActivity.EXTRA_feature";

    @NotNull
    public static final String EXTRA_TARGET_COMPONENT = "FeatureLoadingActivity.EXTRA_target_component";

    @NotNull
    public static final String PAGE = "FeatureLoading";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PageInstallPresenter f7623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Intent f7624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f7625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f7626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f7627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7628g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p f7622a = p.f7672n.a(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7629h = -1;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity$a, reason: from kotlin metadata */
    public static final class Companion {
    }

    @JvmStatic
    public static final boolean intercept(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        INSTANCE.getClass();
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(str, "command");
        kotlin.jvm.internal.i.f(str2, "url");
        p pVarA = p.f7672n.a(context);
        pVarA.e(str);
        pVarA.e(str);
        return false;
    }

    @JvmStatic
    public static final boolean interceptIntent(@NotNull Context context, @NotNull ComponentName componentName, @NotNull Intent intent) {
        INSTANCE.getClass();
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(componentName, "component");
        kotlin.jvm.internal.i.f(intent, "intent");
        Iterator it = p.f7672n.a(context).f7680g.entrySet().iterator();
        while (it.hasNext()) {
            ((f) ((Map.Entry) it.next()).getValue()).getClass();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        Boolean bool;
        Intent intent;
        String str = this.f7627f;
        if (str != null) {
            boolean z10 = this.f7628g;
            kotlin.jvm.internal.i.f(str, "feature");
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("splits", str)});
            String str2 = SplashScreen.track.spmD;
            Pair pair = new Pair("needInstall", "1");
            if (z10) {
                str2 = "1";
            }
            LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{pair, new Pair("installed", str2)});
            hb0.b.a("FeatureManager", "featureUsage", linkedHashMapK, linkedHashMapK2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(linkedHashMapK);
            linkedHashMap.putAll(linkedHashMapK2);
            kotlin.l lVar = kotlin.l.a;
            ke.i.u("featureUsage", linkedHashMap);
        }
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("featureName", this.f7627f);
            linkedHashMap2.put("installed", String.valueOf(this.f7628g));
            if (this.f7629h > 0) {
                linkedHashMap2.put("loadingCost", String.valueOf(System.currentTimeMillis() - this.f7629h));
            }
            ke.i.u("feature_module_loading_end", linkedHashMap2);
        } catch (Exception unused) {
        }
        if (this.f7628g) {
            String str3 = this.f7627f;
            if (str3 != null) {
                this.f7622a.f(str3);
            }
            String str4 = this.f7625d;
            if (str4 == null) {
                bool = null;
            } else {
                Nav.d(this).z(str4);
                bool = Boolean.TRUE;
            }
            if (bool == null && (intent = this.f7624c) != null) {
                startActivity(intent);
            }
        }
        super.finish();
    }

    @NotNull
    public String getPage() {
        return PAGE;
    }

    @NotNull
    public String getSPM_B() {
        return PAGE;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode != 1) {
            super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(requestCode, resultCode, data);
            return;
        }
        PageInstallPresenter pageInstallPresenter = this.f7623b;
        if (pageInstallPresenter == null) {
            kotlin.jvm.internal.i.o("featureInstallPresenter");
            throw null;
        }
        if (resultCode == 0) {
            pageInstallPresenter.m(pageInstallPresenter.f7617f, null, pageInstallPresenter.f(2131888006), true);
            s sVar = pageInstallPresenter.f7617f;
            y yVar = sVar == null ? null : sVar.f7693f;
            if (yVar != null) {
                yVar.f7711d = 3;
            }
        } else {
            s sVar2 = pageInstallPresenter.f7617f;
            y yVar2 = sVar2 == null ? null : sVar2.f7693f;
            if (yVar2 != null) {
                yVar2.f7711d = 2;
            }
        }
        s sVar3 = pageInstallPresenter.f7617f;
        if (sVar3 != null) {
            sVar3.f7692e = false;
        }
        pageInstallPresenter.f7617f = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String str;
        final int i10 = 0;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra(EXTRA_FALLBACK_URL);
        kotlin.l lVar = null;
        if (stringExtra == null) {
            stringExtra = null;
        }
        this.f7626e = stringExtra;
        String stringExtra2 = intent.getStringExtra(EXTRA_COMMAND_URL);
        if (stringExtra2 == null) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent((ComponentName) intent2.getParcelableExtra(EXTRA_TARGET_COMPONENT));
            intent2.removeExtra(EXTRA_FEATURE);
            intent2.removeExtra(EXTRA_TARGET_COMPONENT);
            kotlin.l lVar2 = kotlin.l.a;
            this.f7624c = intent2;
            stringExtra2 = null;
        }
        this.f7625d = stringExtra2;
        String stringExtra3 = intent.getStringExtra(EXTRA_FEATURE);
        if (stringExtra3 != null) {
            this.f7627f = stringExtra3;
            setContentView(2131559284);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("featureName", this.f7627f);
                ke.i.f(getPage(), "feature_module_loading_start", linkedHashMap);
            } catch (Exception unused) {
            }
            p pVar = this.f7622a;
            f fVarF = pVar.f(stringExtra3);
            String string = (fVarF == null || (str = fVarF.f7655b) == null) ? null : getString(2131887994, str);
            if (string == null) {
                string = getString(2131887993);
            }
            setTitle(string);
            View viewFindViewById = findViewById(2131366870);
            Toolbar toolbar = viewFindViewById instanceof Toolbar ? (Toolbar) viewFindViewById : null;
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                toolbar.setNavigationIcon(2131232187);
                toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object obj = this;
                        switch (i10) {
                            case 0:
                                FeatureLoadingActivity.Companion companion = FeatureLoadingActivity.INSTANCE;
                                FeatureLoadingActivity featureLoadingActivity = (FeatureLoadingActivity) obj;
                                kotlin.jvm.internal.i.f(featureLoadingActivity, "this$0");
                                featureLoadingActivity.finish();
                                break;
                            case 1:
                                AdcHalfActivity.o((AdcHalfActivity) obj, view);
                                break;
                            case 2:
                                BagsPopupManager.f((PopupWindow) obj, view);
                                break;
                            case 3:
                                XSLayoutV2.d((XSLayoutV2) obj);
                                break;
                            case 4:
                                ik0.a.S((AddOnGridAdapter.onBindViewHolder.1) obj, view);
                                break;
                            case 5:
                                CODCapDialog.I2((CODCapDialog) obj, view);
                                break;
                            case 6:
                                LandingCookieFragment.G2((LandingCookieFragment) obj, view);
                                break;
                            default:
                                SkyPasskeySettingActivity.m((SkyPasskeySettingActivity) obj, view);
                                break;
                        }
                    }
                });
            }
            this.f7623b = new PageInstallPresenter(this, new kv1.l<s, kotlin.l>() { // from class: com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity$init$3
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity] */
                public final void invoke(@NotNull s sVar) {
                    kotlin.jvm.internal.i.f(sVar, "it");
                    int i11 = sVar.f7694g;
                    if (i11 == 0) {
                        this.this$0.f7628g = true;
                        this.this$0.finish();
                    } else if (i11 == 1) {
                        this.this$0.f7628g = false;
                        String str2 = this.this$0.f7626e;
                        if (str2 == null) {
                            return;
                        }
                        ?? r1 = this.this$0;
                        Nav.d((Context) r1).z(str2);
                        r1.finish();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((s) obj);
                    return kotlin.l.a;
                }
            });
            s.b bVar = new s.b();
            bVar.f7698d = "page";
            bVar.a(stringExtra3);
            bVar.f7699e = true;
            PageInstallPresenter pageInstallPresenter = this.f7623b;
            if (pageInstallPresenter == null) {
                kotlin.jvm.internal.i.o("featureInstallPresenter");
                throw null;
            }
            bVar.f7697c = pageInstallPresenter;
            pVar.d(new s(bVar));
            lVar = kotlin.l.a;
        }
        if (lVar == null) {
            finish();
        }
        this.f7629h = System.currentTimeMillis();
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
