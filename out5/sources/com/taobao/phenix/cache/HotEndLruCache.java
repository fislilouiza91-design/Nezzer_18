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

    public HotEndLruCache(int i, float f) {
        resize(i, f);
        this.mLocationMap = new HashMap<>();
    }

    private void changeNodePreEvictedState(LruNode<K, V> lruNode, boolean z, boolean z2, boolean z3) {
        boolean z4;
        synchronized (this) {
            try {
                z4 = z != lruNode.isPreEvicted;
                if (z4) {
                    lruNode.isPreEvicted = z;
                    if (z) {
                        this.mPreEvictedSize += lruNode.size;
                    } else {
                        this.mPreEvictedSize -= lruNode.size;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4 && z2) {
            onPreEvictedStateChange(z, lruNode.key, lruNode.value, z3);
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
        boolean z = this.mColdHead == this.mHotHead;
        resetHotHead(lruNode, true);
        int i = this.mHotSize;
        if (i <= this.HOT_LIMIT_SIZE || (lruNode2 = this.mColdHead) == null) {
            return;
        }
        if (z && lruNode2.prev != lruNode2) {
            this.mHotSize = i - lruNode2.size;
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
            int i = this.mCurrSize;
            int i2 = lruNode.size;
            this.mCurrSize = i - i2;
            if (lruNode.isColdNode) {
                return;
            }
            this.mHotSize -= i2;
        }
    }

    private synchronized void preTrimToMaxSize(boolean z) {
        try {
            LruNode<K, V> lruNode = this.mHotHead;
            if (lruNode != null && (z || this.mCurrSize > this.mSizeWhenLastPreEvict)) {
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
        } catch (Throwable th) {
            throw th;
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
            int i = this.mHitCount;
            UnitedLog.d(str, "%K(%K)/%K, pre-evicted:%K/%K, rate:%.1f%%, count:%d, hits:%d, misses:%d, evicts:%d", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Float.valueOf((i * 100.0f) / (i + this.mMissCount)), Integer.valueOf(count()), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mEvictCount));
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

    public final synchronized boolean contains(K k) {
        return this.mLocationMap.containsKey(k);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized int count() {
        return this.mLocationMap.size();
    }

    @Override // com.taobao.phenix.cache.LruCache
    public V get(K k) {
        LruNode<K, V> lruNode;
        synchronized (this) {
            try {
                lruNode = this.mLocationMap.get(k);
                if (lruNode != null) {
                    int i = lruNode.visitCount;
                    lruNode.visitCount = i < 0 ? 1 : i + 1;
                }
            } catch (Throwable th) {
                throw th;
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
        int i;
        i = 0;
        for (LruNode<K, V> lruNode = this.mColdHead; lruNode != null && lruNode != this.mHotHead; lruNode = lruNode.next) {
            i++;
        }
        return i;
    }

    public final int getHotEndCount() {
        return count() - getColdEndCount();
    }

    public int getSize(V v) {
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

    public void onNodeRemoved(boolean z, K k, V v) {
    }

    public void onPreEvictedStateChange(boolean z, K k, V v, boolean z2) {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(K k, V v) {
        return put(17, k, v);
    }

    public synchronized String report() {
        return String.format(Locale.getDefault(), "[HotEndLruCache] %d/%d, hotSize:%d, preEvicted:%d, count:%d, hits:%d, misses:%d, evicts:%d", Integer.valueOf(this.mCurrSize), Integer.valueOf(this.MAX_LIMIT_SIZE), Integer.valueOf(this.mHotSize), Integer.valueOf(this.mPreEvictedSize), Integer.valueOf(count()), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mEvictCount));
    }

    @Override // com.taobao.phenix.cache.LruCache
    public void resize(int i, float f) {
        if (i < 2 || f < 0.0f || f >= 1.0f) {
            throw new RuntimeException("HotEndLruCache size parameters error");
        }
        synchronized (this) {
            try {
                this.MAX_LIMIT_SIZE = i;
                int i2 = (int) (i * f);
                this.HOT_LIMIT_SIZE = i2;
                if (i2 < 1) {
                    this.HOT_LIMIT_SIZE = 1;
                } else if (i - i2 < 1) {
                    this.HOT_LIMIT_SIZE = i - 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        checkMaxSizes();
        trimTo(this.MAX_LIMIT_SIZE);
    }

    public synchronized void setPreEvictedMaxSize(int i) {
        this.MAX_PRE_EVICTED_SIZE = i;
        checkMaxSizes();
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final synchronized int size() {
        return this.mCurrSize;
    }

    public final String traverse(int i) {
        return traverseFromHotHead(i);
    }

    public final synchronized int traverseCount() {
        int i;
        LruNode<K, V> lruNode = this.mHotHead;
        i = 0;
        while (lruNode != null) {
            i++;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i;
    }

    public final String traverseFromColdHead(int i) {
        return traverse(this.mColdHead, i);
    }

    public final String traverseFromHotHead(int i) {
        return traverse(this.mHotHead, i);
    }

    public final synchronized int traverseSize() {
        int i;
        LruNode<K, V> lruNode = this.mHotHead;
        i = 0;
        while (lruNode != null) {
            i += lruNode.size;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final boolean trimTo(int i) {
        LruNode<K, V> lruNode = null;
        while (true) {
            synchronized (this) {
                try {
                    if (this.mCurrSize <= i) {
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
                            int i2 = this.HOT_LIMIT_SIZE;
                            if (i2 <= 0 || this.mHotSize <= i2) {
                                break;
                            }
                        } while (resetColdHead(this.mColdHead.prev));
                    }
                    this.mLocationMap.remove(lruNode.key);
                    remove((LruNode) lruNode);
                    this.mEvictCount++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            onNodeRemoved(false, (LruNode) lruNode, true);
        }
        return lruNode != null;
    }

    private void onNodeRemoved(boolean z, LruNode<K, V> lruNode, boolean z2) {
        changeNodePreEvictedState(lruNode, false, z2, true);
        onNodeRemoved(z, lruNode.key, lruNode.value);
    }

    private boolean resetColdHead(LruNode<K, V> lruNode, boolean z) {
        this.mColdHead = lruNode;
        if (lruNode == null || this.mHotHead == lruNode) {
            return false;
        }
        if (!z && !lruNode.isColdNode) {
            this.mHotSize -= lruNode.size;
        }
        lruNode.isColdNode = true;
        return true;
    }

    private void resetHotHead(LruNode<K, V> lruNode, boolean z) {
        if (lruNode != null) {
            if (z || lruNode.isColdNode) {
                this.mHotSize += lruNode.size;
            }
            lruNode.isColdNode = false;
        }
        this.mHotHead = lruNode;
    }

    private synchronized String traverse(LruNode lruNode, int i) {
        if (isEmpty()) {
            return "[NO ELEMENT]";
        }
        StringBuilder sb = new StringBuilder();
        LruNode lruNode2 = lruNode;
        for (int i2 = 0; lruNode2 != null && i2 < i; i2++) {
            if (i2 != 0) {
                sb.append(" -> ");
            }
            sb.append(lruNode2.key);
            sb.append("[");
            sb.append(lruNode2.size);
            sb.append(",");
            sb.append(lruNode2.isColdNode ? "cold" : "hot");
            sb.append("]");
            lruNode2 = lruNode2.next;
            if (lruNode2 == lruNode) {
                break;
            }
        }
        return sb.toString();
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(int i, K k, V v) {
        LruNode<K, V> lruNodePut;
        if (k == null || v == null) {
            return false;
        }
        LruNode<K, V> lruNode = new LruNode<>(k, v, getSize(v));
        if (i == 34) {
            lruNode.visitCount = 2;
        }
        if (lruNode.size > this.MAX_LIMIT_SIZE) {
            return false;
        }
        synchronized (this) {
            try {
                lruNodePut = this.mLocationMap.put(k, lruNode);
                if (lruNodePut != null) {
                    int i2 = lruNodePut.visitCount;
                    remove((LruNode) lruNodePut);
                    lruNode.visitCount = i2 + 1;
                }
            } catch (Throwable th) {
                throw th;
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
            } catch (Throwable th2) {
                throw th2;
            }
        }
        preTrimToMaxSize(zTrimTo);
        return true;
    }

    public V remove(K k, boolean z) {
        LruNode<K, V> lruNodeRemove;
        synchronized (this) {
            try {
                lruNodeRemove = this.mLocationMap.remove(k);
                if (lruNodeRemove != null) {
                    lruNodeRemove.visitCount = -1;
                    if (lruNodeRemove.prev != null) {
                        remove((LruNode) lruNodeRemove);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lruNodeRemove == null) {
            return null;
        }
        onNodeRemoved(false, (LruNode) lruNodeRemove, z);
        return lruNodeRemove.value;
    }

    public void resize(int i, float f, int i2) {
        synchronized (this) {
            this.MAX_PRE_EVICTED_SIZE = i2;
        }
        resize(i, f);
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.phenix.cache.LruCache
    public final V remove(K k) {
        return remove(k, true);
    }
}
