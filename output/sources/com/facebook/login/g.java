package com.facebook.login;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.internal.h0;
import com.taobao.zcache.global.ZCacheGlobal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f42777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h0 f42778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ca0.d f42779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Messenger f42781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f42784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f42785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f42786j;

    public g(@NotNull Context context, @NotNull String applicationId, @Nullable String str) {
        kotlin.jvm.internal.i.f(applicationId, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f42777a = applicationContext != null ? applicationContext : context;
        this.f42782f = ZCacheGlobal.ZCacheFeatureDisableIncrement;
        this.f42783g = 65537;
        this.f42784h = applicationId;
        this.f42785i = 20121101;
        this.f42786j = str;
        this.f42778b = new h0(this);
    }

    public final void a(Bundle bundle) {
        if (this.f42780d) {
            this.f42780d = false;
            ca0.d dVar = this.f42779c;
            if (dVar == null) {
                return;
            }
            GetTokenLoginMethodHandler.m145tryAuthorize$lambda1((GetTokenLoginMethodHandler) dVar.f6591a, (LoginClient.Request) dVar.f6592b, bundle);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(service, "service");
        this.f42781e = new Messenger(service);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f42784h);
        String str = this.f42786j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        Message messageObtain = Message.obtain((Handler) null, this.f42782f);
        messageObtain.arg1 = this.f42785i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f42778b);
        try {
            Messenger messenger = this.f42781e;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName name) {
        kotlin.jvm.internal.i.f(name, "name");
        this.f42781e = null;
        try {
            this.f42777a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
