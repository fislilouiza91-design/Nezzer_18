package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.result.LoginTargetApp;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/internal/j;", "Landroidx/fragment/app/n;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class j extends androidx.fragment.app.n {

    @Nullable
    public Dialog a;

    public final void E2(Bundle bundle, FacebookException facebookException) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        g0 g0Var = g0.a;
        Intent intent = activity.getIntent();
        kotlin.jvm.internal.i.e(intent, "fragmentActivity.intent");
        activity.setResult(facebookException == null ? -1 : 0, g0.f(intent, bundle, facebookException));
        activity.finish();
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        kotlin.jvm.internal.i.f(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if ((this.a instanceof WebDialog) && isResumed()) {
            Dialog dialog = this.a;
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((WebDialog) dialog).d();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        FragmentActivity activity;
        WebDialog mVar;
        super.onCreate(bundle);
        if (this.a == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            g0 g0Var = g0.a;
            kotlin.jvm.internal.i.e(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            Bundle bundleM = g0.m(intent);
            String string = null;
            if (bundleM == null ? false : bundleM.getBoolean("is_fallback", false)) {
                string = bundleM != null ? bundleM.getString("url") : null;
                if (p0.A(string)) {
                    com.facebook.p pVar = com.facebook.p.a;
                    activity.finish();
                    return;
                }
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{com.facebook.p.b()}, 1));
                int i = m.o;
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                WebDialog.b(activity);
                q0.g();
                int i2 = WebDialog.m;
                if (i2 == 0) {
                    q0.g();
                    i2 = WebDialog.m;
                }
                mVar = new m(activity, i2);
                mVar.a = string;
                mVar.b = str;
                mVar.c = new com.alibaba.global.verifysdk.sms.n(this, 4);
            } else {
                String string2 = bundleM == null ? null : bundleM.getString("action");
                Bundle bundle2 = bundleM == null ? null : bundleM.getBundle("params");
                if (p0.A(string2)) {
                    com.facebook.p pVar2 = com.facebook.p.a;
                    activity.finish();
                    return;
                }
                if (string2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                AccessToken.INSTANCE.getClass();
                AccessToken accessTokenD = AccessToken.Companion.d();
                if (!AccessToken.Companion.f()) {
                    q0.e(activity, "context");
                    string = com.facebook.p.b();
                }
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                com.alibaba.global.verifysdk.sms.m mVar2 = new com.alibaba.global.verifysdk.sms.m(this);
                if (accessTokenD != null) {
                    bundle2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, accessTokenD.getApplicationId());
                    bundle2.putString(AccessToken.ACCESS_TOKEN_KEY, accessTokenD.getToken());
                } else {
                    bundle2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, string);
                }
                WebDialog.b(activity);
                mVar = new WebDialog(activity, string2, bundle2, LoginTargetApp.FACEBOOK, mVar2);
            }
            this.a = mVar;
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = this.a;
        if (dialog != null) {
            if (dialog != null) {
                return dialog;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
        }
        E2(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    public final void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        Dialog dialog = this.a;
        if (dialog instanceof WebDialog) {
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((WebDialog) dialog).d();
        }
    }
}
