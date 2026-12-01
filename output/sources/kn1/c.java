package kn1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Context f57882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final d f57884d;

    public c(ArrayList arrayList, @NonNull Context context, int i12, @NonNull d dVar) {
        this.f57881a = arrayList;
        this.f57882b = context;
        this.f57883c = i12;
        this.f57884d = dVar;
    }

    @NonNull
    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25288380") ? (Context) iSurgeon.surgeon$dispatch("-25288380", new Object[]{this}) : this.f57882b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76914660")) {
            iSurgeon.surgeon$dispatch("76914660", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1584028");
        Context context = this.f57882b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1584028", new Object[]{this, dVar, context});
            return;
        }
        ArrayList arrayList = this.f57881a;
        int size = arrayList.size();
        int i12 = this.f57883c;
        if (i12 < size) {
            ((a) arrayList.get(i12)).a(new c(arrayList, context, 1 + i12, dVar));
        } else {
            StringBuilder sbA = q.a(i12, "index ", ", over size ");
            sbA.append(arrayList.size());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
    }

    @NonNull
    public final d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1970536479") ? (d) iSurgeon.surgeon$dispatch("-1970536479", new Object[]{this}) : this.f57884d;
    }
}
