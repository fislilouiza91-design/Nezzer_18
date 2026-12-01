package com.alibaba.aliexpress.featuremanager;

import android.content.Intent;
import com.google.android.play.core.splitinstall.SplitInstallException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/android/play/core/splitinstall/e;", "<anonymous>", "()Lcom/google/android/play/core/splitinstall/e;"}, k = 3, mv = {1, 5, 1})
final class FeatureManager$installStateListener$2 extends Lambda implements kv1.a<com.google.android.play.core.splitinstall.e> {
    final /* synthetic */ p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureManager$installStateListener$2(p pVar) {
        super(0);
        this.this$0 = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:92:0x019d  */
    /* JADX INFO: renamed from: invoke$lambda-7, reason: not valid java name */
    public static final void m155invoke$lambda7(p pVar, com.google.android.play.core.splitinstall.d dVar) {
        h hVar;
        y yVar;
        y yVar2;
        Object[] array;
        y yVar3;
        y yVar4;
        y yVar5;
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(dVar, "state");
        kotlin.jvm.internal.i.l(a0.b(dVar), "onStateUpdate: ");
        int iG = dVar.g();
        pVar.f7676c.set(iG);
        s sVar = (s) pVar.f7674a.get(Integer.valueOf(iG));
        if (sVar != null) {
            switch (dVar.h()) {
                case 2:
                    s sVar2 = (s) pVar.f7674a.get(Integer.valueOf(iG));
                    if (sVar2 != null && (yVar = sVar2.f7693f) != null) {
                        yVar.f7714g = dVar.a();
                        yVar.b(dVar.i());
                        if (yVar.f7718k < 0) {
                            yVar.f7718k = System.currentTimeMillis();
                        }
                    }
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
                case 3:
                case 4:
                    s sVar3 = (s) pVar.f7674a.get(Integer.valueOf(iG));
                    if (sVar3 != null && (yVar2 = sVar3.f7693f) != null) {
                        yVar2.f7714g = dVar.a();
                        yVar2.b(dVar.i());
                        if (yVar2.f7719l < 0) {
                            yVar2.f7719l = System.currentTimeMillis();
                        }
                    }
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
                case 5:
                    ArrayList arrayList = sVar.f7688a;
                    if (pVar.i()) {
                        l2.a.b(com.aidc.immortal.a.f6247a).d(new Intent("FeatureManager_ACTION_ON_ALL_FEATURE_INSTALLED"));
                    }
                    synchronized (pVar.f7679f) {
                        try {
                            if (pVar.f7679f.size() > 0) {
                                array = pVar.f7679f.toArray(new Object[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                            } else {
                                array = null;
                            }
                            kotlin.l lVar = kotlin.l.a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (array != null) {
                        int length = array.length;
                        int i10 = 0;
                        while (i10 < length) {
                            Object obj = array[i10];
                            i10++;
                            if (obj instanceof g) {
                                ((g) obj).onInstalled(arrayList);
                            }
                        }
                    }
                    pVar.m();
                    if (sVar.f7694g != 0) {
                        sVar.f7694g = 0;
                    }
                    s sVar4 = (s) pVar.f7674a.remove(Integer.valueOf(iG));
                    if (sVar4 != null && (yVar3 = sVar4.f7693f) != null) {
                        yVar3.f7714g = dVar.i();
                        yVar3.b(dVar.i());
                        r.a(yVar3, 1, null);
                    }
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
                case 6:
                    pVar.m();
                    if (sVar.f7694g != 1) {
                        sVar.f7694g = 1;
                    }
                    new SplitInstallException(dVar.c());
                    s sVar5 = (s) pVar.f7674a.remove(Integer.valueOf(iG));
                    if (sVar5 != null && (yVar4 = sVar5.f7693f) != null) {
                        pVar.f7682i.add(sVar5);
                        r.a(yVar4, 2, Integer.valueOf(dVar.c()));
                    }
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
                case 7:
                    pVar.m();
                    if (sVar.f7694g != 2) {
                        sVar.f7694g = 2;
                    }
                    s sVar6 = (s) pVar.f7674a.remove(Integer.valueOf(iG));
                    if (sVar6 != null && pVar.f7684k.get() && !pVar.f7681h.contains(sVar6)) {
                        pVar.f7681h.add(sVar6);
                        pVar.f7684k.set(false);
                    }
                    if (sVar6 != null && (yVar5 = sVar6.f7693f) != null) {
                        r.a(yVar5, 3, null);
                    }
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
                default:
                    hVar = sVar.f7690c;
                    if (hVar != null) {
                        hVar.c(sVar, dVar);
                    }
                    break;
            }
        }
        pVar.f7677d = dVar;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final com.google.android.play.core.splitinstall.e m156invoke() {
        final p pVar = this.this$0;
        return new com.google.android.play.core.splitinstall.e() { // from class: com.alibaba.aliexpress.featuremanager.q
            public final void a(Object obj) {
                FeatureManager$installStateListener$2.m155invoke$lambda7(pVar, (com.google.android.play.core.splitinstall.d) obj);
            }
        };
    }
}
