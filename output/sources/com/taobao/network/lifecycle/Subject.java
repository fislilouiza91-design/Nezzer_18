package com.taobao.network.lifecycle;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Subject {
    private List<Observer> observers = new CopyOnWriteArrayList();

    public static class Holder {
        private static final Subject INSTANCE = new Subject();

        private Holder() {
        }
    }

    public static Subject instance() {
        return Holder.INSTANCE;
    }

    public void notify(Object obj) {
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().call(obj);
        }
    }

    public void register(Observer observer) {
        this.observers.add(observer);
    }

    public void unregister(Observer observer) {
        this.observers.remove(observer);
    }
}
