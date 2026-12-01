package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    @Nullable
    public static k b;

    @VisibleForTesting
    public final a a;

    public k(Context context) {
        String strC;
        a aVarA = a.a(context);
        this.a = aVarA;
        aVarA.b();
        String strC2 = aVarA.c("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strC2) || (strC = aVarA.c(a.e("googleSignInOptions", strC2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.zab(strC);
        } catch (JSONException unused) {
        }
    }

    public static synchronized k a(@NonNull Context context) {
        return c(context.getApplicationContext());
    }

    public static synchronized k c(Context context) {
        k kVar = b;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(context);
        b = kVar2;
        return kVar2;
    }

    public final synchronized void b() {
        a aVar = this.a;
        ReentrantLock reentrantLock = aVar.a;
        reentrantLock.lock();
        try {
            aVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
