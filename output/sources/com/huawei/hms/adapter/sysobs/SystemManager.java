package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SystemManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SystemManager f46800a = new SystemManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f46801b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SystemNotifier f46802c = new a();

    public static SystemManager getInstance() {
        return f46800a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f46802c;
    }

    public void notifyNoticeResult(int i12) {
        f46802c.notifyNoticeObservers(i12);
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f46802c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i12) {
        f46802c.notifyObservers(i12);
    }

    public static class a implements SystemNotifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<SystemObserver> f46803a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int i12) {
            synchronized (SystemManager.f46801b) {
                try {
                    Iterator<SystemObserver> it = this.f46803a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onNoticeResult(i12)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f46801b) {
                try {
                    Iterator<SystemObserver> it = this.f46803a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onSolutionResult(intent, str)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f46803a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f46801b) {
                this.f46803a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f46801b) {
                this.f46803a.remove(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i12) {
            synchronized (SystemManager.f46801b) {
                try {
                    Iterator<SystemObserver> it = this.f46803a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onUpdateResult(i12)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
