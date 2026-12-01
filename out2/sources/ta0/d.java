package ta0;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.api.pojo.FileServerUploadResult2;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d extends va0.a<FileServerUploadResult2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d() {
        super("NSUploadPhoto2", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, NetType.POST);
    }

    public final void b(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5795712")) {
            iSurgeon.surgeon$dispatch("-5795712", new Object[]{this, map});
        } else {
            ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.a.h(map);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722611552")) {
            iSurgeon.surgeon$dispatch("-722611552", new Object[]{this, str});
        } else {
            putRequest("name", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529296842")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("529296842", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final String getProfile() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "895075532") ? (String) iSurgeon.surgeon$dispatch("895075532", new Object[]{this}) : "com.alibaba.aliexpress.gundam.ocean.net.GdmNetPhotoImpl";
    }

    @Override // va0.a
    public final FileServerUploadResult2 getResponse() throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222421541")) {
            return (FileServerUploadResult2) iSurgeon.surgeon$dispatch("1222421541", new Object[]{this});
        }
        Object obj = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.a;
        if (obj != null) {
            return (FileServerUploadResult2) obj;
        }
        return null;
    }

    public final Class<?> getResultType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1787591261") ? (Class) iSurgeon.surgeon$dispatch("-1787591261", new Object[]{this}) : FileServerUploadResult2.class;
    }

    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1910174318") ? (String) iSurgeon.surgeon$dispatch("-1910174318", new Object[]{this}) : "https://kfupload.alibaba.com/kupload";
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654223836")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-654223836", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
