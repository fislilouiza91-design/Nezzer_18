package com.aliexpress.module.imagesearch.adpater;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.FileServerUploadResult2;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.aliexpress.service.task.task.BusinessResult;
import com.facebook.m;
import java.util.HashMap;
import ph.e;
import xa.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends jg1.a implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f31993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f31994b;

    @Override // jg1.a
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14661138")) {
            iSurgeon.surgeon$dispatch("14661138", new Object[]{this, str});
        }
    }

    @Override // jg1.a
    public final void b(String str, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "942807732")) {
            iSurgeon.surgeon$dispatch("942807732", new Object[]{this, str, handler});
            return;
        }
        this.f31993a = handler;
        this.f31994b = System.currentTimeMillis();
        eg1.a.d("UploadImage");
        f.a("ImageSearch", "fileUploadStart");
        ox0.a.c(str, this);
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688091659")) {
            iSurgeon.surgeon$dispatch("-1688091659", new Object[]{this, businessResult});
            return;
        }
        e.j("FileUploader", m.a(System.currentTimeMillis(), this.f31994b, new StringBuilder("uploadTime = ")));
        f.a("ImageSearch", "fileUploadEnd");
        f.b();
        if (this.f31993a == null || businessResult == null || businessResult.mResultCode != 0) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 30001;
            messageObtain.obj = 30001;
            new Handler().sendMessage(messageObtain);
            return;
        }
        if (businessResult.getData() == null || !(businessResult.getData() instanceof FileServerUploadResult2)) {
            return;
        }
        FileServerUploadResult2 fileServerUploadResult2 = (FileServerUploadResult2) businessResult.getData();
        HashMap map = new HashMap();
        String str2 = fileServerUploadResult2.url;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "465499298")) {
            str = (String) iSurgeon2.surgeon$dispatch("465499298", new Object[]{this, str2});
        } else if (TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            String[] strArrSplit = str2.split(MMYYInputEditText.Separator);
            str = strArrSplit[strArrSplit.length - 1];
        }
        map.put("tfsKey", str);
        map.put("url", fileServerUploadResult2.url);
        eg1.a.b("UploadImage");
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 30000;
        messageObtain2.obj = map;
        this.f31993a.sendMessage(messageObtain2);
    }
}
