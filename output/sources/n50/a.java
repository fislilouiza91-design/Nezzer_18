package n50;

import android.content.Context;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f62750a = new a();

    public final void a(@NotNull Context context, @NotNull AEIconFontView view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531691009")) {
            iSurgeon.surgeon$dispatch("-1531691009", new Object[]{this, context, view});
        } else {
            i.f(view, "view");
            view.setText(com.aliexpress.service.utils.a.p(context) ? context.getString(2131888391) : context.getString(2131888393));
        }
    }
}
