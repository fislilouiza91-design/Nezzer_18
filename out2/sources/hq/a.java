package hq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.h;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.aeflash.health.t;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.framework.base.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final h c;

    @NotNull
    public final CopyOnWriteArrayList<a> d;

    @NotNull
    public final CopyOnWriteArrayList<a> e;
    public int f;

    public a(@Nullable String str, @NotNull String str2, @NotNull h hVar, @NotNull CopyOnWriteArrayList copyOnWriteArrayList, @NotNull CopyOnWriteArrayList copyOnWriteArrayList2) {
        i.f(str2, "source");
        i.f(hVar, "resourceCache");
        i.f(copyOnWriteArrayList, "errorTaskList");
        i.f(copyOnWriteArrayList2, "pendingTaskList");
        this.a = str;
        this.b = str2;
        this.c = hVar;
        this.d = copyOnWriteArrayList;
        this.e = copyOnWriteArrayList2;
    }

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494097809")) {
            iSurgeon.surgeon$dispatch("-1494097809", new Object[]{aVar});
        } else {
            i.f(aVar, "this$0");
            aVar.e();
        }
    }

    public final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1522658697") ? ((Boolean) iSurgeon.surgeon$dispatch("1522658697", new Object[]{this, str})).booleanValue() : fq.d.b(str);
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178675429")) {
            iSurgeon.surgeon$dispatch("1178675429", new Object[]{this, str});
        } else {
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.c.h(str);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259508055")) {
            iSurgeon.surgeon$dispatch("-259508055", new Object[]{this});
            return;
        }
        int i = this.f;
        if (i > 1) {
            return;
        }
        this.f = i + 1;
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList.contains(this)) {
            return;
        }
        copyOnWriteArrayList.add(this);
    }

    public abstract void e();

    public final boolean f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100870015")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("100870015", new Object[]{this, str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.c.c(str);
    }

    @Nullable
    public final byte[] g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619834655")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-619834655", new Object[]{this, str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.c.a(str);
    }

    public final void h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387644691")) {
            iSurgeon.surgeon$dispatch("-387644691", new Object[]{this, str, str2});
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(str2, "content");
        byte[] bytes = str2.getBytes(kotlin.text.d.b);
        i.e(bytes, "this as java.lang.String).getBytes(charset)");
        this.c.g(str, bytes);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948573127")) {
            iSurgeon.surgeon$dispatch("-1948573127", new Object[]{this});
            return;
        }
        String str = this.a;
        if (str == null || !f(str)) {
            if (i.a(this.b, "adc-runtime") || g.g().j()) {
                TaskUtil.a.i(new t(this, 3), "uprDownload");
                return;
            }
            StringBuilder sb = new StringBuilder("add pending download task, current size = ");
            CopyOnWriteArrayList<a> copyOnWriteArrayList = this.e;
            sb.append(copyOnWriteArrayList.size());
            com.aliexpress.adc.utils.d.w(sb.toString());
            copyOnWriteArrayList.add(this);
        }
    }
}
