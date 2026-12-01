package qx0;

import android.hardware.Camera;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.qrcode.camera.open.CameraFacing;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static a a(boolean z12) {
        Camera.CameraInfo cameraInfo;
        Camera cameraOpen;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77640125")) {
            return (a) iSurgeon.surgeon$dispatch("-77640125", new Object[]{-1, Boolean.valueOf(z12)});
        }
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras != 0) {
            int i12 = 0;
            while (true) {
                if (i12 >= numberOfCameras) {
                    cameraInfo = null;
                    break;
                }
                cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i12, cameraInfo);
                if (CameraFacing.values()[cameraInfo.facing] == (z12 ? CameraFacing.FRONT : CameraFacing.BACK)) {
                    break;
                }
                i12++;
            }
            if (i12 < numberOfCameras) {
                cameraOpen = Camera.open(i12);
            } else {
                Objects.toString(CameraFacing.BACK);
                cameraOpen = Camera.open(0);
                cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(0, cameraInfo);
            }
            if (cameraOpen != null) {
                return new a(i12, cameraOpen, CameraFacing.values()[cameraInfo.facing], cameraInfo.orientation);
            }
        }
        return null;
    }
}
