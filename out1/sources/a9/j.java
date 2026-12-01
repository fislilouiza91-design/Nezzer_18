package a9;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f85a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentLinkedQueue<k> f86b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f87c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static h f88d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [a9.i] */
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
    public static void a() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794764239")) {
            iSurgeon.surgeon$dispatch("794764239", new Object[0]);
            return;
        }
        f87c = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "299089222")) {
            iSurgeon2.surgeon$dispatch("299089222", new Object[]{f85a});
        } else {
            ab.b.f103a.a(new Runnable() { // from class: a9.i
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            j.b();
                            break;
                        default:
                            v90.g.a();
                            break;
                    }
                }
            });
        }
    }

    public static void b() {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549501267")) {
            iSurgeon.surgeon$dispatch("-549501267", new Object[0]);
            return;
        }
        while (true) {
            ConcurrentLinkedQueue<k> concurrentLinkedQueue = f86b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            k kVarPoll = concurrentLinkedQueue.poll();
            if (kVarPoll != null && (strB = kVarPoll.b()) != null) {
                int iHashCode = strB.hashCode();
                if (iHashCode != 1538176) {
                    if (iHashCode != 1539137) {
                        if (iHashCode == 47007217 && strB.equals("19999")) {
                            ke.i.u(kVarPoll.a(), kVarPoll.d());
                        }
                    } else if (strB.equals("2201")) {
                        if (TextUtils.isEmpty(kVarPoll.c())) {
                            ke.i.g(kVarPoll.a(), kVarPoll.d());
                        } else {
                            ke.i.f(kVarPoll.c(), kVarPoll.a(), kVarPoll.d());
                        }
                    }
                } else if (strB.equals("2101")) {
                    ke.i.F(kVarPoll.c(), kVarPoll.a(), kVarPoll.d());
                }
            }
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-936128552") ? ((Boolean) iSurgeon.surgeon$dispatch("-936128552", new Object[]{this})).booleanValue() : f87c;
    }

    public final void d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971815919")) {
            iSurgeon.surgeon$dispatch("971815919", new Object[]{this, str, str2, str3, linkedHashMap});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        k kVar = new k();
        kVar.f89a = str;
        kVar.f90b = str2;
        kVar.f91c = str3;
        kVar.f92d = linkedHashMap;
        f86b.add(kVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1259199779")) {
            iSurgeon2.surgeon$dispatch("1259199779", new Object[]{this});
        } else if (f88d == null) {
            h hVar = new h();
            f88d = hVar;
            ab.b.f103a.b(2000L, hVar);
        }
    }
}
