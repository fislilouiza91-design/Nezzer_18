package com.taobao.alivfssdk.cache;

import aa0.z0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LruNode<K, V> {
    public boolean isColdNode;
    public boolean isPreEvicted;
    public K key;
    public LruNode<K, V> next;
    public LruNode<K, V> prev;
    public int size;
    public boolean unlinked;
    public V value;
    public int visitCount;

    public LruNode(K k12, V v12, int i12) {
        reset(k12, v12, i12);
    }

    public void insertBefore(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = this.prev;
        if (lruNode2 != null && lruNode2 != this) {
            lruNode2.next = this.next;
        }
        LruNode<K, V> lruNode3 = this.next;
        if (lruNode3 != null && lruNode3 != this) {
            lruNode3.prev = lruNode2;
        }
        this.next = lruNode;
        LruNode<K, V> lruNode4 = lruNode.prev;
        if (lruNode4 != null) {
            lruNode4.next = this;
        }
        this.prev = lruNode4;
        lruNode.prev = this;
    }

    public void reset(K k12, V v12, int i12) {
        this.key = k12;
        this.value = v12;
        this.visitCount = 1;
        this.size = i12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LruNode@");
        sb2.append(hashCode());
        sb2.append("[key:");
        sb2.append(this.key);
        sb2.append(", value:");
        sb2.append(this.value);
        sb2.append(", visitCount:");
        sb2.append(this.visitCount);
        sb2.append(", size:");
        sb2.append(this.size);
        sb2.append(", isColdNode:");
        sb2.append(this.isColdNode);
        sb2.append(", unlinked:");
        return z0.c(sb2, "]", this.unlinked);
    }

    public void unlink() {
        LruNode<K, V> lruNode = this.next;
        if (lruNode != null) {
            lruNode.prev = this.prev;
        }
        LruNode<K, V> lruNode2 = this.prev;
        if (lruNode2 != null) {
            lruNode2.next = lruNode;
        }
        this.prev = null;
        this.next = null;
        this.unlinked = true;
    }
}
