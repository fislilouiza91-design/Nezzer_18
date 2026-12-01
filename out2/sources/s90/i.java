package s90;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.nav.NavRegionConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Nav.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final ResolveInfo a(PackageManager packageManager, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1812002036") ? (ResolveInfo) iSurgeon.surgeon$dispatch("-1812002036", new Object[]{this, packageManager, intent, 65536}) : packageManager.resolveActivity(intent, 65536);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.List] */
    public final List b(PackageManager packageManager, Intent intent) {
        ?? linkedList;
        ActivityInfo activityInfo;
        NavRegionConfiguration annotation;
        Pair pair;
        Activity activityF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893466946")) {
            return (List) iSurgeon.surgeon$dispatch("893466946", new Object[]{this, packageManager, intent, 65536});
        }
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        Pair pair2 = null;
        List<ResolveInfo> listG = listQueryIntentActivities != null ? Nav.g(com.aliexpress.android.countryregion.sdk.a.a().b().a, listQueryIntentActivities) : null;
        if (listG == null || listG.size() <= 1) {
            return listG;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-793767920")) {
            linkedList = (List) iSurgeon2.surgeon$dispatch("-793767920", new Object[]{this, listG});
        } else {
            linkedList = new LinkedList();
            if (listG.size() > 0) {
                String strA = wa0.b.a();
                for (ResolveInfo resolveInfo : listG) {
                    if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && TextUtils.equals(activityInfo.packageName, strA)) {
                        linkedList.add(resolveInfo);
                    }
                }
            }
        }
        if (linkedList.size() <= 1) {
            return listG;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "453608891")) {
            String str = com.aliexpress.android.countryregion.sdk.a.a().b().a;
            Iterator it = listG.iterator();
            ResolveInfo resolveInfo2 = null;
            Class<?> cls = null;
            while (true) {
                if (!it.hasNext()) {
                    if (resolveInfo2 == null) {
                        break;
                    }
                    pair2 = new Pair(resolveInfo2, cls);
                    break;
                }
                ResolveInfo resolveInfo3 = (ResolveInfo) it.next();
                String str2 = resolveInfo3.activityInfo.name;
                try {
                    Class<?> cls2 = Class.forName(str2);
                    List listB = com.aliexpress.service.nav.a.a.b(str2);
                    if (listB != null && listB.get(0) != null && ((com.aliexpress.service.nav.b) listB.get(0)).b() && Nav.i(str, listB)) {
                        pair = new Pair(resolveInfo3, cls2);
                    } else if (cls2.isAnnotationPresent(NavRegionConfiguration.class) && (annotation = cls2.getAnnotation(NavRegionConfiguration.class)) != null && annotation.isHomePage()) {
                        List listAsList = Arrays.asList(annotation.multiRegions());
                        if (!listAsList.contains(str) && !annotation.region().equals(str)) {
                            if (listAsList.contains("GLOBAL") || annotation.region().equals("GLOBAL")) {
                                resolveInfo2 = resolveInfo3;
                                cls = cls2;
                            }
                        }
                        pair = new Pair(resolveInfo3, cls2);
                    }
                    pair2 = pair;
                    break;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        } else {
            pair2 = (Pair) iSurgeon3.surgeon$dispatch("453608891", new Object[]{this, listG});
        }
        if (pair2 == null || (activityF = kb0.a.c().f()) == null) {
            return listG;
        }
        if (activityF.getClass() != pair2.second && !activityF.isTaskRoot()) {
            listG.remove(pair2.first);
            return listG;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((ResolveInfo) pair2.first);
        return arrayList;
    }
}
