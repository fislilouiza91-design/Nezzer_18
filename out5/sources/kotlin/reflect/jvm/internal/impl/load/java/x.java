package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements kv1.a {
    public final y a;

    public x(y yVar) {
        this.a = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        ListBuilder listBuilderA = kotlin.collections.q.a();
        y yVar = this.a;
        listBuilderA.add(yVar.a.getDescription());
        ReportLevel reportLevel = yVar.b;
        if (reportLevel != null) {
            listBuilderA.add("under-migration:" + reportLevel.getDescription());
        }
        for (Map.Entry<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> entry : yVar.c.entrySet()) {
            listBuilderA.add("@" + entry.getKey() + ':' + entry.getValue().getDescription());
        }
        return (String[]) listBuilderA.build().toArray(new String[0]);
    }
}
