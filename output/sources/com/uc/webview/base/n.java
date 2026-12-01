package com.uc.webview.base;

import android.os.StrictMode;
import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements SdkGlobalSettings.Interface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f49234a = new ReentrantReadWriteLock(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BitSet f49235b = new BitSet(x.f49276a.length);

    public n() {
        if (j.f49196a.contains(Constants.Symbol.COLON)) {
            return;
        }
        int[] iArr = KeyIdMap.f49146d;
        if (iArr.length <= 0) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            for (int i12 : iArr) {
                String strA = w.a("gs-" + KeyIdMap.f49143a[i12], (String) null);
                if (strA != null) {
                    set(i12, strA);
                }
            }
        } catch (Throwable unused) {
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final String get(int i12) {
        try {
            this.f49234a.readLock().lock();
            return x.f49276a[i12];
        } finally {
            this.f49234a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final Map getModified() {
        try {
            this.f49234a.readLock().lock();
            if (this.f49235b.isEmpty()) {
                this.f49234a.readLock().unlock();
                return null;
            }
            HashMap map = new HashMap();
            for (int i12 = 0; i12 < this.f49235b.size(); i12++) {
                if (this.f49235b.get(i12)) {
                    map.put(Integer.valueOf(i12), x.f49276a[i12]);
                }
            }
            this.f49234a.readLock().unlock();
            return map;
        } catch (Throwable th2) {
            this.f49234a.readLock().unlock();
            throw th2;
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean isAccessible(int i12, String str) {
        try {
            this.f49234a.readLock().lock();
            return SdkGlobalSettings.isAccessible(str, x.f49276a[i12]);
        } finally {
            this.f49234a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean set(int i12, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock.WriteLock writeLock;
        try {
            this.f49234a.writeLock().lock();
            this.f49235b.set(i12);
            String[] strArr = x.f49276a;
            if (TextUtils.equals(str, strArr[i12])) {
                return false;
            }
            strArr[i12] = str;
            return true;
        } finally {
            this.f49234a.writeLock().unlock();
        }
    }
}
