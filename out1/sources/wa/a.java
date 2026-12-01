package wa;

import android.text.TextUtils;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.Nullable;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: wa.a$a, reason: collision with other inner class name */
    public static final class C0220a implements h<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RemoteImageView f16763a;

        public C0220a(RemoteImageView remoteImageView) {
            this.f16763a = remoteImageView;
        }

        @Override // we.h
        public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1765346245")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1765346245", new Object[]{this, imageView, obj})).booleanValue();
            }
            this.f16763a.setVisibility(0);
            return false;
        }

        @Override // we.h
        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2084666715")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2084666715", new Object[]{this, imageView})).booleanValue();
            }
            this.f16763a.setVisibility(8);
            return false;
        }
    }

    public final void a(int i10, @Nullable RemoteImageView remoteImageView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940242671")) {
            iSurgeon.surgeon$dispatch("1940242671", new Object[]{this, str, remoteImageView, Integer.valueOf(i10)});
            return;
        }
        if (remoteImageView != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                b(i10, remoteImageView, str);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
    }

    public final void b(int i10, RemoteImageView remoteImageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627170409")) {
            iSurgeon.surgeon$dispatch("627170409", new Object[]{this, str, Integer.valueOf(i10), remoteImageView});
        } else {
            te.g.n().q(remoteImageView, RequestParams.p().O0(str).w0(PainterScaleType.FIT_XY).t0(new C0220a(remoteImageView)).S0(com.aliexpress.service.utils.a.i(com.aidc.immortal.a.f6247a)).P(i10));
        }
    }
}
