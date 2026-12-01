package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.c0;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0368a f43223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43224b;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public static abstract class AbstractC0368a<T extends f, O> extends e<T, O> {
        @NonNull
        @KeepForSdk
        @Deprecated
        public T a(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.c cVar, @NonNull O o11, @NonNull com.google.android.gms.common.api.e.a aVar, @NonNull com.google.android.gms.common.api.e.b bVar) {
            return (T) b(context, looper, cVar, o11, aVar, bVar);
        }

        @NonNull
        @KeepForSdk
        public f b(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.c cVar, @NonNull Object obj, @NonNull com.google.android.gms.common.api.e.a aVar, @NonNull com.google.android.gms.common.api.e.b bVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    @KeepForSdk
    public interface b {
    }

    @KeepForSdk
    public static class c<C extends b> {
    }

    public interface d {

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        @NonNull
        public static final c f43225b0 = new c();

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0369a extends d {
        }

        public interface b extends d {
            @Nullable
            GoogleSignInAccount h();
        }

        public static final class c implements d {
        }
    }

    @VisibleForTesting
    @KeepForSdk
    public static abstract class e<T extends b, O> {
    }

    @KeepForSdk
    public interface f extends b {
        @KeepForSdk
        void a(@NonNull String str);

        @NonNull
        @KeepForSdk
        String b();

        @KeepForSdk
        void c(@NonNull com.google.android.gms.common.internal.b.c cVar);

        @KeepForSdk
        boolean d();

        @KeepForSdk
        void disconnect();

        @KeepForSdk
        boolean e();

        @NonNull
        @KeepForSdk
        Set<Scope> g();

        @KeepForSdk
        void h(@Nullable IAccountAccessor iAccountAccessor, @Nullable Set<Scope> set);

        @KeepForSdk
        void i(@NonNull c0 c0Var);

        @KeepForSdk
        boolean isConnected();

        @KeepForSdk
        boolean isConnecting();

        @KeepForSdk
        int j();

        @NonNull
        @KeepForSdk
        Feature[] k();

        @Nullable
        @KeepForSdk
        String l();
    }

    @KeepForSdk
    public static final class g<C extends f> extends c<C> {
    }

    @KeepForSdk
    public <C extends f> a(@NonNull String str, @NonNull AbstractC0368a<C, O> abstractC0368a, @NonNull g<C> gVar) {
        this.f43224b = str;
        this.f43223a = abstractC0368a;
    }
}
