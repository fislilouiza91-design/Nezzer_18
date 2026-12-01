package com.huawei.agconnect.core.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f46717a = new HashMap();

    static {
        new HashMap();
        new HashMap();
    }

    public g(ArrayList arrayList) {
        new HashMap();
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ul1.a aVar = (ul1.a) it.next();
            aVar.getClass();
            this.f46717a.put(null, aVar);
        }
    }
}
