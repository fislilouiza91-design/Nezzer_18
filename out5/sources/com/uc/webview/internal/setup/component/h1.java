package com.uc.webview.internal.setup.component;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 {
    public final ArrayList a;

    public h1(Object obj) {
        ArrayList arrayList;
        if (obj == null) {
            arrayList = new ArrayList();
        } else {
            try {
                List list = (List) com.uc.webview.base.t.a(obj, "getPackageInfo", (Class[]) null, new Object[0]);
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 != null) {
                            arrayList2.add(new f1(obj2));
                        }
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = new ArrayList();
                }
            } catch (Exception e) {
                n0.a(5, "U4Pars", "getPackageInfo exception", e);
            }
        }
        this.a = arrayList;
    }

    public final String toString() {
        return k2.a(this.a);
    }
}
