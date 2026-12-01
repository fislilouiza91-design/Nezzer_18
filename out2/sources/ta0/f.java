package ta0;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f extends va0.a<FileServerUploadResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;

    public f() {
        super("NSUploadPhoto", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, NetType.POST);
    }

    public final void b(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340112664")) {
            iSurgeon.surgeon$dispatch("-340112664", new Object[]{this, map});
        } else {
            ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.a.h(map);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718500152")) {
            iSurgeon.surgeon$dispatch("718500152", new Object[]{this, str});
        } else {
            putRequest("name", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105228338")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1105228338", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065608616")) {
            iSurgeon.surgeon$dispatch("-2065608616", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182427791")) {
            iSurgeon.surgeon$dispatch("182427791", new Object[]{this, str});
        } else {
            putRequest("scene", str);
        }
    }

    public final String getProfile() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1471013532") ? (String) iSurgeon.surgeon$dispatch("-1471013532", new Object[]{this}) : "com.alibaba.aliexpress.gundam.ocean.net.GdmNetPhotoImpl";
    }

    @Override // va0.a
    public final FileServerUploadResult getResponse() throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422423177")) {
            return (FileServerUploadResult) iSurgeon.surgeon$dispatch("-422423177", new Object[]{this});
        }
        Object obj = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.a;
        if (obj != null) {
            return (FileServerUploadResult) obj;
        }
        return null;
    }

    public final Class<?> getResultType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "733485115") ? (Class) iSurgeon.surgeon$dispatch("733485115", new Object[]{this}) : FileServerUploadResult.class;
    }

    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227635754")) {
            return (String) iSurgeon.surgeon$dispatch("227635754", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.a) ? this.a : "https://kfupload.alibaba.com/mupload";
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57091260")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("57091260", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
