package com.alibaba.aliexpress.masonry.track.visibility;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements VisibilityLifecycle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f9991a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public VisibilityLifecycle.VisibleState f9992b = VisibilityLifecycle.VisibleState.INITIALIZED;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<le.a> f9993c;

    public b(@NonNull le.a aVar) {
        this.f9993c = new WeakReference<>(aVar);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final void a() {
        VisibilityLifecycle.VisibleState visibleState = this.f9992b;
        VisibilityLifecycle.VisibleState visibleState2 = VisibilityLifecycle.VisibleState.VISIBLE;
        if (visibleState == visibleState2) {
            return;
        }
        this.f9992b = visibleState2;
        h(visibleState2);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final void b(@NonNull c cVar) {
        HashSet hashSet;
        if (cVar == null || (hashSet = this.f9991a) == null) {
            return;
        }
        hashSet.add(cVar);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final void c(@NonNull c cVar) {
        HashSet hashSet;
        if (cVar == null || (hashSet = this.f9991a) == null) {
            return;
        }
        hashSet.remove(cVar);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final VisibilityLifecycle.VisibleState d() {
        return this.f9992b;
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final void e() {
        HashSet hashSet = this.f9991a;
        if (hashSet == null || hashSet.size() <= 0) {
            return;
        }
        hashSet.clear();
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public final void f() {
        VisibilityLifecycle.VisibleState visibleState = this.f9992b;
        VisibilityLifecycle.VisibleState visibleState2 = VisibilityLifecycle.VisibleState.INVISIBLE;
        if (visibleState == visibleState2) {
            return;
        }
        this.f9992b = visibleState2;
        h(visibleState2);
    }

    @Nullable
    public final le.a g() {
        WeakReference<le.a> weakReference = this.f9993c;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f9993c.get();
    }

    public final void h(@NonNull VisibilityLifecycle.VisibleState visibleState) {
        HashSet<c> hashSet = this.f9991a;
        if (hashSet == null || hashSet.size() <= 0) {
            return;
        }
        for (c cVar : hashSet) {
            cVar.onVisibleChanged(g(), visibleState);
            if (VisibilityLifecycle.VisibleState.VISIBLE.equals(visibleState)) {
                cVar.onVisible(g());
            } else if (VisibilityLifecycle.VisibleState.INVISIBLE.equals(visibleState)) {
                cVar.onInVisible(g());
            }
        }
    }
}
