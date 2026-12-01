package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static ICameraUpdateFactoryDelegate a;
    public static Boolean b;

    public static boolean a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean b(Collection collection) {
        return !a(collection);
    }
}
