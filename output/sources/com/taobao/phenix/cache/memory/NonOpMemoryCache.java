package com.taobao.phenix.cache.memory;

import com.taobao.phenix.cache.LruCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NonOpMemoryCache implements LruCache<String, CachedRootImage> {
    @Override // com.taobao.phenix.cache.LruCache
    public void clear() {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public int count() {
        return 0;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public CachedRootImage get(String str) {
        return null;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public float hotPercent() {
        return 0.0f;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean isEmpty() {
        return true;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public int maxSize() {
        return 0;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(int i12, String str, CachedRootImage cachedRootImage) {
        return false;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public CachedRootImage remove(String str) {
        return null;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public void resize(int i12, float f12) {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public int size() {
        return 0;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean trimTo(int i12) {
        return false;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(String str, CachedRootImage cachedRootImage) {
        return false;
    }
}
