package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class g {
    public static final /* synthetic */ int d = 0;

    @NotNull
    public final a a;

    @NotNull
    public final l2.a b;
    public boolean c;

    public final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NotNull Context context, @NotNull Intent intent) {
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if ("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED".equals(intent.getAction())) {
                p0 p0Var = p0.a;
                p pVar = p.a;
                g.this.a((AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public g() {
        q0.g();
        a aVar = new a();
        this.a = aVar;
        l2.a aVarB = l2.a.b(p.a());
        kotlin.jvm.internal.i.e(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.b = aVarB;
        if (this.c) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        aVarB.c(aVar, intentFilter);
        this.c = true;
    }

    public abstract void a(@Nullable AccessToken accessToken, @Nullable AccessToken accessToken2);
}
