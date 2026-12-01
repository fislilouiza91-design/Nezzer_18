package com.uc.webview.base;

import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f49237a = new LinkedList();

    public final void a(com.uc.webview.base.klog.d dVar) {
        synchronized (this) {
            try {
                LinkedList linkedList = this.f49237a;
                if (linkedList == null) {
                    return;
                }
                if (linkedList.size() > 512) {
                    while (this.f49237a.size() > 460) {
                        this.f49237a.pop();
                    }
                }
                this.f49237a.add(dVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final LinkedList a() {
        LinkedList linkedList;
        synchronized (this) {
            linkedList = this.f49237a;
            this.f49237a = null;
        }
        return linkedList;
    }
}
