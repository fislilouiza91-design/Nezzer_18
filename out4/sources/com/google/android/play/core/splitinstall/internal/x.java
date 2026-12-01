package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements m, vh1.a {
    public static void d(ClassLoader classLoader, HashSet hashSet, w wVar) {
        if (hashSet.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            hashSet2.add(((File) it.next()).getParentFile());
        }
        Field fieldH = i0.h(classLoader, "pathList");
        try {
            Object objCast = Object.class.cast(fieldH.get(classLoader));
            h0 h0Var = new h0(objCast, i0.h(objCast, "nativeLibraryDirectories"), List.class);
            synchronized (com.google.android.play.core.splitinstall.d0.class) {
                ArrayList arrayList = new ArrayList((Collection) h0Var.a());
                hashSet2.removeAll(arrayList);
                arrayList.addAll(hashSet2);
                h0Var.b(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            Object[] objArrA = wVar.a(objCast, new ArrayList(hashSet2), arrayList2);
            if (arrayList2.isEmpty()) {
                synchronized (com.google.android.play.core.splitinstall.d0.class) {
                    i0.e(Object.class, objCast, "nativeLibraryPathElements").d(Arrays.asList(objArrA));
                }
                return;
            }
            zzbh zzbhVar = new zzbh("Error in makePathElements");
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList2.get(i));
                } catch (Exception unused) {
                }
            }
            throw zzbhVar;
        } catch (Exception e) {
            String name = fieldH.getName();
            String name2 = classLoader.getClass().getName();
            String name3 = Object.class.getName();
            StringBuilder sbC = ag0.i.c("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return t.d(classLoader, file, file2, z, new u(), "zip", new q());
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public void b(ClassLoader classLoader, HashSet hashSet) {
        d(classLoader, hashSet, new v());
    }

    @Override // vh1.a
    public long c() {
        return System.currentTimeMillis();
    }
}
