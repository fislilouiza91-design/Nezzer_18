package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements m {
    public static void c(ClassLoader classLoader, HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            "Adding native library parent directory: ".concat(String.valueOf(file.getParentFile().getAbsolutePath()));
            hashSet2.add(file.getParentFile());
        }
        Field fieldH = i0.h(classLoader, "pathList");
        try {
            g0 g0VarE = i0.e(File.class, Object.class.cast(fieldH.get(classLoader)), "nativeLibraryDirectories");
            hashSet2.removeAll(Arrays.asList((File[]) g0VarE.a()));
            synchronized (com.google.android.play.core.splitinstall.d0.class) {
                hashSet2.size();
                g0VarE.d(hashSet2);
            }
        } catch (Exception e) {
            String name = fieldH.getName();
            String name2 = classLoader.getClass().getName();
            String name3 = Object.class.getName();
            StringBuilder sbC = ag0.i.c("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e);
        }
    }

    public static boolean d(ClassLoader classLoader, File file, File file2, boolean z, s sVar, String str, r rVar) {
        ArrayList arrayList = new ArrayList();
        Field fieldH = i0.h(classLoader, "pathList");
        try {
            Object objCast = Object.class.cast(fieldH.get(classLoader));
            g0 g0VarE = i0.e(Object.class, objCast, "dexElements");
            List listAsList = Arrays.asList((Object[]) g0VarE.a());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listAsList) {
                Field fieldH2 = i0.h(obj, str);
                try {
                    arrayList2.add((File) File.class.cast(fieldH2.get(obj)));
                } catch (Exception e) {
                    String name = fieldH2.getName();
                    String name2 = obj.getClass().getName();
                    String name3 = File.class.getName();
                    StringBuilder sbC = ag0.i.c("Failed to get value of field ", name, " of type ", name2, " on object of type ");
                    sbC.append(name3);
                    throw new zzbl(sbC.toString(), e);
                }
            }
            if (arrayList2.contains(file2)) {
                return true;
            }
            if (!z && !rVar.b(objCast, file2, file)) {
                "Should be optimized ".concat(String.valueOf(file2.getPath()));
                return false;
            }
            g0VarE.c(Arrays.asList(sVar.a(objCast, new ArrayList(Collections.singleton(file2)), file, arrayList)));
            if (arrayList.isEmpty()) {
                return true;
            }
            zzbh zzbhVar = new zzbh("DexPathList.makeDexElement failed");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList.get(i));
                } catch (Exception unused) {
                }
            }
            i0.e(IOException.class, objCast, "dexElementsSuppressedExceptions").c(arrayList);
            throw zzbhVar;
        } catch (Exception e2) {
            String name4 = fieldH.getName();
            String name5 = classLoader.getClass().getName();
            String name6 = Object.class.getName();
            StringBuilder sbC2 = ag0.i.c("Failed to get value of field ", name4, " of type ", name5, " on object of type ");
            sbC2.append(name6);
            throw new zzbl(sbC2.toString(), e2);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z, new p(), "zip", new q());
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public final void b(ClassLoader classLoader, HashSet hashSet) {
        c(classLoader, hashSet);
    }
}
