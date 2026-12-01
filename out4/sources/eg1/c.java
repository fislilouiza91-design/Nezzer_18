package eg1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.JSONObject;
import com.etao.feimagesearch.model.IrpParamModel;
import com.google.android.gms.internal.fido.k0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.measurement.internal.w4;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ e a;

    public class a {
        public final /* synthetic */ wf1.b a;

        public a(wf1.b bVar) {
            this.a = bVar;
        }

        public final void a(Object obj) {
            e eVar = c.this.a;
            eVar.getClass();
            wf1.b bVar = this.a;
            int[] iArr = bVar.a;
            eVar.l = iArr[0];
            eVar.m = iArr[1];
            Handler handler = eVar.a;
            handler.sendMessage(handler.obtainMessage(20003, (JSONObject) obj));
            k kVar = eVar.k;
            int i = bVar.f;
            if (i != 0) {
                kVar.a.put("srt", Double.valueOf(i));
            } else {
                kVar.getClass();
            }
            k kVar2 = eVar.k;
            float f = bVar.g;
            if (f != BitmapDescriptorFactory.HUE_RED) {
                kVar2.a.put("srt2", Double.valueOf(f));
            } else {
                kVar2.getClass();
            }
            k kVar3 = eVar.k;
            float f2 = bVar.h;
            if (f2 != BitmapDescriptorFactory.HUE_RED) {
                kVar3.a.put("srt2_2", Double.valueOf(f2));
            } else {
                kVar3.getClass();
            }
            eg1.a.b("UploadImage");
        }
    }

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.e.compareAndSet(false, true) || this.a.g) {
            return;
        }
        e eVar = this.a;
        eVar.l = -1;
        eVar.m = -1;
        Uri uri = eVar.c;
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            k0.a("imgsource_empty", "imgsource_empty", "picUri = " + this.a.b.getPicUrl());
            Handler handler = this.a.a;
            if (handler != null) {
                handler.sendEmptyMessage(30001);
                return;
            }
            return;
        }
        wf1.b bVar = (wf1.b) wf1.d.a().a.remove(Long.valueOf(this.a.b.getPreloadKey()));
        if (bVar != null && IrpParamModel.sEnableBase64 && bVar.e) {
            this.a.k.a.put("fileSize", Double.valueOf(bVar.d));
            this.a.k.b.put("base64", String.valueOf(true));
            zf1.a aVar = xf1.b.c;
            k kVar = this.a.k;
            aVar.getClass();
            kVar.a(aVar.a);
            wf1.d.e.post(new w4(bVar, new a(bVar), 1));
            return;
        }
        if (!IrpParamModel.sEnableBase64) {
            this.a.k.b.put("base64", String.valueOf(false));
            e eVar2 = this.a;
            String string = eVar2.c.toString();
            if (eVar2.g) {
                return;
            }
            double length = new File(string).length();
            eg1.a.a.put("FileSize", Double.valueOf(length));
            eVar2.k.a.put("fileSize", Double.valueOf(length));
            eVar2.i.b(string, eVar2.a);
            return;
        }
        this.a.k.b.put("base64", String.valueOf(true));
        zf1.a aVar2 = xf1.b.c;
        k kVar2 = this.a.k;
        aVar2.getClass();
        kVar2.a(aVar2.a);
        e eVar3 = this.a;
        Bitmap bitmapCreateBitmap = eVar3.d;
        if (eVar3.g) {
            return;
        }
        int width = bitmapCreateBitmap.getWidth();
        int height = bitmapCreateBitmap.getHeight();
        if (Math.max(width, height) > 480 && Math.min(width, height) > 320) {
            float fMax = 480.0f / Math.max(width, height);
            if (Math.min(width, height) * fMax < 320.0f) {
                fMax = 320.0f / Math.min(width, height);
            }
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width, height, matrix, true);
        }
        eVar3.l = bitmapCreateBitmap.getWidth();
        eVar3.m = bitmapCreateBitmap.getHeight();
        zf1.a aVar3 = xf1.b.c;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (aVar3.a) {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.WEBP, aVar3.b, byteArrayOutputStream);
        } else {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, aVar3.b, byteArrayOutputStream);
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        eVar3.k.a.put("fileSize", Double.valueOf(strEncodeToString.length()));
        eg1.a.a.put("FileSize", Double.valueOf(strEncodeToString.length()));
        eg1.a.d("UploadImage");
        eVar3.j.a(strEncodeToString, new d(eVar3));
    }
}
