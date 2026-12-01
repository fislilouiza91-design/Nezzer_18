package com.facebook.result;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import ca0.d;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.internal.h0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements ServiceConnection {

    @NotNull
    public final Context a;

    @NotNull
    public final h0 b;

    @Nullable
    public d c;
    public boolean d;

    @Nullable
    public Messenger e;
    public final int f;
    public final int g;

    @NotNull
    public final String h;
    public final int i;

    @Nullable
    public final String j;

    public g(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        i.f(str, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.f = 65536;
        this.g = 65537;
        this.h = str;
        this.i = 20121101;
        this.j = str2;
        this.b = new h0(this);
    }

    public final void a(Bundle bundle) {
        if (this.d) {
            this.d = false;
            d dVar = this.c;
            if (dVar == null) {
                return;
            }
            GetTokenLoginMethodHandler.m54tryAuthorize$lambda1((GetTokenLoginMethodHandler) dVar.a, (LoginClient.Request) dVar.b, bundle);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
        i.f(componentName, AuthenticationTokenClaims.JSON_KEY_NAME);
        i.f(iBinder, "service");
        this.e = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.h);
        String str = this.j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        Message messageObtain = Message.obtain((Handler) null, this.f);
        messageObtain.arg1 = this.i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.b);
        try {
            Messenger messenger = this.e;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName componentName) {
        i.f(componentName, AuthenticationTokenClaims.JSON_KEY_NAME);
        this.e = null;
        try {
            this.a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
