package eg1;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.PhotoFrom;
import com.google.android.gms.internal.fido.k0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public final Handler a;
    public final IrpParamModel b;
    public Uri c;
    public Bitmap d;
    public final Application f;
    public volatile boolean g;
    public final xf1.c j;
    public k k;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public int h = 0;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public boolean o = false;
    public final jg1.a i = xf1.b.a.a();

    public e(Application application, IrpParamModel irpParamModel, Handler handler) {
        this.f = application;
        this.b = irpParamModel;
        this.a = handler;
        br0.a aVar = xf1.b.b;
        this.j = aVar == null ? null : aVar.a();
    }

    public final void a() {
        k0.a("init-failed", "init image failed", "from " + this.b.getPhotoFrom().getValue());
    }

    public final int b() {
        int i = this.m;
        return i != -1 ? i : this.d.getHeight();
    }

    public final int c() {
        int i = this.l;
        return i != -1 ? i : this.d.getWidth();
    }

    public final boolean d() {
        if (this.o) {
            return true;
        }
        IrpParamModel irpParamModel = this.b;
        return irpParamModel.getPhotoFrom() == PhotoFrom.Values.TAKE || irpParamModel.getPhotoFrom() == PhotoFrom.Values.INTELLI_PLT || irpParamModel.getPhotoFrom() == PhotoFrom.Values.INTELLI_SYS || irpParamModel.getPhotoFrom() == PhotoFrom.Values.CAPTURE_DETECT || irpParamModel.getPhotoFrom() == PhotoFrom.Values.SCAN;
    }
}
