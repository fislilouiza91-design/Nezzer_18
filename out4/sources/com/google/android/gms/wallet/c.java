package com.google.android.gms.wallet;

import android.app.Activity;
import android.app.Fragment;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static final long a = TimeUnit.MINUTES.toMillis(10);

    @VisibleForTesting
    public static final long b = SystemClock.elapsedRealtime();
    public static final /* synthetic */ int c = 0;

    public static class a extends Fragment {
        public static final /* synthetic */ int d = 0;
        public int a;
        public b<?> b;

        @VisibleForTesting
        public boolean c;

        public final void a(@Nullable xi1.g<? extends com.google.android.gms.wallet.a> gVar) throws PendingIntent.CanceledException {
            if (this.c) {
                return;
            }
            int i = 1;
            this.c = true;
            Activity activity = getActivity();
            activity.getFragmentManager().beginTransaction().remove(this).commit();
            try {
                if (gVar == null) {
                    int i2 = this.a;
                    Intent intent = new Intent();
                    int i3 = c.c;
                    PendingIntent pendingIntentCreatePendingResult = activity.createPendingResult(i2, intent, 1073741824);
                    if (pendingIntentCreatePendingResult == null) {
                        return;
                    }
                    pendingIntentCreatePendingResult.send(0);
                    return;
                }
                int i4 = this.a;
                int i5 = c.c;
                if (activity.isFinishing()) {
                    return;
                }
                if (gVar.j() instanceof ResolvableApiException) {
                    ((ResolvableApiException) gVar.j()).startResolutionForResult(activity, i4);
                    return;
                }
                Intent intent2 = new Intent();
                if (gVar.o()) {
                    gVar.k().putIntoIntent(intent2);
                    i = -1;
                } else if (gVar.j() instanceof ApiException) {
                    ApiException apiException = (ApiException) gVar.j();
                    intent2.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(apiException.getStatusCode(), apiException.getMessage(), (PendingIntent) null));
                } else {
                    if (Log.isLoggable("AutoResolveHelper", 6)) {
                        gVar.j();
                    }
                    intent2.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(8, "Unexpected non API exception when trying to deliver the task result to an activity!"));
                }
                PendingIntent pendingIntentCreatePendingResult2 = activity.createPendingResult(i4, intent2, 1073741824);
                if (pendingIntentCreatePendingResult2 == null) {
                    return;
                }
                pendingIntentCreatePendingResult2.send(i);
            } catch (PendingIntent.CanceledException | IntentSender.SendIntentException unused) {
            }
        }

        @Override // android.app.Fragment
        public final void onCreate(@Nullable Bundle bundle) {
            super.onCreate(bundle);
            this.a = getArguments().getInt("requestCode");
            if (c.b != getArguments().getLong("initializationElapsedRealtime")) {
                this.b = null;
            } else {
                this.b = b.e.get(getArguments().getInt("resolveCallId"));
            }
            this.c = bundle != null && bundle.getBoolean("delivered");
        }

        @Override // android.app.Fragment
        public final void onPause() {
            super.onPause();
            b<?> bVar = this.b;
            if (bVar == null || bVar.b != this) {
                return;
            }
            bVar.b = null;
        }

        @Override // android.app.Fragment
        public final void onResume() throws PendingIntent.CanceledException {
            super.onResume();
            b<?> bVar = this.b;
            if (bVar == null) {
                a(null);
            } else {
                bVar.b = this;
                bVar.b();
            }
        }

        @Override // android.app.Fragment
        public final void onSaveInstanceState(Bundle bundle) {
            super.onSaveInstanceState(bundle);
            bundle.putBoolean("delivered", this.c);
            b<?> bVar = this.b;
            if (bVar == null || bVar.b != this) {
                return;
            }
            bVar.b = null;
        }
    }

    @VisibleForTesting
    public static class b<TResult extends com.google.android.gms.wallet.a> implements xi1.c<TResult>, Runnable {

        @VisibleForTesting
        public static final com.google.android.gms.internal.wallet.c d = new com.google.android.gms.internal.wallet.c(Looper.getMainLooper());

        @VisibleForTesting
        public static final SparseArray<b<?>> e = new SparseArray<>(2);
        public static final AtomicInteger f = new AtomicInteger();
        public int a;
        public a b;
        public xi1.g<TResult> c;

        @Override // xi1.c
        public final void a(@NonNull xi1.g<TResult> gVar) throws PendingIntent.CanceledException {
            this.c = gVar;
            b();
        }

        public final void b() throws PendingIntent.CanceledException {
            if (this.c == null || this.b == null) {
                return;
            }
            e.delete(this.a);
            d.removeCallbacks(this);
            a aVar = this.b;
            xi1.g<TResult> gVar = this.c;
            int i = a.d;
            aVar.a(gVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.delete(this.a);
        }
    }
}
