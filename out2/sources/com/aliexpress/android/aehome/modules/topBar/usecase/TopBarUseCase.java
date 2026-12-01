package com.aliexpress.android.aehome.modules.topBar.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.DisplayMode;
import com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onGlobalCoinAmountChanged$1;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onPigCacheReceived$1;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onThemeChanged$1;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onTopBarFloorDataReceived$1;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onUserAssetsUpdated$1;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import java.util.Iterator;
import java.util.List;
import jw.b;
import jw.e;
import kotlin.NoWhenBranchMatchedException;
import kv1.l;
import kw.c;
import kw.d;
import lw.a;
import lw.f;
import lw.g;
import lw.h;
import lw.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TopBarUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a o = new a();

    @NotNull
    public static final h p = new h(TopBarItemType.COIN, "https://ae-pic-a1.aliexpress-media.com/kf/S579967d80b074c5a84b3b558ced279afP.png", "https://m.aliexpress.com/p/coin-index/index.html?_immersiveMode=true&adc_manifest=coinindex&disableNav=true&from=newHp", "#F6F8F9");

    @Nullable
    public static volatile lw.a q;

    @NotNull
    public final c a;

    @NotNull
    public final d b;

    @NotNull
    public final jw.c c;

    @NotNull
    public final b d;

    @NotNull
    public final jw.a e;

    @NotNull
    public final e f;
    public boolean g;

    @Nullable
    public String h;

    @Nullable
    public Long i;

    @Nullable
    public Boolean j;

    @Nullable
    public g k;

    @Nullable
    public lw.e l;
    public boolean m;

    @Nullable
    public Boolean n;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable lw.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1427355182")) {
                iSurgeon.surgeon$dispatch("1427355182", new Object[]{this, aVar});
            } else {
                TopBarUseCase.q = aVar;
            }
        }

        public final void b(@NotNull lw.a aVar, @NotNull e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044992888")) {
                iSurgeon.surgeon$dispatch("2044992888", new Object[]{this, aVar, eVar});
            } else if (aVar.b()) {
                a(aVar);
                eVar.f(aVar);
            }
        }
    }

    public TopBarUseCase(@NotNull c cVar, @NotNull d dVar, @NotNull jw.c cVar2, @NotNull b bVar, @NotNull jw.a aVar, @NotNull e eVar) {
        this.a = cVar;
        this.b = dVar;
        this.c = cVar2;
        this.d = bVar;
        this.e = aVar;
        this.f = eVar;
        l();
    }

    public static void d(TopBarUseCase topBarUseCase, l lVar) {
        topBarUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053075856")) {
            iSurgeon.surgeon$dispatch("-1053075856", new Object[]{topBarUseCase, lVar, true});
        } else {
            lVar.invoke(topBarUseCase.b(true));
        }
    }

    public final void a(@Nullable g gVar, @NotNull TopBarViewModel$onTopBarFloorDataReceived$1 topBarViewModel$onTopBarFloorDataReceived$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218145597")) {
            iSurgeon.surgeon$dispatch("-1218145597", new Object[]{this, gVar, topBarViewModel$onTopBarFloorDataReceived$1});
            return;
        }
        l();
        this.n = null;
        if (gVar == null) {
            d(this, topBarViewModel$onTopBarFloorDataReceived$1);
            return;
        }
        this.k = gVar;
        if (!this.c.a()) {
            q = null;
            this.l = null;
            this.f.a();
        }
        d(this, topBarViewModel$onTopBarFloorDataReceived$1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:156:0x0267  */
    /* JADX WARN: Code duplicated, block: B:157:0x0276  */
    /* JADX WARN: Code duplicated, block: B:181:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:187:0x02f0  */
    public final i b(boolean z) throws NoWhenBranchMatchedException {
        h hVar;
        int iA;
        boolean z2;
        String strValueOf;
        boolean z3;
        DisplayMode displayMode;
        lw.b c0163b;
        String strB;
        lw.b.a aVar;
        ISurgeon iSurgeon;
        f fVar;
        String strB2;
        lw.e eVar;
        String strK;
        boolean zBooleanValue;
        String strB3;
        List<h> listE;
        Object next;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1161129131")) {
            return (i) iSurgeon2.surgeon$dispatch("1161129131", new Object[]{this, Boolean.valueOf(z)});
        }
        g gVar = this.k;
        h hVarK = k(gVar);
        if (gVar == null || (listE = gVar.e()) == null) {
            hVar = null;
        } else {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((h) next).d() != TopBarItemType.PIG);
            hVar = (h) next;
        }
        if (this.g) {
            Long l = this.i;
            iA = (int) (l != null ? l.longValue() : 0L);
        } else {
            lw.a aVar2 = q;
            iA = aVar2 != null ? aVar2.a() : 0;
        }
        boolean z4 = (hVarK == null || (strB3 = hVarK.b()) == null || strB3.length() == 0) ? false : true;
        DisplayMode displayMode2 = (hVarK == null || hVar != null || iA <= 0) ? DisplayMode.COLLAPSED : DisplayMode.EXPANDED;
        if (z) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-953957361")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-953957361", new Object[]{this, displayMode2})).booleanValue();
            } else if (displayMode2 != DisplayMode.EXPANDED) {
                zBooleanValue = false;
            } else {
                jw.a aVar3 = this.e;
                if (aVar3.b()) {
                    zBooleanValue = true;
                } else {
                    Boolean bool = this.n;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        String strA = this.d.a();
                        boolean zA = kotlin.jvm.internal.i.a(aVar3.a(), strA);
                        boolean z5 = !zA;
                        if (!zA) {
                            aVar3.c(strA);
                        }
                        this.n = Boolean.valueOf(z5);
                        zBooleanValue = z5;
                    }
                }
            }
            z2 = zBooleanValue;
        } else {
            z2 = false;
        }
        if (displayMode2 != DisplayMode.EXPANDED || iA <= 0) {
            strValueOf = null;
        } else {
            strValueOf = iA > 999 ? "999+" : String.valueOf(iA);
        }
        if (z4) {
            Boolean bool2 = this.j;
            if (!kotlin.jvm.internal.i.a(bool2, Boolean.TRUE)) {
                if (!kotlin.jvm.internal.i.a(bool2, Boolean.FALSE)) {
                    if (bool2 != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (iA > 0) {
                    }
                }
                z3 = false;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon4, "-1370745843")) {
            if (hVarK == null || (strB = hVarK.b()) == null || strB.length() == 0) {
                displayMode = displayMode2;
                c0163b = lw.b.c.a;
            } else {
                if (!this.g) {
                    displayMode = displayMode2;
                    lw.a aVar4 = q;
                    if (aVar4 == null || !aVar4.b()) {
                        c0163b = new lw.b.C0163b(hVarK.b(), hVarK.a(), hVarK.c());
                    } else {
                        int iA2 = aVar4.a();
                        String strB4 = hVarK.b();
                        String strA2 = hVarK.a();
                        g gVar2 = this.k;
                        String strG = gVar2 != null ? gVar2.g() : null;
                        g gVar3 = this.k;
                        String strA3 = gVar3 != null ? gVar3.a() : null;
                        g gVar4 = this.k;
                        String strI = gVar4 != null ? gVar4.i() : null;
                        g gVar5 = this.k;
                        String strC = gVar5 != null ? gVar5.c() : null;
                        g gVar6 = this.k;
                        aVar = new lw.b.a(iA2, strValueOf, z3, strB4, strA2, displayMode, strG, strA3, z2, strI, strC, gVar6 != null ? gVar6.b() : null, hVarK.c(), null);
                    }
                } else if (this.h == null && this.i == null) {
                    c0163b = new lw.b.C0163b(hVarK.b(), hVarK.a(), hVarK.c());
                } else {
                    Long l2 = this.i;
                    int iLongValue = (int) (l2 != null ? l2.longValue() : 0L);
                    String strB5 = hVarK.b();
                    String strA4 = hVarK.a();
                    g gVar7 = this.k;
                    String strG2 = gVar7 != null ? gVar7.g() : null;
                    g gVar8 = this.k;
                    String strA5 = gVar8 != null ? gVar8.a() : null;
                    g gVar9 = this.k;
                    String strI2 = gVar9 != null ? gVar9.i() : null;
                    g gVar10 = this.k;
                    String strC2 = gVar10 != null ? gVar10.c() : null;
                    g gVar11 = this.k;
                    displayMode = displayMode2;
                    aVar = new lw.b.a(iLongValue, strValueOf, z3, strB5, strA4, displayMode, strG2, strA5, z2, strI2, strC2, gVar11 != null ? gVar11.b() : null, hVarK.c(), this.h);
                }
                c0163b = aVar;
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863629929")) {
                fVar = (f) iSurgeon.surgeon$dispatch("-863629929", new Object[]{this, hVar});
            } else if (hVar != null || (strB2 = hVar.b()) == null || strB2.length() == 0) {
                fVar = new f(false, null, null, false, null, null);
            } else {
                g gVar12 = this.k;
                boolean zH = gVar12 != null ? gVar12.h() : true;
                String strB6 = hVar.b();
                String strA6 = hVar.a();
                boolean z6 = this.c.a() && zH && (eVar = this.l) != null && eVar.a();
                g gVar13 = this.k;
                fVar = new f(true, strB6, strA6, z6, gVar13 != null ? gVar13.i() : null, hVar.c());
            }
            lw.c cVar = new lw.c(2);
            if (gVar != null) {
                strK = gVar.k();
            } else {
                strK = null;
            }
            return new i(c0163b, fVar, cVar, strK, gVar != null ? gVar.f() : null, this.m, displayMode);
        }
        c0163b = (lw.b) iSurgeon4.surgeon$dispatch("-1370745843", new Object[]{this, hVarK, strValueOf, Boolean.valueOf(z3), displayMode2, Boolean.valueOf(z2)});
        displayMode = displayMode2;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863629929")) {
            fVar = (f) iSurgeon.surgeon$dispatch("-863629929", new Object[]{this, hVar});
        } else if (hVar != null) {
            fVar = new f(false, null, null, false, null, null);
        } else {
            fVar = new f(false, null, null, false, null, null);
        }
        lw.c cVar2 = new lw.c(2);
        if (gVar != null) {
            strK = gVar.k();
        } else {
            strK = null;
        }
        return new i(c0163b, fVar, cVar2, strK, gVar != null ? gVar.f() : null, this.m, displayMode);
    }

    @NotNull
    public final i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270473666")) {
            return (i) iSurgeon.surgeon$dispatch("1270473666", new Object[]{this});
        }
        l();
        return b(true);
    }

    @Nullable
    public final g e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256145107")) {
            return (g) iSurgeon.surgeon$dispatch("-256145107", new Object[]{this});
        }
        l();
        return this.k;
    }

    public final void f(@Nullable String str, @Nullable Long l, @Nullable Boolean bool, @NotNull TopBarViewModel$onGlobalCoinAmountChanged$1 topBarViewModel$onGlobalCoinAmountChanged$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915024503")) {
            iSurgeon.surgeon$dispatch("915024503", new Object[]{this, str, l, bool, topBarViewModel$onGlobalCoinAmountChanged$1});
            return;
        }
        this.g = true;
        this.h = str;
        this.i = l;
        this.j = bool;
        d(this, topBarViewModel$onGlobalCoinAmountChanged$1);
    }

    public final void g(@NotNull lw.d dVar, @NotNull final TopBarViewModel$onPigCacheReceived$1 topBarViewModel$onPigCacheReceived$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354020215")) {
            iSurgeon.surgeon$dispatch("-1354020215", new Object[]{this, dVar, topBarViewModel$onPigCacheReceived$1});
        } else {
            this.f.g(dVar);
            this.b.a(new l<lw.e, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase$onPigCacheReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((lw.e) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull lw.e eVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1608011947")) {
                        iSurgeon2.surgeon$dispatch("1608011947", new Object[]{this, eVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(eVar, "result");
                    this.this$0.l = eVar;
                    if (eVar.b()) {
                        this.this$0.f.h(eVar);
                    }
                    TopBarUseCase.d(this.this$0, topBarViewModel$onPigCacheReceived$1);
                }
            });
        }
    }

    public final void h(boolean z, @NotNull TopBarViewModel$onThemeChanged$1 topBarViewModel$onThemeChanged$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299367786")) {
            iSurgeon.surgeon$dispatch("-299367786", new Object[]{this, Boolean.valueOf(z), topBarViewModel$onThemeChanged$1});
            return;
        }
        this.m = z;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1053075856")) {
            iSurgeon2.surgeon$dispatch("-1053075856", new Object[]{this, topBarViewModel$onThemeChanged$1, Boolean.FALSE});
        } else {
            topBarViewModel$onThemeChanged$1.invoke(b(false));
        }
    }

    public final void i(@NotNull TopBarViewModel$onUserAssetsUpdated$1 topBarViewModel$onUserAssetsUpdated$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569437460")) {
            iSurgeon.surgeon$dispatch("569437460", new Object[]{this, topBarViewModel$onUserAssetsUpdated$1});
        } else {
            j(topBarViewModel$onUserAssetsUpdated$1);
            d(this, topBarViewModel$onUserAssetsUpdated$1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase$refreshOnPageVisible$1] */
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
    public final void j(@NotNull final l<? super i, kotlin.l> lVar) {
        String strB;
        List<h> listE;
        String strB2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501268715")) {
            iSurgeon.surgeon$dispatch("501268715", new Object[]{this, lVar});
            return;
        }
        if (this.c.a()) {
            g gVar = this.k;
            h hVarK = k(gVar);
            if (!this.g && hVarK != null && (strB2 = hVarK.b()) != null && strB2.length() != 0) {
                this.a.b(new l<lw.a, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase$refreshOnPageVisible$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((a) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull a aVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1394014451")) {
                            iSurgeon2.surgeon$dispatch("1394014451", new Object[]{this, aVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(aVar, "result");
                        TopBarUseCase.o.b(aVar, this.this$0.f);
                        if (aVar.b()) {
                            this.this$0.getClass();
                        }
                        TopBarUseCase.d(this.this$0, lVar);
                    }
                });
            }
            h hVar = null;
            Object obj = null;
            hVar = null;
            if (gVar != null && (listE = gVar.e()) != null) {
                for (Object obj2 : listE) {
                    if (((h) obj2).d() == TopBarItemType.PIG) {
                        obj = obj2;
                        break;
                    }
                }
                hVar = (h) obj;
            }
            if (hVar == null || (strB = hVar.b()) == null || strB.length() == 0) {
                return;
            }
            this.b.a(new l<lw.e, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase$refreshOnPageVisible$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    invoke((lw.e) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull lw.e eVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-906071339")) {
                        iSurgeon2.surgeon$dispatch("-906071339", new Object[]{this, eVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(eVar, "result");
                    this.this$0.l = eVar;
                    if (eVar.b()) {
                        this.this$0.f.h(eVar);
                    }
                    TopBarUseCase.d(this.this$0, lVar);
                }
            });
        }
    }

    public final h k(g gVar) {
        List<h> listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954573405")) {
            return (h) iSurgeon.surgeon$dispatch("-1954573405", new Object[]{this, gVar});
        }
        Object obj = null;
        if (gVar != null && gVar.d()) {
            return null;
        }
        if (gVar != null && (listE = gVar.e()) != null) {
            for (Object obj2 : listE) {
                if (((h) obj2).d() == TopBarItemType.COIN) {
                    obj = obj2;
                    break;
                }
            }
            h hVar = (h) obj;
            if (hVar != null) {
                return hVar;
            }
        }
        return p;
    }

    public final void l() {
        h hVar;
        h hVar2;
        g gVar;
        lw.e eVar;
        h hVar3;
        h hVar4;
        List<h> listE;
        List<h> listE2;
        Object obj;
        List<h> listE3;
        Object next;
        List<h> listE4;
        List<h> listE5;
        Object next2;
        List<h> listE6;
        Object next3;
        lw.a aVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974319109")) {
            iSurgeon.surgeon$dispatch("-1974319109", new Object[]{this});
            return;
        }
        g gVar2 = this.k;
        lw.a aVar = q;
        lw.e eVar2 = this.l;
        if (this.k == null) {
            this.k = HomePreloadManager.a.q();
        }
        if (q == null && (aVarB = this.f.b()) != null) {
            q = aVarB;
        }
        if (this.l == null) {
            lw.e eVarR = HomePreloadManager.a.r();
            if (eVarR == null) {
                eVarR = this.f.d();
            }
            this.l = eVarR;
        }
        vw.e eVar3 = vw.e.a;
        if (eVar3.f()) {
            g gVar3 = this.k;
            if (gVar3 == null || (listE6 = gVar3.e()) == null) {
                hVar = null;
            } else {
                Iterator<T> it = listE6.iterator();
                do {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                } while (((h) next3).d() != TopBarItemType.COIN);
                hVar = (h) next3;
            }
            if (gVar3 == null || (listE5 = gVar3.e()) == null) {
                hVar2 = null;
            } else {
                Iterator<T> it2 = listE5.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (((h) next2).d() != TopBarItemType.PIG);
                hVar2 = (h) next2;
            }
            StringBuilder sb = new StringBuilder("[TopBar-Debug] tryFillFromPreload floor before=");
            sb.append(gVar2 != null);
            sb.append(" after=");
            sb.append(gVar3 != null);
            sb.append(" preloadGot=");
            sb.append(HomePreloadManager.a.q() != null);
            sb.append(" items=");
            sb.append((gVar3 == null || (listE4 = gVar3.e()) == null) ? 0 : listE4.size());
            sb.append(" coinItem=");
            sb.append(hVar != null);
            sb.append(" coinImg=");
            String strB = hVar != null ? hVar.b() : null;
            sb.append(!(strB == null || strB.length() == 0));
            sb.append(" pigItem=");
            sb.append(hVar2 != null);
            sb.append(" pigImg=");
            String strB2 = hVar2 != null ? hVar2.b() : null;
            sb.append(!(strB2 == null || strB2.length() == 0));
            sb.append(" | coin before=");
            sb.append(aVar != null);
            sb.append(" after=");
            sb.append(q != null);
            sb.append(" | pig before=");
            sb.append(eVar2 != null);
            sb.append(" after=");
            sb.append(this.l != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            g gVar4 = this.k;
            if (gVar4 == null || (listE3 = gVar4.e()) == null) {
                gVar = gVar4;
                eVar = eVar2;
                hVar3 = null;
            } else {
                Iterator<T> it3 = listE3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        gVar = gVar4;
                        eVar = eVar2;
                        next = null;
                        break;
                    } else {
                        next = it3.next();
                        gVar = gVar4;
                        eVar = eVar2;
                        if (((h) next).d() == TopBarItemType.COIN) {
                            break;
                        }
                        eVar2 = eVar;
                        gVar4 = gVar;
                    }
                }
                hVar3 = (h) next;
            }
            if (gVar == null || (listE2 = gVar.e()) == null) {
                hVar4 = null;
            } else {
                Iterator it4 = listE2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next4 = it4.next();
                    Iterator it5 = it4;
                    if (((h) next4).d() == TopBarItemType.PIG) {
                        obj = next4;
                        break;
                    }
                    it4 = it5;
                }
                hVar4 = (h) obj;
            }
            StringBuilder sb3 = new StringBuilder("[TopBar-Debug] tryFillFromPreload floor before=");
            sb3.append(gVar2 != null);
            sb3.append(" after=");
            sb3.append(gVar != null);
            sb3.append(" preloadGot=");
            sb3.append(HomePreloadManager.a.q() != null);
            sb3.append(" items=");
            sb3.append((gVar == null || (listE = gVar.e()) == null) ? 0 : listE.size());
            sb3.append(" coinItem=");
            sb3.append(hVar3 != null);
            sb3.append(" coinImg=");
            String strB3 = hVar3 != null ? hVar3.b() : null;
            sb3.append(!(strB3 == null || strB3.length() == 0));
            sb3.append(" pigItem=");
            sb3.append(hVar4 != null);
            sb3.append(" pigImg=");
            String strB4 = hVar4 != null ? hVar4.b() : null;
            sb3.append(!(strB4 == null || strB4.length() == 0));
            sb3.append(" | coin before=");
            sb3.append(aVar != null);
            sb3.append(" after=");
            sb3.append(q != null);
            sb3.append(" | pig before=");
            sb3.append(eVar != null);
            sb3.append(" after=");
            System.out.println((Object) a8.a.b(sb3, this.l != null, sb2));
            if (eVar3.g()) {
                eVar3.a().add(string);
            }
        }
    }
}
