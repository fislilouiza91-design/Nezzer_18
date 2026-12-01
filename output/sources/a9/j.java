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
    public static final j f313a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentLinkedQueue<k> f314b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static h f316d;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794764239")) {
            iSurgeon.surgeon$dispatch("794764239", new Object[0]);
            return;
        }
        f315c = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "299089222")) {
            iSurgeon2.surgeon$dispatch("299089222", new Object[]{f313a});
        } else {
            ab.b.f479a.a(new i(0));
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
            ConcurrentLinkedQueue<k> concurrentLinkedQueue = f314b;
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
        return InstrumentAPI.support(iSurgeon, "-936128552") ? ((Boolean) iSurgeon.surgeon$dispatch("-936128552", new Object[]{this})).booleanValue() : f315c;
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
        kVar.f317a = str;
        kVar.f318b = str2;
        kVar.f319c = str3;
        kVar.f320d = linkedHashMap;
        f314b.add(kVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1259199779")) {
            iSurgeon2.surgeon$dispatch("1259199779", new Object[]{this});
        } else if (f316d == null) {
            h hVar = new h();
            f316d = hVar;
            ab.b.f479a.b(2000L, hVar);
        }
    }
}
