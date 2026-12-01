package com.uc.webview.base.loader;

import android.os.ParcelFileDescriptor;
import com.uc.webview.export.multiprocess.n;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends BaseDexClassLoader {
    public final DexFile a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, String str, File file, String str2, ClassLoader classLoader, ParcelFileDescriptor parcelFileDescriptor, String str3, DexFile dexFile) {
        super(parcelFileDescriptor != null ? str3 : str, parcelFileDescriptor != null ? null : file, str2, classLoader);
        this.b = eVar;
        if (parcelFileDescriptor != null) {
            try {
                this.a = a(parcelFileDescriptor, str3, dexFile);
            } catch (Throwable th) {
                throw new RuntimeException("load DexFile failed", th);
            }
        }
    }

    public final DexFile a(ParcelFileDescriptor parcelFileDescriptor, String str, DexFile dexFile) throws Exception {
        if (dexFile == null) {
            dexFile = new DexFile(str);
        }
        Object objA = this.b.k != null ? n.a(parcelFileDescriptor.detachFd()) : null;
        if (objA == null) {
            throw new Exception("cannot load DexFile!");
        }
        Field declaredField = dexFile.getClass().getDeclaredField("mCookie");
        declaredField.setAccessible(true);
        declaredField.set(dexFile, objA);
        return dexFile;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public final Class findClass(String str) {
        Class clsLoadClass;
        DexFile dexFile = this.a;
        return (dexFile == null || (clsLoadClass = dexFile.loadClass(str, this)) == null) ? super.findClass(str) : clsLoadClass;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public final String findLibrary(String str) {
        String strFindLibrary = super.findLibrary(str);
        return (strFindLibrary == null && (getParent() instanceof BaseDexClassLoader)) ? ((BaseDexClassLoader) getParent()).findLibrary(str) : strFindLibrary;
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) throws ClassNotFoundException {
        DexFile dexFile = this.a;
        Class clsLoadClass = dexFile != null ? dexFile.loadClass(str, this) : findLoadedClass(str);
        if (clsLoadClass != null) {
            return clsLoadClass;
        }
        try {
            try {
                return Object.class.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                try {
                    return getParent().loadClass(str);
                } catch (ClassNotFoundException unused) {
                    throw e;
                }
            }
        } catch (ClassNotFoundException unused2) {
            return findClass(str);
        }
    }
}
