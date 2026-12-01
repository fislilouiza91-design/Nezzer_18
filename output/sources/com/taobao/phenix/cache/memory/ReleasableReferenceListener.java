package com.taobao.phenix.cache.memory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ReleasableReferenceListener {
    void onReferenceDowngrade2Passable(ReleasableBitmapDrawable releasableBitmapDrawable);

    void onReferenceReleased(ReleasableBitmapDrawable releasableBitmapDrawable);
}
