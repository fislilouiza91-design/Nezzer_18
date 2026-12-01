package ra0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qe.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: ra0.a$a, reason: collision with other inner class name */
    public static final class C0193a implements e<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public View a;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1720131223")) {
                iSurgeon.surgeon$dispatch("1720131223", new Object[]{this});
            }
        }

        public final void c(Object obj) {
            l lVar;
            Drawable drawable = (Drawable) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-778070902")) {
                iSurgeon.surgeon$dispatch("-778070902", new Object[]{this, drawable});
                return;
            }
            try {
                View view = this.a;
                if (view != null) {
                    view.setBackgroundDrawable(drawable);
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1947023514")) {
                iSurgeon.surgeon$dispatch("1947023514", new Object[]{this});
            } else {
                this.a = null;
            }
        }

        @Nullable
        public final Context getContext() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1010485325")) {
                return (Context) iSurgeon.surgeon$dispatch("-1010485325", new Object[]{this});
            }
            View view = this.a;
            if (view != null) {
                return view.getContext();
            }
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull View view, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "914045741")) {
                iSurgeon.surgeon$dispatch("914045741", new Object[]{this, str, view});
                return;
            }
            RequestParams requestParamsO0 = RequestParams.p().w0(PainterScaleType.CENTER_CROP).S0(view.getWidth()).P(view.getHeight()).O0(str);
            i.e(requestParamsO0, "RequestParams.get()\n    …                .url(url)");
            te.g gVarH = te.g.h(view.getContext());
            C0193a c0193a = new C0193a();
            c0193a.a = view;
            gVarH.q(c0193a, requestParamsO0);
        }
    }
}
