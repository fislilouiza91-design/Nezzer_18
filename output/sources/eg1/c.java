package eg1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.etao.feimagesearch.model.IrpParamModel;
import com.google.android.gms.internal.fido.k0;
import com.google.android.gms.measurement.internal.w4;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f52191a;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ wf1.b f52192a;

        public a(wf1.b bVar) {
            this.f52192a = bVar;
        }

        public final void a(Object obj) {
            e eVar = c.this.f52191a;
            eVar.getClass();
            wf1.b bVar = this.f52192a;
            int[] iArr = bVar.f72024a;
            eVar.f52206l = iArr[0];
            eVar.f52207m = iArr[1];
            Handler handler = eVar.f52195a;
            handler.sendMessage(handler.obtainMessage(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_RESPONSE_IS_NULL, (JSONObject) obj));
            k kVar = eVar.f52205k;
            int i12 = bVar.f72029f;
            if (i12 != 0) {
                kVar.f52221a.put("srt", Double.valueOf(i12));
            } else {
                kVar.getClass();
            }
            k kVar2 = eVar.f52205k;
            float f12 = bVar.f72030g;
            if (f12 != 0.0f) {
                kVar2.f52221a.put("srt2", Double.valueOf(f12));
            } else {
                kVar2.getClass();
            }
            k kVar3 = eVar.f52205k;
            float f13 = bVar.f72031h;
            if (f13 != 0.0f) {
                kVar3.f52221a.put("srt2_2", Double.valueOf(f13));
            } else {
                kVar3.getClass();
            }
            eg1.a.b("UploadImage");
        }
    }

    public c(e eVar) {
        this.f52191a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f52191a.f52199e.compareAndSet(false, true) || this.f52191a.f52201g) {
            return;
        }
        e eVar = this.f52191a;
        eVar.f52206l = -1;
        eVar.f52207m = -1;
        Uri uri = eVar.f52197c;
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            k0.a("imgsource_empty", "imgsource_empty", "picUri = " + this.f52191a.f52196b.getPicUrl());
            Handler handler = this.f52191a.f52195a;
            if (handler != null) {
                handler.sendEmptyMessage(30001);
                return;
            }
            return;
        }
        wf1.b bVar = (wf1.b) wf1.d.a().f72039a.remove(Long.valueOf(this.f52191a.f52196b.getPreloadKey()));
        if (bVar != null && IrpParamModel.sEnableBase64 && bVar.f72028e) {
            this.f52191a.f52205k.f52221a.put("fileSize", Double.valueOf(bVar.f72027d));
            this.f52191a.f52205k.f52222b.put("base64", String.valueOf(true));
            zf1.a aVar = xf1.b.f72968c;
            k kVar = this.f52191a.f52205k;
            aVar.getClass();
            kVar.a(aVar.f75346a);
            wf1.d.f72037e.post(new w4(bVar, new a(bVar), 1));
            return;
        }
        if (!IrpParamModel.sEnableBase64) {
            this.f52191a.f52205k.f52222b.put("base64", String.valueOf(false));
            e eVar2 = this.f52191a;
            String string = eVar2.f52197c.toString();
            if (eVar2.f52201g) {
                return;
            }
            double length = new File(string).length();
            eg1.a.f52185a.put("FileSize", Double.valueOf(length));
            eVar2.f52205k.f52221a.put("fileSize", Double.valueOf(length));
            eVar2.f52203i.b(string, eVar2.f52195a);
            return;
        }
        this.f52191a.f52205k.f52222b.put("base64", String.valueOf(true));
        zf1.a aVar2 = xf1.b.f72968c;
        k kVar2 = this.f52191a.f52205k;
        aVar2.getClass();
        kVar2.a(aVar2.f75346a);
        e eVar3 = this.f52191a;
        Bitmap bitmapCreateBitmap = eVar3.f52198d;
        if (eVar3.f52201g) {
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
        eVar3.f52206l = bitmapCreateBitmap.getWidth();
        eVar3.f52207m = bitmapCreateBitmap.getHeight();
        zf1.a aVar3 = xf1.b.f72968c;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (aVar3.f75346a) {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.WEBP, aVar3.f75347b, byteArrayOutputStream);
        } else {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, aVar3.f75347b, byteArrayOutputStream);
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        eVar3.f52205k.f52221a.put("fileSize", Double.valueOf(strEncodeToString.length()));
        eg1.a.f52185a.put("FileSize", Double.valueOf(strEncodeToString.length()));
        eg1.a.d("UploadImage");
        eVar3.f52204j.a(strEncodeToString, new d(eVar3));
    }
}
