package com.alibaba.aliexpresshd.home.manager;

import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f8295a;

    public r(p pVar) {
        this.f8295a = pVar;
    }

    public static void c(p pVar, ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959592618")) {
            iSurgeon.surgeon$dispatch("-1959592618", new Object[]{pVar, imageView});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(imageView, "$imageView");
        p.e(pVar, imageView);
        Object parent = imageView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        pVar.f(view);
    }

    @Override // we.h
    public final boolean a(@NotNull final ImageView imageView, @Nullable Object obj) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467886541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("467886541", new Object[]{this, imageView, obj})).booleanValue();
        }
        kotlin.jvm.internal.i.f(imageView, "imageView");
        final p pVar = this.f8295a;
        imageView.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.q
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        r.c((p) pVar, (ImageView) imageView);
                        break;
                    case 1:
                        CartRequestQueueManager.b((CartRequestQueueManager) pVar, (com.aliexpress.android.aeaicart.repo.requestqueue.c) imageView);
                        break;
                    case 2:
                        ArrayList<Pair> arrayList = (ArrayList) pVar;
                        com.facebook.t tVar = (com.facebook.t) imageView;
                        kotlin.jvm.internal.i.f(tVar, "$requests");
                        for (Pair pair : arrayList) {
                            GraphRequest.b bVar = (GraphRequest.b) pair.first;
                            Object obj2 = pair.second;
                            kotlin.jvm.internal.i.e(obj2, "pair.second");
                            bVar.a((GraphResponse) obj2);
                        }
                        Iterator it = tVar.d.iterator();
                        while (it.hasNext()) {
                            ((com.facebook.t.a) it.next()).a(tVar);
                        }
                        break;
                    case 3:
                        hs0.g.a((hs0.g) pVar, (String) imageView);
                        break;
                    default:
                        s61.i.d((AHERootView) pVar, (SkyLoginRegisterGuideFragmentV3) imageView);
                        break;
                }
            }
        });
        return false;
    }

    @Override // we.h
    public final boolean b(@NotNull ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304524701")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1304524701", new Object[]{this, imageView})).booleanValue();
        }
        kotlin.jvm.internal.i.f(imageView, "imageView");
        return false;
    }
}
