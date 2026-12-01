package va0;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b extends GdmOceanNetScene<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b(String str, String str2, String str3, String str4) {
        super(true, str, str2, str3, str4);
        addCommonParam();
    }

    public final void addCommonParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057942570")) {
            iSurgeon.surgeon$dispatch("2057942570", new Object[]{this});
        } else {
            e.a(this);
            super.addCommonParam();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    public final Object request() throws GdmBaseException {
        GdmBaseException akInvokeException;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085613552")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1085613552", new Object[]{this});
        }
        try {
            if (y51.c.b().a().isDebug()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1269506961")) {
                    iSurgeon2.surgeon$dispatch("1269506961", new Object[]{this});
                }
            }
            JSONObject jSONObject = (JSONObject) super.request();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1706905686")) {
                iSurgeon3.surgeon$dispatch("1706905686", new Object[]{this});
            } else {
                try {
                    e.c(getMtopResponse().getHeaderFields());
                } catch (Exception e) {
                    l.d("ut-ab", e, new Object[0]);
                }
            }
            return jSONObject;
        } catch (GdmBaseException e2) {
            if (e2 instanceof GdmRequestException) {
                GdmRequestException gdmRequestException = (GdmRequestException) e2;
                akInvokeException = new AkInvokeException(gdmRequestException.code, gdmRequestException.getMessage(), gdmRequestException.apiName);
            } else if (e2 instanceof GdmServerStatusException) {
                GdmServerStatusException gdmServerStatusException = e2;
                akInvokeException = new AkServerStatusException(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.apiName);
                if (com.alibaba.aliexpress.gundam.ocean.mtop.b.b(gdmServerStatusException.code)) {
                    akInvokeException.setNeedRefreshToken(true);
                }
            } else if (e2 instanceof GdmOceanServerHeaderException) {
                GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e2;
                akInvokeException = new AeResultException(gdmOceanServerHeaderException.code, gdmOceanServerHeaderException.getMessage(), gdmOceanServerHeaderException.serverErrorCode, gdmOceanServerHeaderException.apiName);
            } else {
                akInvokeException = e2 instanceof GdmNeedLoginException ? new AeNeedLoginException(e2.getMessage()) : new AkException(e2.getMessage());
            }
            akInvokeException.setTrackURL(e2.getTrackURL());
            throw akInvokeException;
        }
    }
}
