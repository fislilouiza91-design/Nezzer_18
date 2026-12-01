package com.aliexpress.adc.webview.impl.page;

import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.utils.v;
import jq.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public c a;

    @Nullable
    public PageModel b;

    @Nullable
    public AdcPageFragment c;
    public long d;

    @Nullable
    public nr.a e;

    public final void a(g gVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045506334")) {
            iSurgeon.surgeon$dispatch("-2045506334", new Object[]{this, gVar, str});
            return;
        }
        long jLongValue = v.a().longValue() - this.d;
        Long lA = v.a();
        i.e(lA, "uptimeMillis()");
        this.d = lA.longValue();
        gVar.addPerformance(str, String.valueOf(jLongValue), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b9, code lost:
    
        if ((com.alibaba.surgeon.instrument.InstrumentAPI.support(r3, "1919034422") ? ((java.lang.Boolean) r3.surgeon$dispatch("1919034422", new java.lang.Object[]{r10})).booleanValue() : !com.aliexpress.adc.config.AdcConfigManager.a.e("enable_use_system_webview", true)) != false) goto L42;
     */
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final as.c b() {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.adc.webview.impl.page.a.b():as.c");
    }

    @NotNull
    public final a c(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619405832")) {
            return (a) iSurgeon.surgeon$dispatch("-619405832", new Object[]{this, cVar});
        }
        this.a = cVar;
        return this;
    }

    @NotNull
    public final a d(@NotNull AdcPageFragment adcPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803580019")) {
            return (a) iSurgeon.surgeon$dispatch("1803580019", new Object[]{this, adcPageFragment});
        }
        this.c = adcPageFragment;
        return this;
    }

    @NotNull
    public final a e(@NotNull PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633746436")) {
            return (a) iSurgeon.surgeon$dispatch("-1633746436", new Object[]{this, pageModel});
        }
        this.b = pageModel;
        return this;
    }

    @NotNull
    public final a f(@NotNull nr.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136518704")) {
            return (a) iSurgeon.surgeon$dispatch("-1136518704", new Object[]{this, aVar});
        }
        i.f(aVar, "holder");
        this.e = aVar;
        return this;
    }
}
