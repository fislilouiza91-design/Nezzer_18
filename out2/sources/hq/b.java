package hq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.h;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends hq.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList g;

    @NotNull
    public final String h;

    @SourceDebugExtension({"SMAP\nComboResourceTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComboResourceTask.kt\ncom/aliexpress/adc/cache/upr/download/task/ComboResourceTask$execute$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1864#2,3:40\n*S KotlinDebug\n*F\n+ 1 ComboResourceTask.kt\ncom/aliexpress/adc/cache/upr/download/task/ComboResourceTask$execute$1$1\n*L\n27#1:40,3\n*E\n"})
    public static final class a implements h.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.adc.utils.h.a
        public final void a(@NotNull List<String> list, @NotNull List<String> list2) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "151058145")) {
                iSurgeon.surgeon$dispatch("151058145", new Object[]{this, list, list2});
                return;
            }
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                String str = (String) obj;
                String str2 = list2.get(i);
                StringBuilder sb = new StringBuilder("[ComboResourceTask]: source = ");
                b bVar = b.this;
                sb.append(bVar.h);
                sb.append("，download success ");
                sb.append(str);
                com.aliexpress.adc.utils.d.w(sb.toString());
                bVar.h(str, str2);
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull ArrayList arrayList, @NotNull CopyOnWriteArrayList copyOnWriteArrayList, @NotNull CopyOnWriteArrayList copyOnWriteArrayList2, @NotNull com.aliexpress.adc.cache.h hVar, @NotNull String str) {
        super(null, str, hVar, copyOnWriteArrayList, copyOnWriteArrayList2);
        i.f(copyOnWriteArrayList, "errorTaskList");
        i.f(copyOnWriteArrayList2, "pendingTaskList");
        i.f(hVar, "resourceCache");
        i.f(str, "source");
        this.g = arrayList;
        this.h = str;
    }

    @Override // hq.a
    public final void e() {
        Object obj;
        ArrayList arrayList = this.g;
        String str = this.h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293783695")) {
            iSurgeon.surgeon$dispatch("293783695", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.w("[ComboResourceTask]: source = " + str + ", start download size = " + arrayList.size());
            obj = Result.constructor-impl(h.b(null, arrayList, str, new a()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            l.c("UPRManager", String.valueOf(th2), new Object[0]);
        }
    }
}
