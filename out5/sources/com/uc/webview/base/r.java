package com.uc.webview.base;

import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r {
    public LinkedList a = new LinkedList();

    public final void a(com.uc.webview.base.klog.d dVar) {
        synchronized (this) {
            try {
                LinkedList linkedList = this.a;
                if (linkedList == null) {
                    return;
                }
                if (linkedList.size() > 512) {
                    while (this.a.size() > 460) {
                        this.a.pop();
                    }
                }
                this.a.add(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final LinkedList a() {
        LinkedList linkedList;
        synchronized (this) {
            linkedList = this.a;
            this.a = null;
        }
        return linkedList;
    }
}
