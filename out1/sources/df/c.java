package df;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.request.i;
import rf1.g;
import rf1.k;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<T> extends g<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final we.b f12913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h<T> f12914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f12916j;

    public c(ImageView imageView, h<T> hVar, we.b bVar, boolean z10) {
        super(imageView);
        this.f12915i = false;
        this.f12916j = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604537885")) {
            iSurgeon.surgeon$dispatch("1604537885", new Object[]{this, hVar});
        } else {
            this.f12914h = hVar;
        }
        this.f12913g = bVar;
        this.f12916j = z10;
    }

    public final h<T> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1699109421") ? (h) iSurgeon.surgeon$dispatch("-1699109421", new Object[]{this}) : this.f12914h;
    }

    public final void h(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027043821")) {
            iSurgeon.surgeon$dispatch("-1027043821", new Object[]{this, drawable});
        } else {
            super.h(drawable);
        }
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585087963")) {
            iSurgeon.surgeon$dispatch("1585087963", new Object[]{this});
        }
    }

    public final void onStart() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561565811")) {
            iSurgeon.surgeon$dispatch("561565811", new Object[]{this});
            return;
        }
        super.onStart();
        if (this.f12915i && this.f12916j) {
            ImageView imageView = ((k) this).b;
            RequestParams requestParams = (RequestParams) imageView.getTag(2131365787);
            if (requestParams != null) {
                this.f12913g.h(imageView, requestParams);
            }
            this.f12915i = false;
        }
    }

    public final void onStop() {
        com.bumptech.glide.request.d dVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384730221")) {
            iSurgeon.surgeon$dispatch("-384730221", new Object[]{this});
            return;
        }
        super.onStop();
        if (this.f12915i || !this.f12916j || (dVarG = g()) == null || !dVarG.f()) {
            return;
        }
        dVarG.j();
        if (dVarG instanceof i) {
            h(null);
        }
        this.f12915i = true;
    }
}
