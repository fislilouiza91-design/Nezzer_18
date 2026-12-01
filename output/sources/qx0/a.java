package qx0;

import android.hardware.Camera;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.qrcode.camera.open.CameraFacing;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Camera f66914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraFacing f66915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66916d;

    public a(int i12, Camera camera, CameraFacing cameraFacing, int i13) {
        this.f66913a = i12;
        this.f66914b = camera;
        this.f66915c = cameraFacing;
        this.f66916d = i13;
    }

    public final Camera a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974868807") ? (Camera) iSurgeon.surgeon$dispatch("1974868807", new Object[]{this}) : this.f66914b;
    }

    public final CameraFacing b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1069869769") ? (CameraFacing) iSurgeon.surgeon$dispatch("-1069869769", new Object[]{this}) : this.f66915c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1533755846") ? ((Integer) iSurgeon.surgeon$dispatch("1533755846", new Object[]{this})).intValue() : this.f66916d;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106028545")) {
            return (String) iSurgeon.surgeon$dispatch("-106028545", new Object[]{this});
        }
        return "Camera #" + this.f66913a + " : " + this.f66915c + ',' + this.f66916d;
    }
}
