package xd0;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ d c;

    public c(d dVar, String str, CountDownLatch countDownLatch) {
        this.c = dVar;
        this.a = str;
        this.b = countDownLatch;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    public final void onBusinessResult(BusinessResult businessResult) {
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443332154")) {
            iSurgeon.surgeon$dispatch("-443332154", new Object[]{this, businessResult});
            return;
        }
        String str = this.a;
        d dVar = this.c;
        if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof FileServerUploadResult3)) {
            FileServerUploadResult3 fileServerUploadResult3 = (FileServerUploadResult3) businessResult.getData();
            i iVar = dVar.b;
            i.e(iVar, str, i.d(iVar, fileServerUploadResult3));
            i.f(dVar.b, str, fileServerUploadResult3.url);
        } else {
            dVar.b.n = "fail";
            if (businessResult == null || businessResult.getException() == null) {
                message = "-20002";
            } else {
                Exception exception = businessResult.getException();
                if (exception instanceof AkException) {
                    message = exception.getMessage();
                } else if ((exception instanceof GdmServerStatusException) || (exception instanceof GdmRequestException)) {
                    message = "-20001";
                } else {
                    message = "-20002";
                }
            }
            i.c(dVar.b, str, message);
        }
        i.b(dVar.b, this.b);
    }
}
