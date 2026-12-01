package px0;

import android.app.Application;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.Display;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.qrcode.camera.open.CameraFacing;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f66025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Point f66026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f66027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Point f66028d;

    public a(Application application) {
        this.f66025a = application;
    }

    public final Point a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1435511810") ? (Point) iSurgeon.surgeon$dispatch("1435511810", new Object[]{this}) : this.f66027c;
    }

    public final Point b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1492299319") ? (Point) iSurgeon.surgeon$dispatch("-1492299319", new Object[]{this}) : this.f66026b;
    }

    public final boolean c(Camera camera) {
        Camera.Parameters parameters;
        String flashMode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308293862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("308293862", new Object[]{this, camera})).booleanValue();
        }
        return (camera == null || (parameters = camera.getParameters()) == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public final void d(Camera camera) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637104146")) {
            iSurgeon.surgeon$dispatch("1637104146", new Object[]{this, camera});
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        Application application = this.f66025a;
        Display defaultDisplay = ((WindowManager) application.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
        Point point = new Point();
        this.f66026b = point;
        defaultDisplay.getSize(point);
        Objects.toString(this.f66026b);
        IHomeService iHomeService = (IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (iHomeService != null && iHomeService.isFoldDevice()) {
            this.f66026b.x = com.aliexpress.service.utils.a.i(application);
        }
        this.f66027c = b.c(parameters, this.f66026b);
        this.f66028d = b.a(parameters, this.f66026b);
        Objects.toString(this.f66027c);
    }

    public final void e(qx0.a aVar, boolean z12) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340619633")) {
            iSurgeon.surgeon$dispatch("-1340619633", new Object[]{this, aVar, Boolean.valueOf(z12)});
            return;
        }
        Camera.Parameters parameters = aVar.a().getParameters();
        if (parameters == null) {
            return;
        }
        parameters.flatten();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "557865217")) {
            iSurgeon2.surgeon$dispatch("557865217", new Object[]{this, aVar});
        } else {
            int rotation = ((WindowManager) this.f66025a.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getRotation();
            if (rotation != 0) {
                if (rotation == 1) {
                    i12 = 90;
                } else if (rotation == 2) {
                    i12 = 180;
                } else if (rotation == 3) {
                    i12 = 270;
                }
            }
            aVar.c();
            aVar.a().setDisplayOrientation(aVar.b() == CameraFacing.FRONT ? (360 - ((aVar.c() + i12) % 360)) % 360 : ((aVar.c() - i12) + 360) % 360);
        }
        Point point = this.f66028d;
        parameters.setPictureSize(point.x, point.y);
        Point point2 = this.f66027c;
        parameters.setPreviewSize(point2.x, point2.y);
        parameters.setFocusMode("continuous-picture");
        parameters.flatten();
        aVar.a().setParameters(parameters);
        Camera.Size previewSize = aVar.a().getParameters().getPreviewSize();
        if (previewSize != null) {
            Point point3 = this.f66027c;
            int i13 = point3.x;
            int i14 = previewSize.width;
            if (i13 == i14 && point3.y == previewSize.height) {
                return;
            }
            int i15 = previewSize.height;
            point3.x = i14;
            point3.y = i15;
        }
    }

    public final void f(boolean z12, Camera camera) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850097199")) {
            iSurgeon.surgeon$dispatch("-1850097199", new Object[]{this, camera, Boolean.valueOf(z12)});
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1968260544")) {
            iSurgeon2.surgeon$dispatch("1968260544", new Object[]{this, parameters, Boolean.valueOf(z12)});
        } else {
            b.g(parameters, z12);
        }
        camera.setParameters(parameters);
    }
}
