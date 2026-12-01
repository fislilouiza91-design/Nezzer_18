package r9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCategoryTrackMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryTrackMonitor.kt\ncom/alibaba/aliexpress/android/search/core/monitor/category/CategoryTrackMonitor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,131:1\n215#2,2:132\n215#2,2:134\n*S KotlinDebug\n*F\n+ 1 CategoryTrackMonitor.kt\ncom/alibaba/aliexpress/android/search/core/monitor/category/CategoryTrackMonitor\n*L\n37#1:132,2\n68#1:134,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f15631a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static String f15632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f15633c;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722631769")) {
            iSurgeon.surgeon$dispatch("722631769", new Object[]{f15631a, null});
            return;
        }
        try {
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void b(@Nullable ec.l lVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844602036")) {
            iSurgeon.surgeon$dispatch("1844602036", new Object[]{this, lVar});
            return;
        }
        if (lVar != null && ((str = f15632b) == null || str.length() == 0)) {
            f15632b = lVar.f13161n;
        }
        System.currentTimeMillis();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792004397")) {
            iSurgeon.surgeon$dispatch("-792004397", new Object[]{this});
        } else {
            if (f15633c > 0) {
                return;
            }
            f15633c = System.currentTimeMillis();
        }
    }
}
