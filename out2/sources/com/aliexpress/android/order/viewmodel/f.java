package com.aliexpress.android.order.viewmodel;

import android.content.Context;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.DynamicBlock;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final b a;

    @NotNull
    public List<? extends jt.b> b;

    @NotNull
    public List<? extends jt.b> c;

    @NotNull
    public List<? extends jt.b> d;

    @Nullable
    public List<? extends AHETemplateItem> e;

    public static final class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final jt.c a;

        public a(@NotNull jt.c cVar) {
            this.a = cVar;
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        @NotNull
        public final String a(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930683110")) {
                return (String) iSurgeon.surgeon$dispatch("930683110", new Object[]{this, iGalaxyComponent});
            }
            kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
            String strA = this.a.a().a(iGalaxyComponent);
            kotlin.jvm.internal.i.e(strA, "frameworkParser.getGalax…yncRequestData(component)");
            return strA;
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        public final boolean b() {
            JSONObject data;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1500391919")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1500391919", new Object[]{this})).booleanValue();
            }
            IGalaxyComponent iGalaxyComponentF = f();
            Boolean bool = (iGalaxyComponentF == null || (data = iGalaxyComponentF.getData()) == null) ? null : data.getBoolean("hasMore");
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        @NotNull
        public final c c(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-89720069")) {
                return (c) iSurgeon.surgeon$dispatch("-89720069", new Object[]{this, jSONObject});
            }
            kotlin.jvm.internal.i.f(jSONObject, "response");
            jt.a aVarE = this.a.e(jSONObject);
            EmptyList emptyListE = aVarE.e();
            if (emptyListE == null) {
                emptyListE = EmptyList.INSTANCE;
            }
            EmptyList emptyListC = aVarE.c();
            if (emptyListC == null) {
                emptyListC = EmptyList.INSTANCE;
            }
            EmptyList emptyListD = aVarE.d();
            if (emptyListD == null) {
                emptyListD = EmptyList.INSTANCE;
            }
            return new c(emptyListE, emptyListC, emptyListD, aVarE.a());
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        public final void d(@NotNull s sVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-819160377")) {
                iSurgeon.surgeon$dispatch("-819160377", new Object[]{this, sVar});
            } else {
                this.a.f(sVar);
            }
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "222145510")) {
                iSurgeon.surgeon$dispatch("222145510", new Object[]{this});
            } else {
                this.a.a().x();
            }
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        @Nullable
        public final IGalaxyComponent f() {
            Object next;
            IGalaxyComponent dynamicComponent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "856843468")) {
                return (IGalaxyComponent) iSurgeon.surgeon$dispatch("856843468", new Object[]{this});
            }
            Iterator<T> it = this.a.a().j().values().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                dynamicComponent = ((DynamicBlock) next).getDynamicComponent();
            } while (!kotlin.jvm.internal.i.a(dynamicComponent != null ? dynamicComponent.getCompName() : null, "app_oml_pagination"));
            DynamicBlock dynamicBlock = (DynamicBlock) next;
            if (dynamicBlock != null) {
                return dynamicBlock.getDynamicComponent();
            }
            return null;
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        @Nullable
        public final c g(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1674152292")) {
                return (c) iSurgeon.surgeon$dispatch("-1674152292", new Object[]{this, jSONObject});
            }
            kotlin.jvm.internal.i.f(jSONObject, "response");
            jt.a aVarD = this.a.d(jSONObject);
            if (aVarD == null) {
                return null;
            }
            EmptyList emptyListE = aVarD.e();
            if (emptyListE == null) {
                emptyListE = EmptyList.INSTANCE;
            }
            EmptyList emptyListC = aVarD.c();
            if (emptyListC == null) {
                emptyListC = EmptyList.INSTANCE;
            }
            EmptyList emptyListD = aVarD.d();
            if (emptyListD == null) {
                emptyListD = EmptyList.INSTANCE;
            }
            return new c(emptyListE, emptyListC, emptyListD, aVarD.a());
        }

        @Override // com.aliexpress.android.order.viewmodel.f.b
        public final void reset() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2018069")) {
                iSurgeon.surgeon$dispatch("2018069", new Object[]{this});
            } else {
                this.a.g();
            }
        }
    }

    public interface b {
        @NotNull
        String a(@NotNull IGalaxyComponent iGalaxyComponent);

        boolean b();

        @NotNull
        c c(@NotNull JSONObject jSONObject);

        void d(@NotNull s sVar);

        void e();

        @Nullable
        IGalaxyComponent f();

        @Nullable
        c g(@NotNull JSONObject jSONObject);

        void reset();
    }

    public f(Context context, int i) {
        a aVar;
        a aVar2 = null;
        context = (i & 1) != 0 ? null : context;
        if (context != null) {
            context.getApplicationContext();
            aVar = new a(new jt.c(new com.aliexpress.android.galaxy.datamodel.imp.a(), new jt.c.InterfaceC0150c[0]));
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar2 = aVar;
        } else {
            com.aliexpress.service.utils.l.c("GalaxyParser", "GalaxyParser: both context and frameworkParserDelegate are null", new Object[0]);
        }
        this.a = aVar2;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.b = emptyList;
        this.c = emptyList;
        this.d = emptyList;
    }

    public final void a(@NotNull s sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451434658")) {
            iSurgeon.surgeon$dispatch("-451434658", new Object[]{this, sVar});
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.d(sVar);
        }
    }

    @NotNull
    public final String b(@NotNull IGalaxyComponent iGalaxyComponent) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002822597")) {
            return (String) iSurgeon.surgeon$dispatch("-2002822597", new Object[]{this, iGalaxyComponent});
        }
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1151589571")) {
            return (String) iSurgeon2.surgeon$dispatch("-1151589571", new Object[]{this, iGalaxyComponent});
        }
        b bVar = this.a;
        return (bVar == null || (strA = bVar.a(iGalaxyComponent)) == null) ? InitSecurityBridge.BLANK_STRING : strA;
    }

    @Nullable
    public final List<AHETemplateItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "169002378") ? (List) iSurgeon.surgeon$dispatch("169002378", new Object[]{this}) : this.e;
    }

    @NotNull
    public final List<jt.b> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1295346032") ? (List) iSurgeon.surgeon$dispatch("1295346032", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<jt.b> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-828656343") ? (List) iSurgeon.surgeon$dispatch("-828656343", new Object[]{this}) : this.d;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "755263976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("755263976", new Object[]{this})).booleanValue();
        }
        b bVar = this.a;
        if (bVar != null) {
            return bVar.b();
        }
        return false;
    }

    @NotNull
    public final List<jt.b> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371966107") ? (List) iSurgeon.surgeon$dispatch("371966107", new Object[]{this}) : this.b;
    }

    @Nullable
    public final IGalaxyComponent h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742145117")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1742145117", new Object[]{this});
        }
        b bVar = this.a;
        if (bVar != null) {
            return bVar.f();
        }
        return null;
    }

    public final void i(@NotNull JSONObject jSONObject) {
        c cVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370938662")) {
            iSurgeon.surgeon$dispatch("-1370938662", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        b bVar = this.a;
        if (bVar == null || (cVarG = bVar.g(jSONObject)) == null) {
            return;
        }
        this.b = cVarG.d();
        this.c = cVarG.b();
        this.d = cVarG.c();
        this.e = cVarG.a();
    }

    public final void j(@NotNull JSONObject jSONObject) {
        c cVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348448745")) {
            iSurgeon.surgeon$dispatch("-1348448745", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        b bVar = this.a;
        if (bVar == null || (cVarC = bVar.c(jSONObject)) == null) {
            return;
        }
        this.b = cVarC.d();
        this.c = cVarC.b();
        this.d = cVarC.c();
        this.e = cVarC.a();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238444838")) {
            iSurgeon.surgeon$dispatch("238444838", new Object[]{this});
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.reset();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051023875")) {
            iSurgeon.surgeon$dispatch("-1051023875", new Object[]{this});
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.e();
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<jt.b> a;

        @NotNull
        public final List<jt.b> b;

        @NotNull
        public final List<jt.b> c;

        @Nullable
        public final List<AHETemplateItem> d;

        /* JADX WARN: Illegal instructions before constructor call */
        public c() {
            EmptyList emptyList = EmptyList.INSTANCE;
            this(emptyList, emptyList, emptyList, null);
        }

        @Nullable
        public final List<AHETemplateItem> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1744898058") ? (List) iSurgeon.surgeon$dispatch("-1744898058", new Object[]{this}) : this.d;
        }

        @NotNull
        public final List<jt.b> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1532352644") ? (List) iSurgeon.surgeon$dispatch("1532352644", new Object[]{this}) : this.b;
        }

        @NotNull
        public final List<jt.b> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-698568899") ? (List) iSurgeon.surgeon$dispatch("-698568899", new Object[]{this}) : this.c;
        }

        @NotNull
        public final List<jt.b> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "502053551") ? (List) iSurgeon.surgeon$dispatch("502053551", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-973271630")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-973271630", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && kotlin.jvm.internal.i.a(this.d, cVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-839998103")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-839998103", new Object[]{this})).intValue();
            }
            int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
            List<AHETemplateItem> list = this.d;
            return iB + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1005026747")) {
                return (String) iSurgeon.surgeon$dispatch("1005026747", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ParseResult(headerList=");
            sb.append(this.a);
            sb.append(", bodyList=");
            sb.append(this.b);
            sb.append(", footerList=");
            sb.append(this.c);
            sb.append(", aheTemplateList=");
            return d20.c.a(sb, this.d, ')');
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull List<? extends jt.b> list, @NotNull List<? extends jt.b> list2, @NotNull List<? extends jt.b> list3, @Nullable List<? extends AHETemplateItem> list4) {
            kotlin.jvm.internal.i.f(list, "headerList");
            kotlin.jvm.internal.i.f(list2, "bodyList");
            kotlin.jvm.internal.i.f(list3, "footerList");
            this.a = list;
            this.b = list2;
            this.c = list3;
            this.d = list4;
        }
    }
}
