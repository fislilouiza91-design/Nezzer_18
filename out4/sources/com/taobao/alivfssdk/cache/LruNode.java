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

    public LruNode(K k, V v, int i) {
        reset(k, v, i);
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

    public void reset(K k, V v, int i) {
        this.key = k;
        this.value = v;
        this.visitCount = 1;
        this.size = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LruNode@");
        sb.append(hashCode());
        sb.append("[key:");
        sb.append(this.key);
        sb.append(", value:");
        sb.append(this.value);
        sb.append(", visitCount:");
        sb.append(this.visitCount);
        sb.append(", size:");
        sb.append(this.size);
        sb.append(", isColdNode:");
        sb.append(this.isColdNode);
        sb.append(", unlinked:");
        return z0.c(sb, "]", this.unlinked);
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
