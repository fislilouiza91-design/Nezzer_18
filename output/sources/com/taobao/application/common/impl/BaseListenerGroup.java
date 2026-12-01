package com.taobao.application.common.impl;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseListenerGroup<T> implements IListenerGroup<T> {
    protected final ArrayList<T> listeners = new ArrayList<>();

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void addListener(final T t7) {
        if (t7 == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.BaseListenerGroup.1
            @Override // java.lang.Runnable
            public void run() {
                if (BaseListenerGroup.this.listeners.contains(t7)) {
                    return;
                }
                BaseListenerGroup.this.listeners.add((T) t7);
            }
        });
    }

    public abstract void innerRunnable(Runnable runnable);

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void removeListener(final T t7) {
        if (t7 == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.BaseListenerGroup.2
            @Override // java.lang.Runnable
            public void run() {
                BaseListenerGroup.this.listeners.remove(t7);
            }
        });
    }
}
