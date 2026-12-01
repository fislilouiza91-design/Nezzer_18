package com.alibaba.global.payment.sdk.model;

import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nGBPaymentFloorParserHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GBPaymentFloorParserHelper.kt\ncom/alibaba/global/payment/sdk/floorcontainer/GBPaymentFloorParserHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1855#2,2:64\n1855#2:66\n1856#2:68\n1#3:67\n*S KotlinDebug\n*F\n+ 1 GBPaymentFloorParserHelper.kt\ncom/alibaba/global/payment/sdk/floorcontainer/GBPaymentFloorParserHelper\n*L\n26#1:64,2\n47#1:66\n47#1:68\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f11061a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, UltronParser.b> f11062b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f11063c = new b();

    public static abstract class a implements UltronParser.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-495775002")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-495775002", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            List<hk.a> listA = ((b) this).a(iDMComponent);
            if (listA != null) {
                return (hk.a) y.J(0, listA);
            }
            return null;
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.a
        @Nullable
        public final List<hk.a> a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "576752560")) {
                return (List) iSurgeon.surgeon$dispatch("576752560", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            String containerType = iDMComponent.getContainerType();
            if (i.a(containerType, AHEJSConstants.MODULE_AHE) ? true : i.a(containerType, AHEJSConstants.MODULE_NATIVE)) {
                return q.b(new hk.a(iDMComponent));
            }
            return null;
        }
    }

    public final List<hk.a> a(IDMComponent iDMComponent) {
        List<hk.a> listA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-395584208")) {
            return (List) iSurgeon.surgeon$dispatch("-395584208", new Object[]{this, iDMComponent});
        }
        Collection<UltronParser.b> collectionValues = f11062b.values();
        i.e(collectionValues, "customParsersMap.values");
        for (UltronParser.b bVar : collectionValues) {
            try {
                List<hk.a> listB = null;
                UltronParser.a aVar = bVar instanceof UltronParser.a ? (UltronParser.a) bVar : null;
                if (aVar == null || (listA = aVar.a(iDMComponent)) == null) {
                    hk.a aVarB = bVar.b(iDMComponent);
                    if (aVarB != null) {
                        listB = q.b(aVarB);
                    }
                } else {
                    listB = listA;
                }
                if (listB != null) {
                    return listB;
                }
            } catch (Exception unused) {
            }
        }
        return f11063c.a(iDMComponent);
    }

    public final void b(@NotNull List<? extends IDMComponent> list, @NotNull p<? super IDMComponent, ? super List<? extends hk.a>, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420538854")) {
            iSurgeon.surgeon$dispatch("420538854", new Object[]{this, list, pVar});
            return;
        }
        Collection<UltronParser.b> collectionValues = f11062b.values();
        i.e(collectionValues, "customParsersMap.values");
        synchronized (collectionValues) {
            try {
                for (IDMComponent iDMComponent : list) {
                    List<hk.a> listA = f11061a.a(iDMComponent);
                    if (listA != null) {
                        pVar.invoke(iDMComponent, listA);
                    }
                }
                l lVar = l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(@NotNull String str, @NotNull UltronParser.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990611509")) {
            iSurgeon.surgeon$dispatch("1990611509", new Object[]{this, str, bVar});
            return;
        }
        i.f(str, "tag");
        i.f(bVar, "parser");
        HashMap<String, UltronParser.b> map = f11062b;
        synchronized (map) {
            map.put(str, bVar);
            l lVar = l.a;
        }
    }
}
