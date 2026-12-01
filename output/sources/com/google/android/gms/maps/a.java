package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ICameraUpdateFactoryDelegate f43869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f43870b;

    public static boolean a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean b(Collection collection) {
        return !a(collection);
    }
}
