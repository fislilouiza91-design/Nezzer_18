package android.taobao.windvane.extra.uc.preRender;

import android.content.Context;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.webview.g;
import android.text.TextUtils;
import android.util.AttributeSet;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PreRenderWebView extends WVUCWebView implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f406d;
    public boolean isPreRender;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "724878876")) {
                iSurgeon.surgeon$dispatch("724878876", new Object[]{this});
                return;
            }
            PreRenderWebView preRenderWebView = PreRenderWebView.this;
            if (preRenderWebView.getUCExtension() != null) {
                preRenderWebView.getUCExtension().setIsPreRender(false);
            }
        }
    }

    public PreRenderWebView(Context context) {
        super(context);
        this.isPreRender = false;
        this.f404b = false;
        this.f405c = 0L;
        this.f406d = null;
    }

    private String getAttachData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769156395")) {
            return (String) iSurgeon.surgeon$dispatch("1769156395", new Object[]{this});
        }
        return TextUtils.isEmpty(this.f406d) ? "{}" : a0.b(new StringBuilder("{ \"url\": \""), this.f406d, "\" }");
    }

    @Override // android.taobao.windvane.webview.g
    public long getExpireTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1019781100") ? ((Long) iSurgeon.surgeon$dispatch("1019781100", new Object[]{this})).longValue() : this.f405c;
    }

    @Override // android.taobao.windvane.webview.g
    public boolean isPreRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1782899057") ? ((Boolean) iSurgeon.surgeon$dispatch("-1782899057", new Object[]{this})).booleanValue() : this.isPreRender;
    }

    @Override // android.taobao.windvane.webview.g
    public boolean isPreRenderSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-680751904") ? ((Boolean) iSurgeon.surgeon$dispatch("-680751904", new Object[]{this})).booleanValue() : this.f404b;
    }

    @Override // android.taobao.windvane.extra.uc.WVUCWebView
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965057150")) {
            iSurgeon.surgeon$dispatch("-1965057150", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.isPreRender) {
            fireEvent("WV.Event.Preload.Attach", getAttachData());
            if (getUCExtension() != null) {
                post(new a());
            }
            try {
                IProcedure procedure = ProcedureManagerProxy.PROXY.getProcedure(this);
                procedure.addProperty("H5_PreRender", Boolean.TRUE);
                procedure.addProperty("H5_URL", getUrl());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.isPreRender = false;
        }
    }

    @Override // android.taobao.windvane.webview.g
    public void preRenderInit(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-556968997")) {
            iSurgeon.surgeon$dispatch("-556968997", new Object[]{this, str});
        }
    }

    @Override // android.taobao.windvane.webview.g
    public void setExpireTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608320984")) {
            iSurgeon.surgeon$dispatch("608320984", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f405c = j10;
        }
    }

    @Override // android.taobao.windvane.webview.g
    public void setPreRenderSuccess(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113911738")) {
            iSurgeon.surgeon$dispatch("-2113911738", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f404b = z10;
        }
    }

    public void setRealUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166201419")) {
            iSurgeon.surgeon$dispatch("1166201419", new Object[]{this, str});
        } else {
            this.f406d = str;
        }
    }

    public PreRenderWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isPreRender = false;
        this.f404b = false;
        this.f405c = 0L;
        this.f406d = null;
    }

    public PreRenderWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isPreRender = false;
        this.f404b = false;
        this.f405c = 0L;
        this.f406d = null;
    }

    public PreRenderWebView(WVUCWebView.Builder builder) {
        super(builder);
        this.isPreRender = false;
        this.f404b = false;
        this.f405c = 0L;
        this.f406d = null;
    }
}
