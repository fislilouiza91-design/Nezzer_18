package com.taobao.phenix.strategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ModuleStrategy {
    public final int diskCachePriority;
    public final int memoryCachePriority;
    public final String name;
    public final boolean preloadWithSmall;
    public final boolean scaleFromLarge;
    public final int schedulePriority;

    public ModuleStrategy(String str, int i12, int i13, int i14, boolean z12, boolean z13) {
        this.name = str;
        this.schedulePriority = i12;
        this.memoryCachePriority = i13;
        this.diskCachePriority = i14;
        this.preloadWithSmall = z12;
        this.scaleFromLarge = z13;
    }
}
