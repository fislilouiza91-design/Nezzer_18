package com.taobao.zcache.core;

import androidx.annotation.NonNull;
import com.taobao.zcache.IZCacheLibraryLoader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class DefaultLibraryLoader implements IZCacheLibraryLoader {
    @Override // com.taobao.zcache.IZCacheLibraryLoader
    public String load(@NonNull String str) {
        try {
            System.loadLibrary(str);
            return null;
        } catch (Throwable th2) {
            return th2.getMessage();
        }
    }
}
