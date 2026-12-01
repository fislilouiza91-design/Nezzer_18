package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public /* synthetic */ class JavaTypeEnhancementState$Companion$DEFAULT$1 extends FunctionReferenceImpl implements kv1.l<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> {
    public static final JavaTypeEnhancementState$Companion$DEFAULT$1 INSTANCE = new JavaTypeEnhancementState$Companion$DEFAULT$1();

    public JavaTypeEnhancementState$Companion$DEFAULT$1() {
        super(1, u.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);
    }

    @Override // kv1.l
    public final ReportLevel invoke(kotlin.reflect.jvm.internal.impl.name.c p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        kotlin.reflect.jvm.internal.impl.name.c cVar = u.a;
        c0.a.getClass();
        d0 configuredReportLevels = c0.a.b;
        kotlin.d dVar = new kotlin.d(1, 7, 20);
        kotlin.jvm.internal.i.f(configuredReportLevels, "configuredReportLevels");
        ReportLevel reportLevel = (ReportLevel) configuredReportLevels.c.invoke(p0);
        if (reportLevel != null) {
            return reportLevel;
        }
        v vVar = (v) u.c.c.invoke(p0);
        if (vVar == null) {
            return ReportLevel.IGNORE;
        }
        kotlin.d dVar2 = vVar.b;
        return (dVar2 == null || dVar2.d - dVar.d > 0) ? vVar.a : vVar.c;
    }
}
