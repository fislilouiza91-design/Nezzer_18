package rw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.l;
import nt.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean c;

    @Nullable
    public Context d;

    @NotNull
    public final String a = "homepage";

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public String e = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public volatile List<? extends IAncItemModel> f = EmptyList.INSTANCE;

    public static void a(final d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1396656450")) {
            iSurgeon.surgeon$dispatch("1396656450", new Object[]{dVar});
            return;
        }
        i.f(dVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1780393538")) {
            iSurgeon2.surgeon$dispatch("-1780393538", new Object[]{dVar});
            return;
        }
        final Context context = dVar.d;
        if (context == null) {
            return;
        }
        final String str = dVar.e;
        final List<? extends IAncItemModel> list = dVar.f;
        new Thread(new Runnable() { // from class: rw.c
            @Override // java.lang.Runnable
            public final void run() {
                d.b(this.a, str, context, list);
            }
        }).start();
    }

    public static void b(d dVar, String str, Context context, List list) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858401427")) {
            iSurgeon.surgeon$dispatch("-1858401427", new Object[]{dVar, str, context, list});
            return;
        }
        i.f(dVar, "this$0");
        i.f(str, "$traceId");
        i.f(context, "$context");
        i.f(list, "$floorList");
        try {
            e eVar = e.a;
            if (eVar.f()) {
                String str2 = "[Snapshot-Home] executeSave start traceId=" + str + " floors=" + list.size();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[Snapshot-Home] executeSave start traceId=" + str + " floors=" + list.size());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str2);
                }
            }
            g.j.b();
            dVar.d().i(1);
            dVar.d().j(str);
            boolean zH = dVar.d().h(context, str, list);
            if (eVar.f()) {
                String str3 = "[Snapshot-Home] executeSave done saved=" + zH;
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[Snapshot-Home] executeSave done saved=" + zH);
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(str3);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null || !e.a.f()) {
            return;
        }
        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[Snapshot-Home] executeSave error: "), new StringBuilder("HomeFlowLog_New: ")));
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750987712")) {
            iSurgeon.surgeon$dispatch("1750987712", new Object[]{this});
            return;
        }
        this.b.removeCallbacksAndMessages(null);
        this.c = false;
        this.d = null;
    }

    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1791971230") ? (g) iSurgeon.surgeon$dispatch("1791971230", new Object[]{this}) : AncSnapshotManager.a.a(this.a);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110406111")) {
            iSurgeon.surgeon$dispatch("-2110406111", new Object[]{this});
            return;
        }
        this.b.removeCallbacksAndMessages(null);
        this.c = false;
        e eVar = e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Snapshot-Home] saver reset");
            if (eVar.g()) {
                eVar.a().add("[Snapshot-Home] saver reset");
            }
        }
    }

    public final void f(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427127491")) {
            iSurgeon.surgeon$dispatch("-427127491", new Object[]{this, context, str, list});
            return;
        }
        i.f(str, "traceId");
        i.f(list, "floorList");
        this.d = context;
        this.e = str;
        this.f = list;
        if (this.c) {
            return;
        }
        this.c = true;
        e eVar = e.a;
        if (eVar.f()) {
            StringBuilder sbA = androidx.appcompat.view.a.a("[Snapshot-Home] scheduleSave traceId=", str, " floors=");
            sbA.append(list.size());
            String string = sbA.toString();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[Snapshot-Home] scheduleSave traceId=", str, " floors=");
            sbA2.append(list.size());
            sb.append(sbA2.toString());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        this.b.postDelayed(new a5.c(this, 5), 5000L);
    }

    public final void g(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267808416")) {
            iSurgeon.surgeon$dispatch("-1267808416", new Object[]{this, arrayList});
            return;
        }
        this.f = arrayList;
        e eVar = e.a;
        if (eVar.f()) {
            String str = "[Snapshot-Home] updateFloorList size=" + arrayList.size();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Snapshot-Home] updateFloorList size=" + arrayList.size());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }
}
