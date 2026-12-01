package com.google.android.gms.auth;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.internal.auth.c4;
import com.google.android.gms.internal.auth.d4;
import com.google.android.gms.internal.auth.q0;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.internal.auth.zze;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends i {
    public static void h(@NonNull Activity activity, @NonNull String str) throws GoogleAuthException, IOException {
        Activity activity2;
        com.google.android.gms.common.internal.g.h("Calling this from your main thread can lead to deadlock");
        i.d(activity);
        Bundle bundle = new Bundle();
        i.e(activity, bundle);
        q0.c(activity);
        if (((d4) c4.b.a.zza()).zzc() && i.g(activity)) {
            activity2 = activity;
            final com.google.android.gms.internal.auth.a aVar = new com.google.android.gms.internal.auth.a(activity2, null, com.google.android.gms.internal.auth.a.k, com.google.android.gms.common.api.a.d.b0, com.google.android.gms.common.api.d.a.c);
            final zzbw zzbwVar = new zzbw();
            zzbwVar.zza(str);
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{e.c};
            aVarA.a = new m() { // from class: com.google.android.gms.internal.auth.h4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.m
                public final void a(com.google.android.gms.common.api.a.b bVar, xi1.h hVar) throws RemoteException {
                    ((zzp) ((f4) bVar).s()).zzd(new zzx(aVar, hVar), zzbwVar);
                }
            };
            aVarA.d = 1513;
            try {
                i.c(aVar.b(1, aVarA.a()), "clear token");
                return;
            } catch (ApiException e) {
                i.c.a("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e));
            }
        } else {
            activity2 = activity;
        }
        i.b(activity2, i.b, new g(str, bundle));
    }

    @NonNull
    @Deprecated
    public static String i(@NonNull Context context, @NonNull String str) throws IOException, GoogleAuthException {
        final Context context2;
        TokenData tokenDataA;
        bi1.a aVar = i.c;
        final Account account = new Account(str, "com.google");
        Bundle bundle = new Bundle();
        i.f(account);
        com.google.android.gms.common.internal.g.h("Calling this from your main thread can lead to deadlock");
        com.google.android.gms.common.internal.g.f("oauth2:https://www.googleapis.com/auth/userinfo.profile", "Scope cannot be empty or null.");
        i.f(account);
        i.d(context);
        final Bundle bundle2 = new Bundle(bundle);
        i.e(context, bundle2);
        q0.c(context);
        if (((d4) c4.b.a.zza()).zzc() && i.g(context)) {
            context2 = context;
            final com.google.android.gms.internal.auth.a aVar2 = new com.google.android.gms.internal.auth.a(context2, null, com.google.android.gms.internal.auth.a.k, com.google.android.gms.common.api.a.d.b0, com.google.android.gms.common.api.d.a.c);
            com.google.android.gms.common.internal.g.f("oauth2:https://www.googleapis.com/auth/userinfo.profile", "Scope cannot be null!");
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{e.c};
            aVarA.a = new m() { // from class: com.google.android.gms.internal.auth.g4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.m
                public final void a(com.google.android.gms.common.api.a.b bVar, xi1.h hVar) throws RemoteException {
                    ((zzp) ((f4) bVar).s()).zzf(new zzw(aVar2, hVar), account, "oauth2:https://www.googleapis.com/auth/userinfo.profile", bundle2);
                }
            };
            aVarA.d = 1512;
            try {
                Bundle bundle3 = (Bundle) i.c(aVar2.b(1, aVarA.a()), "token retrieval");
                if (bundle3 != null) {
                    tokenDataA = i.a(context2, bundle3);
                    return tokenDataA.zza();
                }
                aVar.a("Service call returned null.", new Object[0]);
                throw new IOException("Service unavailable.");
            } catch (ApiException e) {
                aVar.a("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "token retrieval", Log.getStackTraceString(e));
                tokenDataA = (TokenData) i.b(context2, i.b, new h() { // from class: com.google.android.gms.auth.f
                    @Override // com.google.android.gms.auth.h
                    public final Object a(IBinder iBinder) throws RemoteException, IOException {
                        Bundle bundleZze = zze.zzb(iBinder).zze(account, "oauth2:https://www.googleapis.com/auth/userinfo.profile", bundle2);
                        if (bundleZze != null) {
                            return i.a(context2, bundleZze);
                        }
                        throw new IOException("Service call returned null");
                    }
                });
            }
        } else {
            context2 = context;
        }
        tokenDataA = (TokenData) i.b(context2, i.b, new h() { // from class: com.google.android.gms.auth.f
            @Override // com.google.android.gms.auth.h
            public final Object a(IBinder iBinder) throws RemoteException, IOException {
                Bundle bundleZze = zze.zzb(iBinder).zze(account, "oauth2:https://www.googleapis.com/auth/userinfo.profile", bundle2);
                if (bundleZze != null) {
                    return i.a(context2, bundleZze);
                }
                throw new IOException("Service call returned null");
            }
        });
        return tokenDataA.zza();
    }
}
