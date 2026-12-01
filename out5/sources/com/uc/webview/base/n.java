package com.uc.webview.base;

import android.os.StrictMode;
import android.text.TextUtils;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements SdkGlobalSettings.Interface {
    public final ReentrantReadWriteLock a = new ReentrantReadWriteLock(false);
    public final BitSet b = new BitSet(x.a.length);

    public n() {
        if (j.a.contains(":")) {
            return;
        }
        int[] iArr = KeyIdMap.d;
        if (iArr.length <= 0) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            for (int i : iArr) {
                String strA = w.a("gs-" + KeyIdMap.a[i], (String) null);
                if (strA != null) {
                    set(i, strA);
                }
            }
        } catch (Throwable unused) {
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final String get(int i) {
        try {
            this.a.readLock().lock();
            return x.a[i];
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final Map getModified() {
        try {
            this.a.readLock().lock();
            if (this.b.isEmpty()) {
                this.a.readLock().unlock();
                return null;
            }
            HashMap map = new HashMap();
            for (int i = 0; i < this.b.size(); i++) {
                if (this.b.get(i)) {
                    map.put(Integer.valueOf(i), x.a[i]);
                }
            }
            this.a.readLock().unlock();
            return map;
        } catch (Throwable th) {
            this.a.readLock().unlock();
            throw th;
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean isAccessible(int i, String str) {
        try {
            this.a.readLock().lock();
            return SdkGlobalSettings.isAccessible(str, x.a[i]);
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean set(int i, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock.WriteLock writeLock;
        try {
            this.a.writeLock().lock();
            this.b.set(i);
            String[] strArr = x.a;
            if (TextUtils.equals(str, strArr[i])) {
                return false;
            }
            strArr[i] = str;
            return true;
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
