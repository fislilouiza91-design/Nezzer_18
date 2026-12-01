package com.taobao.phenix.cache;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.tcommon.core.Preconditions;
import com.taobao.tcommon.log.FLog;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HotEndLruCache<K, V> implements LruCache<K, V> {
    private static final int UPGRADE_HOTEND_THRESHOLD = 2;
    private int HOT_LIMIT_SIZE;
    private int MAX_LIMIT_SIZE;
    private int MAX_PRE_EVICTED_SIZE;
    private LruNode<K, V> mColdHead;
    private int mCurrSize;
    private int mEvictCount;
    private int mHitCount;
    private LruNode<K, V> mHotHead;
    private int mHotSize;
    private HashMap<K, LruNode<K, V>> mLocationMap;
    private int mMissCount;
    private int mPreEvictedSize;
    private int mSizeWhenLastPreEvict;

    public HotEndLruCache(int i12, float f12) {
        resize(i12, f12);
        this.mLocationMap = new HashMap<>();
    }

    private void changeNodePreEvictedState(LruNode<K, V> lruNode, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        synchronized (this) {
            try {
                z15 = z12 != lruNode.isPreEvicted;
                if (z15) {
                    lruNode.isPreEvicted = z12;
                    if (z12) {
                        this.mPreEvictedSize += lruNode.size;
                    } else {
                        this.mPreEvictedSize -= lruNode.size;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z15 && z13) {
            onPreEvictedStateChange(z12, lruNode.key, lruNode.value, z14);
        }
    }

    private void checkMaxSizes() {
        Preconditions.checkArgument(this.MAX_PRE_EVICTED_SIZE < this.MAX_LIMIT_SIZE, "MAX_PRE_EVICTED_SIZE(" + this.MAX_PRE_EVICTED_SIZE + ") must lower than MAX_LIMIT_SIZE(" + this.MAX_LIMIT_SIZE + ")");
    }

    private void makeNewColdHead(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = this.mColdHead;
        if (lruNode2 != null) {
            lruNode.insertBefore(lruNode2);
        }
        resetColdHead(lruNode, true);
    }

    private void makeNewHotHead(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2;
        LruNode<K, V> lruNode3 = this.mHotHead;
        if (lruNode3 != null) {
            lruNode.insertBefore(lruNode3);
        } else {
            lruNode.prev = lruNode;
            lruNode.next = lruNode;
        }
        boolean z12 = this.mColdHead == this.mHotHead;
        resetHotHead(lruNode, true);
        int i12 = this.mHotSize;
        if (i12 <= this.HOT_LIMIT_SIZE || (lruNode2 = this.mColdHead) == null) {
            return;
        }
        if (z12 && lruNode2.prev != lruNode2) {
            this.mHotSize = i12 - lruNode2.size;
            lruNode2.isColdNode = true;
        }
        resetColdHead(lruNode2.prev);
    }

    private void onAddNewNode(LruNode<K, V> lruNode) {
        if (lruNode != null) {
            this.mCurrSize += lruNode.size;
        }
    }

    private void onRemoveNode(LruNode<K, V> lruNode) {
        if (lruNode != null) {
            int i12 = this.mCurrSize;
            int i13 = lruNode.size;
            this.mCurrSize = i12 - i13;
            if (lruNode.isColdNode) {
                return;
            }
            this.mHotSize -= i13;
        }
    }

    private synchronized void preTrimToMaxSize(boolean z12) {
        try {
            LruNode<K, V> lruNode = this.mHotHead;
            if (lruNode != null && (z12 || this.mCurrSize > this.mSizeWhenLastPreEvict)) {
                LruNode<K, V> lruNode2 = lruNode.prev;
                LruNode<K, V> lruNode3 = lruNode2;
                while (this.mPreEvictedSize < this.MAX_PRE_EVICTED_SIZE) {
                    if (lruNode3.visitCount < 2) {
                        changeNodePreEvictedState(lruNode3, true, true, false);
                    }
                    lruNode3 = lruNode3.prev;
                    if (lruNode3 == lruNode2) {
                        break;
                    }
                }
                this.mSizeWhenLastPreEvict = this.mCurrSize;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void remove(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = lruNode.next;
        if (lruNode2 == lruNode) {
            resetHotHead(null);
            resetColdHead(null);
        } else {
            lruNode2.prev = lruNode.prev;
            lruNode.prev.next = lruNode2;
            if (this.mHotHead == lruNode) {
                resetHotHead(lruNode.next);
            }
            if (this.mColdHead == lruNode) {
                resetColdHead(lruNode.next);
            }
        }
        onRemoveNode(lruNode);
    }

    private boolean resetColdHead(LruNode<K, V> lruNode) {
        return resetColdHead(lruNode, false);
    }

    private void resetHotHead(LruNode<K, V> lruNode) {
        resetHotHead(lruNode, false);
    }

    public void board(String str) {
        if (FLog.isLoggable(3)) {
            Integer numValueOf = Integer.valueOf(this.mCurrSize);
            Integer numValueOf2 = Integer.valueOf(this.mHotSize);
            Integer numValueOf3 = Integer.valueOf(this.MAX_LIMIT_SIZE);
            Integer numValueOf4 = Integer.valueOf(this.mPreEvictedSize);
            Integer numValueOf5 = Integer.valueOf(this.MAX_PRE_EVICTED_SIZE);
            int i12 = this.mHitCount;
            UnitedLog.d(str, "%K(%K)/%K, pre-evicted:%K/%K, rate:%.1f%%, count:%d, hits:%d, misses:%d, evicts:%d", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Float.valueOf((i12 * 100.0f) / (i12 + this.mMissCount)), Integer.valueOf(count()), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mEvictCount));
        }
    }

    @Override // com.taobao.phenix.cache.LruCache
    public synchronized void clear() {
        this.mLocationMap.clear();
        resetHotHead(null);
        resetColdHead(null);
        this.mCurrSize = 0;
        this.mHotSize = 0;
        this.mPreEvictedSize = 0;
        this.mSizeWhenLastPreEvict = 0;
    }

    public final synchronized boolean contains(K k12) {
        return this.mLocationMap.containsKey(k12);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized int count() {
        return this.mLocationMap.size();
    }

    @Override // com.taobao.phenix.cache.LruCache
    public V get(K k12) {
        LruNode<K, V> lruNode;
        synchronized (this) {
            try {
                lruNode = this.mLocationMap.get(k12);
                if (lruNode != null) {
                    int i12 = lruNode.visitCount;
                    lruNode.visitCount = i12 < 0 ? 1 : i12 + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lruNode == null) {
            this.mMissCount++;
            return null;
        }
        changeNodePreEvictedState(lruNode, false, true, false);
        this.mHitCount++;
        return lruNode.value;
    }

    public final synchronized int getColdEndCount() {
        int i12;
        i12 = 0;
        for (LruNode<K, V> lruNode = this.mColdHead; lruNode != null && lruNode != this.mHotHead; lruNode = lruNode.next) {
            i12++;
        }
        return i12;
    }

    public final int getHotEndCount() {
        return count() - getColdEndCount();
    }

    public int getSize(V v12) {
        return 1;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized float hotPercent() {
        return this.HOT_LIMIT_SIZE / this.MAX_LIMIT_SIZE;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized boolean isEmpty() {
        return this.mHotHead == null;
    }

    public final synchronized int maxPreEvictedSize() {
        return this.MAX_PRE_EVICTED_SIZE;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized int maxSize() {
        return this.MAX_LIMIT_SIZE;
    }

    public void onNodeRemoved(boolean z12, K k12, V v12) {
    }

    public void onPreEvictedStateChange(boolean z12, K k12, V v12, boolean z13) {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(K k12, V v12) {
        return put(17, k12, v12);
    }

    public synchronized String report() {
        return String.format(Locale.getDefault(), "[HotEndLruCache] %d/%d, hotSize:%d, preEvicted:%d, count:%d, hits:%d, misses:%d, evicts:%d", Integer.valueOf(this.mCurrSize), Integer.valueOf(this.MAX_LIMIT_SIZE), Integer.valueOf(this.mHotSize), Integer.valueOf(this.mPreEvictedSize), Integer.valueOf(count()), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mEvictCount));
    }

    @Override // com.taobao.phenix.cache.LruCache
    public void resize(int i12, float f12) {
        if (i12 < 2 || f12 < 0.0f || f12 >= 1.0f) {
            throw new RuntimeException("HotEndLruCache size parameters error");
        }
        synchronized (this) {
            try {
                this.MAX_LIMIT_SIZE = i12;
                int i13 = (int) (i12 * f12);
                this.HOT_LIMIT_SIZE = i13;
                if (i13 < 1) {
                    this.HOT_LIMIT_SIZE = 1;
                } else if (i12 - i13 < 1) {
                    this.HOT_LIMIT_SIZE = i12 - 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        checkMaxSizes();
        trimTo(this.MAX_LIMIT_SIZE);
    }

    public synchronized void setPreEvictedMaxSize(int i12) {
        this.MAX_PRE_EVICTED_SIZE = i12;
        checkMaxSizes();
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized int size() {
        return this.mCurrSize;
    }

    public final String traverse(int i12) {
        return traverseFromHotHead(i12);
    }

    public final synchronized int traverseCount() {
        int i12;
        LruNode<K, V> lruNode = this.mHotHead;
        i12 = 0;
        while (lruNode != null) {
            i12++;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i12;
    }

    public final String traverseFromColdHead(int i12) {
        return traverse(this.mColdHead, i12);
    }

    public final String traverseFromHotHead(int i12) {
        return traverse(this.mHotHead, i12);
    }

    public final synchronized int traverseSize() {
        int i12;
        LruNode<K, V> lruNode = this.mHotHead;
        i12 = 0;
        while (lruNode != null) {
            i12 += lruNode.size;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i12;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final boolean trimTo(int i12) {
        LruNode<K, V> lruNode = null;
        while (true) {
            synchronized (this) {
                try {
                    if (this.mCurrSize <= i12) {
                        break;
                    }
                    while (true) {
                        lruNode = this.mHotHead.prev;
                        if (lruNode.visitCount < 2) {
                            break;
                        }
                        lruNode.visitCount = 1;
                        resetHotHead(lruNode);
                        do {
                            int i13 = this.HOT_LIMIT_SIZE;
                            if (i13 <= 0 || this.mHotSize <= i13) {
                                break;
                            }
                        } while (resetColdHead(this.mColdHead.prev));
                    }
                    this.mLocationMap.remove(lruNode.key);
                    remove((LruNode) lruNode);
                    this.mEvictCount++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            onNodeRemoved(false, (LruNode) lruNode, true);
        }
        return lruNode != null;
    }

    private void onNodeRemoved(boolean z12, LruNode<K, V> lruNode, boolean z13) {
        changeNodePreEvictedState(lruNode, false, z13, true);
        onNodeRemoved(z12, lruNode.key, lruNode.value);
    }

    private boolean resetColdHead(LruNode<K, V> lruNode, boolean z12) {
        this.mColdHead = lruNode;
        if (lruNode == null || this.mHotHead == lruNode) {
            return false;
        }
        if (!z12 && !lruNode.isColdNode) {
            this.mHotSize -= lruNode.size;
        }
        lruNode.isColdNode = true;
        return true;
    }

    private void resetHotHead(LruNode<K, V> lruNode, boolean z12) {
        if (lruNode != null) {
            if (z12 || lruNode.isColdNode) {
                this.mHotSize += lruNode.size;
            }
            lruNode.isColdNode = false;
        }
        this.mHotHead = lruNode;
    }

    private synchronized String traverse(LruNode lruNode, int i12) {
        if (isEmpty()) {
            return "[NO ELEMENT]";
        }
        StringBuilder sb2 = new StringBuilder();
        LruNode lruNode2 = lruNode;
        for (int i13 = 0; lruNode2 != null && i13 < i12; i13++) {
            if (i13 != 0) {
                sb2.append(" -> ");
            }
            sb2.append(lruNode2.key);
            sb2.append("[");
            sb2.append(lruNode2.size);
            sb2.append(",");
            sb2.append(lruNode2.isColdNode ? "cold" : "hot");
            sb2.append("]");
            lruNode2 = lruNode2.next;
            if (lruNode2 == lruNode) {
                break;
            }
        }
        return sb2.toString();
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(int i12, K k12, V v12) {
        LruNode<K, V> lruNodePut;
        if (k12 == null || v12 == null) {
            return false;
        }
        LruNode<K, V> lruNode = new LruNode<>(k12, v12, getSize(v12));
        if (i12 == 34) {
            lruNode.visitCount = 2;
        }
        if (lruNode.size > this.MAX_LIMIT_SIZE) {
            return false;
        }
        synchronized (this) {
            try {
                lruNodePut = this.mLocationMap.put(k12, lruNode);
                if (lruNodePut != null) {
                    int i13 = lruNodePut.visitCount;
                    remove((LruNode) lruNodePut);
                    lruNode.visitCount = i13 + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lruNodePut != null) {
            onNodeRemoved(true, (LruNode) lruNodePut, true);
        }
        boolean zTrimTo = trimTo(this.MAX_LIMIT_SIZE - lruNode.size);
        synchronized (this) {
            try {
                if (this.mHotHead == null || this.mColdHead == null || !zTrimTo) {
                    makeNewHotHead(lruNode);
                    onAddNewNode(lruNode);
                    if (this.mColdHead == null && this.mCurrSize > this.HOT_LIMIT_SIZE) {
                        resetColdHead(this.mHotHead.prev);
                    }
                } else {
                    makeNewColdHead(lruNode);
                    onAddNewNode(lruNode);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        preTrimToMaxSize(zTrimTo);
        return true;
    }

    public V remove(K k12, boolean z12) {
        LruNode<K, V> lruNodeRemove;
        synchronized (this) {
            try {
                lruNodeRemove = this.mLocationMap.remove(k12);
                if (lruNodeRemove != null) {
                    lruNodeRemove.visitCount = -1;
                    if (lruNodeRemove.prev != null) {
                        remove((LruNode) lruNodeRemove);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lruNodeRemove == null) {
            return null;
        }
        onNodeRemoved(false, (LruNode) lruNodeRemove, z12);
        return lruNodeRemove.value;
    }

    public void resize(int i12, float f12, int i13) {
        synchronized (this) {
            this.MAX_PRE_EVICTED_SIZE = i13;
        }
        resize(i12, f12);
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final V remove(K k12) {
        return remove(k12, true);
    }
}
