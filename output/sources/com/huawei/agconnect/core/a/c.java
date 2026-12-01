package com.huawei.agconnect.core.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.taobao.analysis.v3.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46711a;

    public static class a implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry.getValue().intValue() - entry2.getValue().intValue();
        }
    }

    public c(Context context) {
        this.f46711a = context;
    }

    public final ArrayList a() {
        Bundle bundle;
        ul1.b bVar;
        ArrayList<String> arrayList = new ArrayList();
        Context context = this.f46711a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ServiceDiscovery.class), 128);
                bundle = serviceInfo == null ? null : serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException e12) {
                e12.getLocalizedMessage();
            }
        }
        if (bundle != null) {
            HashMap map = new HashMap(10);
            for (String str : bundle.keySet()) {
                if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundle.getString(str))) {
                    String[] strArrSplit = str.split(Constants.Symbol.COLON);
                    if (strArrSplit.length == 2) {
                        try {
                            map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                        } catch (NumberFormatException e13) {
                            e13.getMessage();
                        }
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0], 1000);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(map.entrySet());
            Collections.sort(arrayList2, new a());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str2 : arrayList) {
            try {
                Class<?> cls = Class.forName(str2);
                if (ul1.b.class.isAssignableFrom(cls)) {
                    bVar = (ul1.b) Class.forName(str2).newInstance();
                } else {
                    cls.toString();
                    bVar = null;
                }
            } catch (ClassNotFoundException e14) {
                e14.getMessage();
            } catch (IllegalAccessException e15) {
                e = e15;
                e.getLocalizedMessage();
            } catch (InstantiationException e16) {
                e = e16;
                e.getLocalizedMessage();
            }
            if (bVar != null) {
                bVar.initialize();
                List listA = bVar.a();
                if (listA != null) {
                    arrayList3.addAll(listA);
                }
            }
        }
        arrayList3.size();
        return arrayList3;
    }
}
