package pp;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.utils.TaskUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements ir.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void e(m mVar, MutableContextWrapper mutableContextWrapper, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778200015")) {
            iSurgeon.surgeon$dispatch("-778200015", new Object[]{mVar, mutableContextWrapper, uri});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(uri, "$uri");
        mVar.f().c(mutableContextWrapper, uri);
    }

    @Override // ir.f
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360656588")) {
            iSurgeon.surgeon$dispatch("360656588", new Object[]{this});
        } else {
            f().a();
        }
    }

    @Override // ir.f
    @NotNull
    public final as.g b(@NotNull Context context, @Nullable String str, @NotNull PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38379829")) {
            return (as.g) iSurgeon.surgeon$dispatch("-38379829", new Object[]{this, context, str, null, pageModel});
        }
        kotlin.jvm.internal.i.f(pageModel, "pageModel");
        return f().b(context, str, pageModel);
    }

    @Override // ir.f
    public final void c(@NotNull final MutableContextWrapper mutableContextWrapper, @NotNull final Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446199453")) {
            iSurgeon.surgeon$dispatch("1446199453", new Object[]{this, mutableContextWrapper, uri});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        com.aliexpress.adc.utils.d.A("preCreateAndLoadWebView isMainThread: " + kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper()));
        TaskUtil.m(new Runnable() { // from class: pp.l
            @Override // java.lang.Runnable
            public final void run() {
                m.e(this.a, mutableContextWrapper, uri);
            }
        }, null, "preCreateAndLoadWebView");
    }

    @Override // ir.f
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414459935")) {
            iSurgeon.surgeon$dispatch("1414459935", new Object[]{this});
        } else {
            f().d();
        }
    }

    public final ir.f f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1624585777") ? (ir.f) iSurgeon.surgeon$dispatch("1624585777", new Object[]{this}) : op.e.a;
    }
}
