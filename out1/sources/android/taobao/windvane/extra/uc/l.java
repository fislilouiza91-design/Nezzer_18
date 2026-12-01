package android.taobao.windvane.extra.uc;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.IRunningCoreInfo;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends U4Engine.InitializerClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f390c;

    public l(long j10) {
        this.f390c = j10;
    }

    public final void onDexReady(ClassLoader classLoader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561052165")) {
            iSurgeon.surgeon$dispatch("1561052165", new Object[]{this, classLoader});
        } else {
            Objects.toString(classLoader);
            c1.n.a();
        }
    }

    public final void onDownloadFinish(String str, File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041942089")) {
            iSurgeon.surgeon$dispatch("-2041942089", new Object[]{this, str, file});
        } else {
            file.getAbsolutePath();
            c1.n.a();
        }
    }

    public final void onDownloadProgress(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741350553")) {
            iSurgeon.surgeon$dispatch("-1741350553", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final boolean onDownloadStart(String str, U4Engine.IDownloadHandle iDownloadHandle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125430620")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-125430620", new Object[]{this, str, iDownloadHandle})).booleanValue();
        }
        c1.n.a();
        return true;
    }

    public final void onExtractFinish(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889041892")) {
            iSurgeon.surgeon$dispatch("-889041892", new Object[]{this, file});
            return;
        }
        file.getAbsolutePath();
        c1.n.a();
        o.b().e(file);
    }

    public final boolean onExtractStart(File file, File file2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1750993726")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1750993726", new Object[]{this, file, file2})).booleanValue();
        }
        file2.getAbsolutePath();
        c1.n.a();
        c1.n.a();
        return true;
    }

    public final void onFailed(IRunningCoreInfo iRunningCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141118658")) {
            iSurgeon.surgeon$dispatch("-2141118658", new Object[]{this, iRunningCoreInfo});
            return;
        }
        Objects.toString(iRunningCoreInfo);
        c1.n.g();
        WVUCWebView.onUCMCoreInitFailed(iRunningCoreInfo.failedInfo() != null ? iRunningCoreInfo.failedInfo().exception() : null, iRunningCoreInfo);
    }

    public final void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879597745")) {
            iSurgeon.surgeon$dispatch("1879597745", new Object[]{this, iRunningCoreInfo});
        } else {
            c1.n.a();
            o.b().f();
        }
    }

    public final void onNativeReady(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049833668")) {
            iSurgeon.surgeon$dispatch("1049833668", new Object[]{this, file});
        } else {
            file.getAbsolutePath();
            c1.n.a();
        }
    }

    public final void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848932992")) {
            iSurgeon.surgeon$dispatch("-1848932992", new Object[]{this, iRunningCoreInfo});
            return;
        }
        Objects.toString(iRunningCoreInfo);
        System.currentTimeMillis();
        c1.n.a();
        n.a();
        j.a();
        Application application = y.a.f16949n;
        if (application != null) {
            WVUCWebView.onUCMCoreSwitched(application, this.f390c, iRunningCoreInfo);
        }
    }
}
