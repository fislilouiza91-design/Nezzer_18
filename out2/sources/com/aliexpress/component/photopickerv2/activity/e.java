package com.aliexpress.component.photopickerv2.activity;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static ArrayList a = new ArrayList();

    public static void a(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663203467")) {
            iSurgeon.surgeon$dispatch("663203467", new Object[]{fragmentActivity});
            return;
        }
        WeakReference weakReference = new WeakReference(fragmentActivity);
        if (a == null) {
            a = new ArrayList();
        }
        a.add(weakReference);
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538399324")) {
            iSurgeon.surgeon$dispatch("538399324", new Object[0]);
            return;
        }
        ArrayList arrayList = a;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (WeakReference weakReference : a) {
            if (weakReference.get() != null && !((Activity) weakReference.get()).isDestroyed()) {
                ((Activity) weakReference.get()).finish();
            }
        }
        a.clear();
        a = null;
    }

    public static Activity c() {
        WeakReference weakReference;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196361542")) {
            return (Activity) iSurgeon.surgeon$dispatch("-1196361542", new Object[0]);
        }
        ArrayList arrayList = a;
        if (arrayList == null || arrayList.size() <= 0 || (weakReference = (WeakReference) ah1.c.a(1, a)) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static void d(MultiImagePreviewActivity multiImagePreviewActivity) {
        WeakReference weakReference;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594694112")) {
            iSurgeon.surgeon$dispatch("1594694112", new Object[]{multiImagePreviewActivity});
            return;
        }
        ArrayList arrayList = a;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                weakReference = null;
                break;
            }
            weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && weakReference.get() == multiImagePreviewActivity) {
                break;
            }
        }
        if (weakReference != null) {
            a.remove(weakReference);
        }
    }
}
