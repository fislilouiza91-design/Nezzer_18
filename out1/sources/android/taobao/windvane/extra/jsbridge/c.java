package android.taobao.windvane.extra.jsbridge;

import android.graphics.Bitmap;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVCamera;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import c1.i;
import c1.n;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends android.taobao.windvane.connect.c<l0.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVCamera.UploadParams f308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f309b;

    public c(b bVar, WVCamera.UploadParams uploadParams) {
        this.f309b = bVar;
        this.f308a = uploadParams;
    }

    @Override // android.taobao.windvane.connect.c
    public final void onError(int i10, String str) {
        if (n.e()) {
            n.a();
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("errorCode", Integer.valueOf(i10));
        wVResult.addData(AHESnapshotModel.KEY_ERROR_MSG, str);
        WVCamera.UploadParams uploadParams = this.f308a;
        wVResult.addData("localPath", uploadParams.filePath);
        wVResult.addData("isLastPic", String.valueOf(uploadParams.isLastPic));
        wVResult.addData("mutipleSelection", uploadParams.mutipleSelection);
        Message messageObtain = Message.obtain();
        messageObtain.what = 2003;
        messageObtain.obj = wVResult;
        this.f309b.f299a.sendMessage(messageObtain);
    }

    @Override // android.taobao.windvane.connect.c
    public final void onFinish(l0.b bVar, int i10) {
        Bitmap bitmapC;
        l0.b bVar2 = bVar;
        if (bVar2 == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2002;
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        WVCamera.UploadParams uploadParams = this.f308a;
        if (uploadParams.needBase64 && (bitmapC = i.c(1024, uploadParams.filePath)) != null) {
            wVResult.addData("base64Data", WVUtils.bitmapToBase64(bitmapC));
        }
        wVResult.addData("url", uploadParams.localUrl);
        wVResult.addData("localPath", uploadParams.filePath);
        wVResult.addData("resourceURL", bVar2.f14490a);
        wVResult.addData("isLastPic", String.valueOf(uploadParams.isLastPic));
        wVResult.addData("mutipleSelection", uploadParams.mutipleSelection);
        wVResult.addData("tfsKey", bVar2.f14491b);
        if (uploadParams.isLastPic) {
            wVResult.addData("images", uploadParams.images);
        }
        messageObtain.obj = wVResult;
        this.f309b.f299a.sendMessage(messageObtain);
    }

    @Override // android.taobao.windvane.connect.c
    public final void onStart() {
        this.f309b.f299a.sendEmptyMessage(2001);
    }
}
