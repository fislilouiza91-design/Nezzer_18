package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class JavaTypeEnhancementState {

    @NotNull
    public static final JavaTypeEnhancementState d;

    @NotNull
    public final y a;

    @NotNull
    public final kv1.l<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> b;
    public final boolean c;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = u.a;
        kotlin.d configuredKotlinVersion = kotlin.d.e;
        kotlin.jvm.internal.i.f(configuredKotlinVersion, "configuredKotlinVersion");
        v vVar = u.d;
        kotlin.d dVar = vVar.b;
        ReportLevel globalReportLevel = (dVar == null || dVar.d - configuredKotlinVersion.d > 0) ? vVar.a : vVar.c;
        kotlin.jvm.internal.i.f(globalReportLevel, "globalReportLevel");
        d = new JavaTypeEnhancementState(new y(globalReportLevel, globalReportLevel == ReportLevel.WARN ? null : globalReportLevel), JavaTypeEnhancementState$Companion$DEFAULT$1.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeEnhancementState(@NotNull y yVar, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.c, ? extends ReportLevel> getReportLevelForAnnotation) {
        kotlin.jvm.internal.i.f(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.a = yVar;
        this.b = getReportLevelForAnnotation;
        this.c = yVar.e || getReportLevelForAnnotation.invoke(u.a) == ReportLevel.IGNORE;
    }

    @NotNull
    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.a + ", getReportLevelForAnnotation=" + this.b + ')';
    }
}
