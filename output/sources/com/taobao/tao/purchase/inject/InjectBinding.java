package com.taobao.tao.purchase.inject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InjectBinding {
    public Class implementation;
    public String name;
    public boolean singleton;
    private volatile Object singletonInstance;

    public Object getInstance() throws IllegalAccessException, InstantiationException {
        if (!this.singleton) {
            return this.implementation.newInstance();
        }
        if (this.singletonInstance == null) {
            synchronized (this) {
                try {
                    if (this.singletonInstance == null) {
                        this.singletonInstance = this.implementation.newInstance();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.singletonInstance;
    }
}
