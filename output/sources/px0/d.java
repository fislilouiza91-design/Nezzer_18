package px0;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements Camera.PreviewCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f66038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f66039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Camera.PreviewCallback f66041d;

    public d(a aVar) {
        this.f66038a = aVar;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145626014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1145626014", new Object[]{this})).booleanValue();
        }
        return this.f66041d != null;
    }

    public final void b(int i12, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177611400")) {
            iSurgeon.surgeon$dispatch("177611400", new Object[]{this, handler, Integer.valueOf(i12)});
        } else {
            this.f66039b = handler;
            this.f66040c = i12;
        }
    }

    public final void c(Camera.PreviewCallback previewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445502794")) {
            iSurgeon.surgeon$dispatch("-445502794", new Object[]{this, previewCallback});
        } else {
            this.f66041d = previewCallback;
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752876769")) {
            iSurgeon.surgeon$dispatch("-1752876769", new Object[]{this, bArr, camera});
            return;
        }
        Camera.PreviewCallback previewCallback = this.f66041d;
        if (previewCallback != null) {
            previewCallback.onPreviewFrame(bArr, camera);
        }
        Point pointA = this.f66038a.a();
        Handler handler = this.f66039b;
        if (pointA == null || handler == null) {
            return;
        }
        handler.obtainMessage(this.f66040c, pointA.x, pointA.y, bArr).sendToTarget();
        this.f66039b = null;
    }
}
