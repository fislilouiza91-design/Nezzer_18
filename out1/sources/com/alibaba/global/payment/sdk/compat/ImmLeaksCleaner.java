package com.alibaba.global.payment.sdk.compat;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImmLeaksCleaner implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f11039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f11040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f11041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f11042e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AEBasicActivity f11043a;

    public ImmLeaksCleaner(AEBasicActivity aEBasicActivity) {
        this.f11043a = aEBasicActivity;
    }

    @Override // androidx.p002lifecycle.v
    public final void r(x xVar, Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849691344")) {
            iSurgeon.surgeon$dispatch("849691344", new Object[]{this, xVar, event});
            return;
        }
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f11039b == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2115169077")) {
                iSurgeon2.surgeon$dispatch("2115169077", new Object[0]);
            } else {
                try {
                    f11039b = 2;
                    Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                    f11041d = declaredField;
                    declaredField.setAccessible(true);
                    Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                    f11042e = declaredField2;
                    declaredField2.setAccessible(true);
                    Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                    f11040c = declaredField3;
                    declaredField3.setAccessible(true);
                    f11039b = 1;
                } catch (NoSuchFieldException unused) {
                }
            }
        }
        if (f11039b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f11043a.getSystemService("input_method");
            try {
                Object obj = f11040c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f11041d.get(inputMethodManager);
                                if (view != null) {
                                    if (!view.isAttachedToWindow()) {
                                        try {
                                            f11042e.set(inputMethodManager, null);
                                            inputMethodManager.isActive();
                                        } catch (IllegalAccessException unused2) {
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (ClassCastException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
