package com.aliexpress.module.placeorder.service.internal.viewCache;

import android.os.Build;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015R,\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/module/placeorder/service/internal/viewCache/ASyncViewCache;", "", "<init>", "()V", "Ljava/util/LinkedList;", "Ljava/lang/ref/SoftReference;", "Landroid/view/View;", "views", "getViewFromPool", "(Ljava/util/LinkedList;)Landroid/view/View;", "", "layoutId", "getViewPool", "(I)Ljava/util/LinkedList;", "getViewPoolAvailableCount", "(I)I", AKPopConfig.ATTACH_MODE_VIEW, "Lkotlin/l;", "putView", "(ILandroid/view/View;)V", "getView", "(I)Landroid/view/View;", "Ljava/util/concurrent/ConcurrentHashMap;", "mViewPools", "Ljava/util/concurrent/ConcurrentHashMap;", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ASyncViewCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final ConcurrentHashMap<Integer, LinkedList<SoftReference<View>>> mViewPools = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.aliexpress.module.placeorder.service.internal.viewCache.ASyncViewCache$getViewPool$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Ljava/util/LinkedList;", "Ljava/lang/ref/SoftReference;", "Landroid/view/View;", "it", "", AbilitySpanImpl.INVOKE, "(Ljava/lang/Integer;)Ljava/util/LinkedList;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements l<Integer, LinkedList<SoftReference<View>>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kv1.l
        @NotNull
        public final LinkedList<SoftReference<View>> invoke(@NotNull Integer it) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "49691213")) {
                return (LinkedList) iSurgeon.surgeon$dispatch("49691213", new Object[]{this, it});
            }
            i.f(it, "it");
            return new LinkedList<>();
        }
    }

    private final View getViewFromPool(LinkedList<SoftReference<View>> views) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507842379")) {
            return (View) iSurgeon.surgeon$dispatch("-507842379", new Object[]{this, views});
        }
        synchronized (views) {
            if (views.isEmpty()) {
                return null;
            }
            View viewFromPool = views.pop().get();
            if (viewFromPool == null) {
                viewFromPool = getViewFromPool(views);
            }
            return viewFromPool;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedList getViewPool$lambda$0(l tmp0, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397200862")) {
            return (LinkedList) iSurgeon.surgeon$dispatch("397200862", new Object[]{tmp0, obj});
        }
        i.f(tmp0, "$tmp0");
        return (LinkedList) tmp0.invoke(obj);
    }

    @Nullable
    public final View getView(int layoutId) {
        View viewFromPool;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866518532")) {
            return (View) iSurgeon.surgeon$dispatch("1866518532", new Object[]{this, Integer.valueOf(layoutId)});
        }
        LinkedList<SoftReference<View>> viewPool = getViewPool(layoutId);
        synchronized (viewPool) {
            viewFromPool = getViewFromPool(viewPool);
        }
        return viewFromPool;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.module.placeorder.service.internal.viewCache.b] */
    @NotNull
    public final LinkedList<SoftReference<View>> getViewPool(int layoutId) {
        LinkedList<SoftReference<View>> linkedListPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790886288")) {
            return (LinkedList) iSurgeon.surgeon$dispatch("-1790886288", new Object[]{this, Integer.valueOf(layoutId)});
        }
        if (Build.VERSION.SDK_INT < 24) {
            LinkedList<SoftReference<View>> linkedList = this.mViewPools.get(Integer.valueOf(layoutId));
            return (linkedList != null || (linkedListPutIfAbsent = this.mViewPools.putIfAbsent(Integer.valueOf(layoutId), (linkedList = new LinkedList<>()))) == null) ? linkedList : linkedListPutIfAbsent;
        }
        ConcurrentHashMap<Integer, LinkedList<SoftReference<View>>> concurrentHashMap = this.mViewPools;
        Integer numValueOf = Integer.valueOf(layoutId);
        final AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(numValueOf, new Function() { // from class: com.aliexpress.module.placeorder.service.internal.viewCache.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ASyncViewCache.getViewPool$lambda$0(anonymousClass1, obj);
            }
        });
        i.e(objComputeIfAbsent, "{\n            mViewPools… LinkedList() }\n        }");
        return (LinkedList) objComputeIfAbsent;
    }

    public final int getViewPoolAvailableCount(int layoutId) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401441961")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1401441961", new Object[]{this, Integer.valueOf(layoutId)})).intValue();
        }
        LinkedList<SoftReference<View>> viewPool = getViewPool(layoutId);
        synchronized (viewPool) {
            Iterator<SoftReference<View>> it = viewPool.iterator();
            i.e(it, "views.iterator()");
            while (it.hasNext()) {
                if (it.next().get() != null) {
                    i12++;
                } else {
                    it.remove();
                }
            }
        }
        return i12;
    }

    public final void putView(int layoutId, @Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772893705")) {
            iSurgeon.surgeon$dispatch("-1772893705", new Object[]{this, Integer.valueOf(layoutId), view});
        } else {
            if (view == null) {
                return;
            }
            LinkedList<SoftReference<View>> viewPool = getViewPool(layoutId);
            synchronized (viewPool) {
                viewPool.offer(new SoftReference<>(view));
            }
        }
    }
}
