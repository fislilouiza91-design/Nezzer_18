package com.alibaba.global.payment.sdk.model;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import hk.a;
import hk.b;
import hk.c;
import hk.g;
import hk.k;
import hk.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronParser.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1#2:180\n1855#3,2:181\n*S KotlinDebug\n*F\n+ 1 UltronParser.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronParser\n*L\n138#1:181,2\n*E\n"})
public class UltronParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final DMContext f11051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.b f11052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ParseResponseHelper f11053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Set<String> f11054d;

    public interface a extends b {
        @Nullable
        List<hk.a> a(@NotNull IDMComponent iDMComponent);
    }

    public interface b {
        @Nullable
        hk.a b(@NotNull IDMComponent iDMComponent);
    }

    public UltronParser(@NotNull DMContext dMContext, @NotNull com.alibaba.global.payment.sdk.model.b bVar) {
        c cVar = c.f11061a;
        this.f11051a = dMContext;
        this.f11052b = bVar;
        this.f11053c = new ParseResponseHelper(dMContext);
        this.f11054d = o.A(new String[]{"payChannelList", "radioList"});
    }

    public static final List a(final UltronParser ultronParser, IDMComponent iDMComponent) {
        ultronParser.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852087497")) {
            return (List) iSurgeon.surgeon$dispatch("852087497", new Object[]{ultronParser, iDMComponent});
        }
        final ArrayList arrayList = new ArrayList();
        V v10 = iDMComponent.getExtMap().get("children");
        List<? extends IDMComponent> list = v10 instanceof List ? (List) v10 : null;
        if (list == null) {
            return arrayList;
        }
        c.f11061a.b(list, new p<IDMComponent, List<? extends hk.a>, l>() { // from class: com.alibaba.global.payment.sdk.floorcontainer.UltronParser$childrenFloorViewModelsOfComponent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((com.taobao.android.ultron.common.model.IDMComponent) obj, (List<? extends a>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull com.taobao.android.ultron.common.model.IDMComponent iDMComponent2, @NotNull List<? extends a> list2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1931726320")) {
                    iSurgeon2.surgeon$dispatch("-1931726320", new Object[]{this, iDMComponent2, list2});
                    return;
                }
                i.f(iDMComponent2, "<anonymous parameter 0>");
                i.f(list2, "vms");
                UltronParser ultronParser2 = ultronParser;
                for (a aVar : list2) {
                    if (aVar instanceof c) {
                        ((c) aVar).W0(ultronParser2.f11052b);
                    }
                }
                arrayList.addAll(list2);
            }
        });
        return arrayList;
    }

    public final IDMComponent b(IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087346676")) {
            return (IDMComponent) iSurgeon.surgeon$dispatch("1087346676", new Object[]{this, iDMComponent});
        }
        if (iDMComponent == null || iDMComponent.getParent() == null) {
            return null;
        }
        return this.f11054d.contains(iDMComponent.getParent().getTag()) ? iDMComponent.getParent() : b(iDMComponent.getParent());
    }

    @NotNull
    public e c() {
        DMContext dMContext = this.f11051a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372323968")) {
            return (e) iSurgeon.surgeon$dispatch("-372323968", new Object[]{this});
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        final ArrayList arrayList5 = new ArrayList();
        final ArrayList arrayList6 = new ArrayList();
        final ArrayList arrayList7 = new ArrayList();
        final ArrayList arrayList8 = new ArrayList();
        final ArrayList arrayList9 = new ArrayList();
        final ArrayList arrayList10 = new ArrayList();
        try {
            List components = dMContext.getComponents();
            l lVar = null;
            List<? extends IDMComponent> listF = components != null ? f(components) : null;
            if (listF != null) {
                c cVar = c.f11061a;
                try {
                    p<IDMComponent, List<? extends hk.a>, l> pVar = new p<IDMComponent, List<? extends hk.a>, l>() { // from class: com.alibaba.global.payment.sdk.floorcontainer.UltronParser$getUltronData$1$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((IDMComponent) obj, (List<? extends a>) obj2);
                            return l.a;
                        }

                        public final void invoke(@NotNull IDMComponent iDMComponent, @NotNull List<? extends a> list) {
                            List<a> list2;
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1448778764")) {
                                iSurgeon2.surgeon$dispatch("-1448778764", new Object[]{this, iDMComponent, list});
                                return;
                            }
                            i.f(iDMComponent, "component");
                            i.f(list, "vms");
                            List<? extends a> list3 = list;
                            UltronParser ultronParser = this;
                            List<a> list4 = arrayList7;
                            for (d dVar : list3) {
                                if (dVar instanceof c) {
                                    ((c) dVar).W0(ultronParser.f11052b);
                                }
                                if (dVar instanceof k) {
                                    k kVar = (k) dVar;
                                    if (kVar.J()) {
                                        ArrayList arrayListT = v.t(UltronParser.a(ultronParser, iDMComponent), c.class);
                                        if (!arrayListT.isEmpty()) {
                                            Iterator it = arrayListT.iterator();
                                            while (it.hasNext()) {
                                                ((c) it.next()).W0(ultronParser.f11052b);
                                            }
                                            kVar.k0(arrayListT);
                                            list4.addAll(arrayListT);
                                        }
                                    }
                                }
                            }
                            String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                            if (i.a(componentPosition, hc.a.HEADER_KEY)) {
                                list2 = arrayList;
                            } else if (i.a(componentPosition, "footer")) {
                                list2 = arrayList3;
                            } else {
                                boolean z10 = list3 instanceof Collection;
                                if (z10 && list3.isEmpty()) {
                                    list2 = arrayList3;
                                } else {
                                    Iterator<T> it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        if (!(((a) it2.next()) instanceof hk.d)) {
                                            if (z10 && list3.isEmpty()) {
                                                list2 = arrayList9;
                                            } else {
                                                Iterator<T> it3 = list3.iterator();
                                                while (it3.hasNext()) {
                                                    if (!(((a) it3.next()) instanceof g)) {
                                                        if (z10 && list3.isEmpty()) {
                                                            list2 = arrayList5;
                                                        } else {
                                                            Iterator<T> it4 = list3.iterator();
                                                            while (it4.hasNext()) {
                                                                if (!(((a) it4.next()) instanceof n)) {
                                                                    if (z10 && list3.isEmpty()) {
                                                                        list2 = arrayList10;
                                                                    } else {
                                                                        Iterator<T> it5 = list3.iterator();
                                                                        while (it5.hasNext()) {
                                                                            if (!(((a) it5.next()) instanceof b)) {
                                                                                String strA = f.a(iDMComponent);
                                                                                if (strA == null || !strA.equalsIgnoreCase("popover")) {
                                                                                    String strA2 = f.a(iDMComponent);
                                                                                    if (strA2 == null || !strA2.equalsIgnoreCase("validate")) {
                                                                                        String strA3 = f.a(iDMComponent);
                                                                                        list2 = (strA3 == null || !strA3.equalsIgnoreCase("inline")) ? arrayList2 : arrayList6;
                                                                                    } else {
                                                                                        list2 = arrayList8;
                                                                                    }
                                                                                } else {
                                                                                    list2 = arrayList4;
                                                                                }
                                                                            }
                                                                        }
                                                                        list2 = arrayList10;
                                                                    }
                                                                }
                                                            }
                                                            list2 = arrayList5;
                                                        }
                                                    }
                                                }
                                                list2 = arrayList9;
                                            }
                                        }
                                    }
                                    list2 = arrayList3;
                                }
                            }
                            list2.addAll(list);
                        }
                    };
                    arrayList10 = arrayList10;
                    arrayList4 = arrayList4;
                    cVar.b(listF, pVar);
                    lVar = l.a;
                } catch (Throwable th2) {
                    th = th2;
                    arrayList10 = arrayList10;
                    arrayList4 = arrayList4;
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th3) {
            th = th3;
        }
        return new e(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, dMContext.getDynamicTemplateList(), dMContext.getRootComponent(), arrayList10, dMContext.getGlobal());
    }

    @NotNull
    public final e d(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921389340")) {
            return (e) iSurgeon.surgeon$dispatch("921389340", new Object[]{this, jSONObject});
        }
        try {
            this.f11053c.parseResponse(jSONObject);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        return c();
    }

    @NotNull
    public final e e(@NotNull byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421106297")) {
            return (e) iSurgeon.surgeon$dispatch("421106297", new Object[]{this, bArr});
        }
        i.f(bArr, "response");
        try {
            this.f11053c.parseResponse(bArr);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        return c();
    }

    public final List f(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473425338")) {
            return (List) iSurgeon.surgeon$dispatch("-473425338", new Object[]{this, null, list});
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<IDMComponent> arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IDMComponent iDMComponent = (IDMComponent) it.next();
            IDMComponent iDMComponentB = b(iDMComponent);
            if (iDMComponentB != null) {
                ArrayList arrayList3 = (ArrayList) linkedHashMap.get(iDMComponentB.getKey());
                if (arrayList3 != null) {
                    arrayList3.add(iDMComponent);
                } else {
                    String key = iDMComponentB.getKey();
                    i.e(key, "containerParent.key");
                    linkedHashMap.put(key, r.c(new IDMComponent[]{iDMComponent}));
                    arrayList2.add(iDMComponentB);
                    arrayList.add(iDMComponentB);
                }
            } else {
                arrayList.add(iDMComponent);
            }
        }
        if (arrayList2.size() > 0) {
            for (IDMComponent iDMComponent2 : arrayList2) {
                androidx.collection.a extMap = iDMComponent2.getExtMap();
                i.e(extMap, "comp.extMap");
                extMap.put("children", linkedHashMap.get(iDMComponent2.getKey()));
            }
        }
        return arrayList;
    }
}
