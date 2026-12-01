package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVPTRUCWebView extends WVUCWebView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f313e;

    public WVPTRUCWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f310b = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.f311c = c1.c.a(50.0f);
        this.f312d = false;
        this.f313e = false;
    }

    @Override // android.taobao.windvane.extra.uc.WVUCWebView
    public void OnScrollChanged(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250405177")) {
            iSurgeon.surgeon$dispatch("1250405177", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.OnScrollChanged(i10, i11, i12, i13);
        int i14 = this.f310b + i11;
        if (i14 <= getContentHeight() - this.f311c) {
            this.f313e = false;
            this.f312d = false;
            return;
        }
        if (i11 < i13) {
            this.f313e = true;
        }
        if (!this.f312d) {
            c1.n.g();
            this.f312d = true;
        } else if (this.f313e && i14 == getContentHeight()) {
            c1.n.g();
        }
    }

    public void setAttachBottomListener(android.taobao.windvane.webview.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070300903")) {
            iSurgeon.surgeon$dispatch("1070300903", new Object[]{this, fVar});
        }
    }

    public void setBottomLevelDP(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727663427")) {
            iSurgeon.surgeon$dispatch("-1727663427", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public WVPTRUCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f310b = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.f311c = c1.c.a(50.0f);
        this.f312d = false;
        this.f313e = false;
    }

    public WVPTRUCWebView(Context context) {
        super(context);
        this.f310b = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.f311c = c1.c.a(50.0f);
        this.f312d = false;
        this.f313e = false;
    }

    public WVPTRUCWebView(Context context, boolean z10) {
        super(context, z10);
        this.f310b = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.f311c = c1.c.a(50.0f);
        this.f312d = false;
        this.f313e = false;
    }
}
