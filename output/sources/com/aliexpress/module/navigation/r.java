package com.aliexpress.module.navigation;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList f33158d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f33159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Intent f33160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33161c;

    public static r b(Activity activity, String str) {
        Class<?> cls;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400578645")) {
            return (r) iSurgeon.surgeon$dispatch("400578645", new Object[]{activity, str});
        }
        r rVar = new r();
        rVar.f33159a = activity;
        rVar.f33161c = str;
        try {
            if (!str.contains(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) {
                List listA = rVar.a(activity);
                if (listA != null && !listA.isEmpty()) {
                    Iterator it = listA.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            cls = null;
                            break;
                        }
                        String str2 = (String) it.next();
                        if (str2.substring(str2.lastIndexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT) + 1, str2.length()).equals(rVar.f33161c)) {
                            cls = Class.forName(str2);
                            break;
                        }
                    }
                } else {
                    cls = null;
                    break;
                }
            } else {
                cls = Class.forName(str);
            }
            if (cls != null) {
                rVar.f33160b = new Intent(activity, cls);
                return rVar;
            }
        } catch (ClassNotFoundException e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
            eu0.i.a("TestNav_init_ClassNotFoundException", e12);
        }
        return rVar;
    }

    public final List a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521470015")) {
            return (List) iSurgeon.surgeon$dispatch("-1521470015", new Object[]{this, activity});
        }
        try {
            ArrayList arrayList = f33158d;
            if (arrayList != null) {
                return arrayList;
            }
            f33158d = new ArrayList();
            for (ActivityInfo activityInfo : activity.getPackageManager().getPackageInfo(wa0.b.a(), 1).activities) {
                f33158d.add(activityInfo.name);
            }
            return f33158d;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.printStackTrace();
            eu0.i.a("TestNav_getAllActivityNames_NameNotFoundException", e12);
            return null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873701850")) {
            iSurgeon.surgeon$dispatch("-1873701850", new Object[]{this});
            return;
        }
        Intent intent = this.f33160b;
        if (intent != null) {
            this.f33159a.startActivity(intent);
        }
    }

    public final r d(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801101032")) {
            return (r) iSurgeon.surgeon$dispatch("-1801101032", new Object[]{this, bundle});
        }
        this.f33160b.putExtras(bundle);
        return this;
    }
}
