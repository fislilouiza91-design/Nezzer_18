package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$1;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$2;
import com.aliexpress.android.moduleaisku.util.z;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s1;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CacheDataManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h a;

    @NotNull
    public final d b;

    @NotNull
    public final kotlin.coroutines.h c;

    @NotNull
    public final kotlin.coroutines.h d;

    @Nullable
    public List<? extends IGalaxyComponent> e;

    @Nullable
    public List<? extends IGalaxyComponent> f;
    public boolean g;
    public boolean h;

    @Nullable
    public c i;

    @Nullable
    public e j;

    @Nullable
    public AIProductDetailFragment$startCacheLookup$1 k;

    @Nullable
    public AIProductDetailFragment$startCacheLookup$2 l;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FindCacheState.values().length];
            iArr[FindCacheState.INIT.ordinal()] = 1;
            iArr[FindCacheState.REPEAT_CACHE_MEMORY.ordinal()] = 2;
            iArr[FindCacheState.BATCH_PRE_REQUEST_CACHE_MEMORY.ordinal()] = 3;
            iArr[FindCacheState.REPEAT_CACHE_DISK.ordinal()] = 4;
            iArr[FindCacheState.BATCH_PRE_REQUEST_CACHE_DISK.ordinal()] = 5;
            a = iArr;
        }
    }

    public CacheDataManager() {
        this(0);
    }

    public final boolean a() {
        boolean zJ = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221501809")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-221501809", new Object[]{this})).booleanValue();
        }
        List<? extends IGalaxyComponent> list = this.e;
        if (list == null) {
            list = this.f;
        }
        this.e = null;
        this.f = null;
        List<? extends IGalaxyComponent> list2 = list;
        if (list2 != null && !list2.isEmpty() && (zJ = j(RenderDataType.LOCAL_FAKE, list))) {
            this.g = true;
        }
        return zJ;
    }

    @NotNull
    public final d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210537772") ? (d) iSurgeon.surgeon$dispatch("210537772", new Object[]{this}) : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1434360257")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1434360257", new Object[]{this})).booleanValue();
        }
        return (!this.g && this.e == null && this.f == null) ? false : true;
    }

    @NotNull
    public final h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067341536") ? (h) iSurgeon.surgeon$dispatch("-2067341536", new Object[]{this}) : this.a;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322168859")) {
            iSurgeon.surgeon$dispatch("322168859", new Object[]{this});
        } else {
            this.a.d();
        }
    }

    public final void f(@NotNull JSONObject jSONObject, @NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97183878")) {
            iSurgeon.surgeon$dispatch("-97183878", new Object[]{this, str, jSONObject, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "rawJson");
        this.a.g(jSONObject, str2);
        c cVar = this.i;
        if (cVar == null) {
            return;
        }
        this.b.m(str, cVar);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135267779")) {
            iSurgeon.surgeon$dispatch("-135267779", new Object[]{this});
            return;
        }
        this.e = null;
        this.f = null;
        this.g = false;
        this.h = false;
        FindCacheState findCacheState = FindCacheState.INIT;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.a.h();
        this.b.k();
    }

    public final void h(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z, @Nullable String str8, @NotNull e eVar, @NotNull AIProductDetailFragment$startCacheLookup$1 aIProductDetailFragment$startCacheLookup$1, @NotNull AIProductDetailFragment$startCacheLookup$2 aIProductDetailFragment$startCacheLookup$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035221019")) {
            iSurgeon.surgeon$dispatch("1035221019", new Object[]{this, str, str2, str3, str4, str5, str6, str7, Boolean.valueOf(z), str8, eVar, aIProductDetailFragment$startCacheLookup$1, aIProductDetailFragment$startCacheLookup$2});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "phaseManager");
        this.i = new c(str, str2, str3, str4, str5, str6, str7, z, str8);
        this.j = eVar;
        this.k = aIProductDetailFragment$startCacheLookup$1;
        this.l = aIProductDetailFragment$startCacheLookup$2;
        this.e = null;
        this.f = null;
        this.g = false;
        this.h = false;
        i(FindCacheState.INIT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(FindCacheState findCacheState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856140264")) {
            iSurgeon.surgeon$dispatch("-1856140264", new Object[]{this, findCacheState});
            return;
        }
        e eVar = this.j;
        if (eVar == null || !eVar.c()) {
            int i = a.a[findCacheState.ordinal()];
            d dVar = this.b;
            if (i == 1) {
                if (z.a.x()) {
                    c cVar = this.i;
                    if (cVar == null) {
                        return;
                    }
                    ?? r0 = new l<List<? extends IGalaxyComponent>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List<? extends IGalaxyComponent>) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull List<? extends IGalaxyComponent> list) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1607939499")) {
                                iSurgeon2.surgeon$dispatch("1607939499", new Object[]{this, list});
                                return;
                            }
                            kotlin.jvm.internal.i.f(list, "components");
                            if (list.isEmpty()) {
                                return;
                            }
                            CacheDataManager cacheDataManager = this.this$0;
                            cacheDataManager.e = list;
                            if (cacheDataManager.h) {
                                cacheDataManager.a();
                            }
                        }
                    };
                    h hVar = this.a;
                    hVar.e(cVar, r0);
                    c cVar2 = this.i;
                    if (kotlin.jvm.internal.i.a(cVar2 != null ? cVar2.f() : null, "cart")) {
                        c cVar3 = this.i;
                        if (cVar3 == null) {
                            return;
                        } else {
                            hVar.f(cVar3, new l<List<? extends IGalaxyComponent>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((List<? extends IGalaxyComponent>) obj);
                                    return kotlin.l.a;
                                }

                                public final void invoke(@NotNull List<? extends IGalaxyComponent> list) {
                                    ISurgeon iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "1353202954")) {
                                        iSurgeon2.surgeon$dispatch("1353202954", new Object[]{this, list});
                                        return;
                                    }
                                    kotlin.jvm.internal.i.f(list, "components");
                                    if (list.isEmpty()) {
                                        return;
                                    }
                                    CacheDataManager cacheDataManager = this.this$0;
                                    cacheDataManager.f = list;
                                    if (cacheDataManager.h) {
                                        cacheDataManager.a();
                                    }
                                }
                            });
                        }
                    }
                }
                c cVar4 = this.i;
                if (cVar4 == null || j(RenderDataType.REPEAT_CACHE, dVar.g(cVar4))) {
                    return;
                }
                i(FindCacheState.REPEAT_CACHE_MEMORY);
                return;
            }
            if (i == 2) {
                c cVar5 = this.i;
                if (cVar5 == null || j(RenderDataType.BATCH_PRE_REQUEST_CACHE, dVar.d(cVar5))) {
                    return;
                }
                i(FindCacheState.BATCH_PRE_REQUEST_CACHE_MEMORY);
                return;
            }
            kotlin.coroutines.h hVar2 = this.c;
            if (i == 3) {
                this.h = true;
                if (a()) {
                    return;
                }
                kotlinx.coroutines.f.a(f0.a(hVar2), (kotlinx.coroutines.z) null, (CoroutineStart) null, new CacheDataManager$startFindCache$3(this, null), 3);
                return;
            }
            if (i == 4) {
                kotlinx.coroutines.f.a(f0.a(hVar2), (kotlinx.coroutines.z) null, (CoroutineStart) null, new CacheDataManager$startFindCache$4(this, null), 3);
            } else {
                if (i != 5) {
                    return;
                }
                a();
            }
        }
    }

    public final boolean j(RenderDataType renderDataType, Object obj) {
        e eVar;
        AIProductDetailFragment$startCacheLookup$1 aIProductDetailFragment$startCacheLookup$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694298513")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1694298513", new Object[]{this, renderDataType, obj})).booleanValue();
        }
        if (obj == null || (eVar = this.j) == null || !eVar.a(renderDataType)) {
            return false;
        }
        if (obj instanceof String) {
            AIProductDetailFragment$startCacheLookup$2 aIProductDetailFragment$startCacheLookup$2 = this.l;
            if (aIProductDetailFragment$startCacheLookup$2 != null) {
                aIProductDetailFragment$startCacheLookup$2.invoke(obj, renderDataType);
            }
        } else if ((obj instanceof List) && (aIProductDetailFragment$startCacheLookup$1 = this.k) != null) {
            aIProductDetailFragment$startCacheLookup$1.invoke((List) obj);
        }
        return true;
    }

    public CacheDataManager(int i) {
        h hVar = new h();
        d dVar = new d();
        ax1.b bVar = q0.a;
        s1 s1Var = u.a;
        ax1.a aVar = q0.b;
        kotlin.jvm.internal.i.f(s1Var, "mainDispatcher");
        kotlin.jvm.internal.i.f(aVar, "diskDispatcher");
        this.a = hVar;
        this.b = dVar;
        this.c = s1Var;
        this.d = aVar;
        FindCacheState findCacheState = FindCacheState.INIT;
    }
}
