package com.alibaba.global.payment.ui.utils;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<Activity> f11355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<ViewTreeObserver.OnGlobalLayoutListener> f11356b;

        @Override // com.alibaba.global.payment.ui.utils.k.b
        public final void execute() {
            View viewA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-796529500")) {
                iSurgeon.surgeon$dispatch("-796529500", new Object[]{this});
                return;
            }
            WeakReference<Activity> weakReference = this.f11355a;
            Activity activity = weakReference.get();
            WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference2 = this.f11356b;
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = weakReference2.get();
            if (activity != null && onGlobalLayoutListener != null && (viewA = k.a(activity)) != null) {
                viewA.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            weakReference.clear();
            weakReference2.clear();
        }
    }

    public interface b {
        void execute();
    }

    @Nullable
    public static View a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214937811")) {
            return (View) iSurgeon.surgeon$dispatch("-1214937811", new Object[]{activity});
        }
        if (activity != null) {
            return activity.findViewById(R.id.content);
        }
        return null;
    }

    public static b b(Activity activity, com.alibaba.global.payment.ui.widgets.j jVar) {
        WindowManager.LayoutParams attributes;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438166890")) {
            return (b) iSurgeon.surgeon$dispatch("1438166890", new Object[]{activity, jVar});
        }
        if (activity == null) {
            com.alibaba.global.payment.sdk.util.k.b("Activity or listener is null!");
            return null;
        }
        if (activity.getWindow() != null && (attributes = activity.getWindow().getAttributes()) != null && ((i10 = attributes.softInputMode) == 48 || i10 == 32)) {
            com.alibaba.global.payment.sdk.util.k.b("SoftKeyboard detector can't work with softInputMode is SOFT_INPUT_ADJUST_NOTHING or SOFT_INPUT_ADJUST_PAN");
            return null;
        }
        View viewA = a(activity);
        if (viewA == null) {
            com.alibaba.global.payment.sdk.util.k.b("Activity root is null!");
            return null;
        }
        j jVar2 = new j(activity, viewA, jVar);
        viewA.getViewTreeObserver().addOnGlobalLayoutListener(jVar2);
        a aVar = new a();
        aVar.f11355a = new WeakReference<>(activity);
        aVar.f11356b = new WeakReference<>(jVar2);
        return aVar;
    }
}
