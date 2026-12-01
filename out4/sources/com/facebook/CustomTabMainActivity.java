package com.facebook;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import com.facebook.internal.g0;
import com.facebook.internal.j0;
import com.facebook.internal.p0;
import com.facebook.result.CustomTabLoginMethodHandler;
import com.facebook.result.LoginTargetApp;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/facebook/CustomTabMainActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "Companion", "a", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CustomTabMainActivity extends Activity {
    public boolean a = true;

    @Nullable
    public CustomTabMainActivity$onCreate$redirectReceiver$1 b;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    public static final String EXTRA_ACTION = kotlin.jvm.internal.i.l(".extra_action", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String EXTRA_PARAMS = kotlin.jvm.internal.i.l(".extra_params", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String EXTRA_CHROME_PACKAGE = kotlin.jvm.internal.i.l(".extra_chromePackage", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String EXTRA_URL = kotlin.jvm.internal.i.l(".extra_url", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String EXTRA_TARGET_APP = kotlin.jvm.internal.i.l(".extra_targetApp", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String REFRESH_ACTION = kotlin.jvm.internal.i.l(".action_refresh", "CustomTabMainActivity");

    @JvmField
    @NotNull
    public static final String NO_ACTIVITY_EXCEPTION = kotlin.jvm.internal.i.l(".no_activity_exception", "CustomTabMainActivity");

    /* JADX INFO: renamed from: com.facebook.CustomTabMainActivity$a, reason: from kotlin metadata */
    public static final class Companion {
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoginTargetApp.valuesCustom().length];
            iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            a = iArr;
        }
    }

    public final void a(int i, Intent intent) {
        Bundle bundle;
        CustomTabMainActivity$onCreate$redirectReceiver$1 customTabMainActivity$onCreate$redirectReceiver$1 = this.b;
        if (customTabMainActivity$onCreate$redirectReceiver$1 != null) {
            l2.a.b(this).e(customTabMainActivity$onCreate$redirectReceiver$1);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(EXTRA_URL);
            if (stringExtra != null) {
                INSTANCE.getClass();
                Uri uri = Uri.parse(stringExtra);
                p0 p0Var = p0.a;
                bundle = p0.F(uri.getQuery());
                bundle.putAll(p0.F(uri.getFragment()));
            } else {
                bundle = new Bundle();
            }
            g0 g0Var = g0.a;
            Intent intent2 = getIntent();
            kotlin.jvm.internal.i.e(intent2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            Intent intentF = g0.f(intent2, bundle, null);
            if (intentF != null) {
                intent = intentF;
            }
            setResult(i, intent);
        } else {
            g0 g0Var2 = g0.a;
            Intent intent3 = getIntent();
            kotlin.jvm.internal.i.e(intent3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            setResult(i, g0.f(intent3, null, null));
        }
        finish();
    }

    /* JADX WARN: Type inference failed for: r11v11, types: [android.content.BroadcastReceiver, com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1] */
    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        LoginTargetApp loginTargetApp;
        com.facebook.internal.c cVar;
        boolean z;
        Uri uriA;
        super.onCreate(savedInstanceState);
        if (kotlin.jvm.internal.i.a(CustomTabActivity.CUSTOM_TAB_REDIRECT_ACTION, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (savedInstanceState != null || (stringExtra = getIntent().getStringExtra(EXTRA_ACTION)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(EXTRA_PARAMS);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_CHROME_PACKAGE);
        LoginTargetApp.Companion companion = LoginTargetApp.INSTANCE;
        String stringExtra3 = getIntent().getStringExtra(EXTRA_TARGET_APP);
        companion.getClass();
        LoginTargetApp[] loginTargetAppArrValuesCustom = LoginTargetApp.valuesCustom();
        int length = loginTargetAppArrValuesCustom.length;
        int i = 0;
        do {
            if (i >= length) {
                loginTargetApp = LoginTargetApp.FACEBOOK;
                break;
            } else {
                loginTargetApp = loginTargetAppArrValuesCustom[i];
                i++;
            }
        } while (!kotlin.jvm.internal.i.a(loginTargetApp.getTargetApp(), stringExtra3));
        if (b.a[loginTargetApp.ordinal()] == 1) {
            cVar = new com.facebook.internal.z(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (stringExtra.equals(CustomTabLoginMethodHandler.OAUTH_DIALOG)) {
                p0 p0Var = p0.a;
                uriA = p0.a(bundleExtra, j0.b(), "oauth/authorize");
            } else {
                p0 p0Var2 = p0.a;
                uriA = p0.a(bundleExtra, j0.b(), p.e() + "/dialog/" + stringExtra);
            }
            if (!dh1.a.b(cVar)) {
                try {
                    cVar.a = uriA;
                } catch (Throwable th) {
                    dh1.a.a(cVar, th);
                }
            }
        } else {
            cVar = new com.facebook.internal.c(stringExtra, bundleExtra);
        }
        if (dh1.a.b(cVar)) {
            z = false;
        } else {
            try {
                ReentrantLock reentrantLock = com.facebook.result.b.d;
                reentrantLock.lock();
                CustomTabsSession customTabsSession = com.facebook.result.b.c;
                com.facebook.result.b.c = null;
                reentrantLock.unlock();
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                if (customTabsSession != null) {
                    intent.setPackage(customTabsSession.c.getPackageName());
                    IBinder iBinderAsBinder = customTabsSession.b.asBinder();
                    Bundle bundle = new Bundle();
                    androidx.core.app.j.b(bundle, "android.support.customtabs.extra.SESSION", iBinderAsBinder);
                    intent.putExtras(bundle);
                }
                if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle2 = new Bundle();
                    androidx.core.app.j.b(bundle2, "android.support.customtabs.extra.SESSION", (IBinder) null);
                    intent.putExtras(bundle2);
                }
                intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent.putExtras(new Bundle());
                intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                CustomTabsIntent customTabsIntent = new CustomTabsIntent(intent);
                customTabsIntent.a.setPackage(stringExtra2);
                try {
                    customTabsIntent.a(this, cVar.a);
                    z = true;
                } catch (ActivityNotFoundException unused) {
                    z = false;
                }
            } catch (Throwable th2) {
                dh1.a.a(cVar, th2);
            }
        }
        this.a = false;
        if (!z) {
            setResult(0, getIntent().putExtra(NO_ACTIVITY_EXCEPTION, true));
            finish();
        } else {
            ?? r11 = new BroadcastReceiver() { // from class: com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, @NotNull Intent intent2) {
                    kotlin.jvm.internal.i.f(context, "context");
                    kotlin.jvm.internal.i.f(intent2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                    Intent intent3 = new Intent(this.this$0, (Class<?>) CustomTabMainActivity.class);
                    intent3.setAction(CustomTabMainActivity.REFRESH_ACTION);
                    String str = CustomTabMainActivity.EXTRA_URL;
                    intent3.putExtra(str, intent2.getStringExtra(str));
                    intent3.addFlags(603979776);
                    this.this$0.startActivity(intent3);
                }
            };
            this.b = r11;
            l2.a.b(this).c((BroadcastReceiver) r11, new IntentFilter(CustomTabActivity.CUSTOM_TAB_REDIRECT_ACTION));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        super.onNewIntent(intent);
        if (kotlin.jvm.internal.i.a(REFRESH_ACTION, intent.getAction())) {
            l2.a.b(this).d(new Intent(CustomTabActivity.DESTROY_ACTION));
            a(-1, intent);
        } else if (kotlin.jvm.internal.i.a(CustomTabActivity.CUSTOM_TAB_REDIRECT_ACTION, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.a) {
            a(0, null);
        }
        this.a = true;
    }
}
