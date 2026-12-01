package c8;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.aliexpress.android.search.activate.nav.activate.ActivateNativeViewHolder;
import com.alibaba.aliexpress.android.search.activate.nav.activate.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends st.a<i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f4685a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2130299960") ? (String) iSurgeon.surgeon$dispatch("-2130299960", new Object[]{this}) : AHEJSConstants.MODULE_NATIVE;
        }
    }

    @NotNull
    public final ANCHolder<i> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965186510")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-965186510", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560609, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return new ActivateNativeViewHolder(viewB, (FragmentActivity) context);
    }
}
