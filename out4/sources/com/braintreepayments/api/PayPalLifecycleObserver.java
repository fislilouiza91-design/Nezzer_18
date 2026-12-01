package com.braintreepayments.api;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class PayPalLifecycleObserver implements androidx.lifecycle.v {

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    public final void r(@NonNull androidx.lifecycle.x xVar, @NonNull Lifecycle.Event event) {
        FragmentActivity activity;
        if (event == Lifecycle.Event.ON_RESUME) {
            if (xVar instanceof FragmentActivity) {
                activity = (FragmentActivity) xVar;
            } else {
                activity = xVar instanceof Fragment ? ((Fragment) xVar).getActivity() : null;
            }
            if (activity != null) {
                new Handler(Looper.getMainLooper()).post(new a());
            }
        }
    }
}
