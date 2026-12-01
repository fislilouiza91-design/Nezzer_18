package va0;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.l;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamErrorEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c<T> extends GdmOceanNetScene<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AEStreamModeNetScene";

    public class a implements nc.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ nc.a a;

        public a(nc.a aVar) {
            this.a = aVar;
        }

        public final void onError(@NonNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "326016662")) {
                iSurgeon.surgeon$dispatch("326016662", new Object[]{this, gdmMtopStreamErrorResponse});
                return;
            }
            nc.a aVar = this.a;
            if (aVar != null) {
                GdmBaseException akException = new AkException((String) null);
                GdmServerStatusException gdmServerStatusException = gdmMtopStreamErrorResponse.exception;
                if (gdmServerStatusException instanceof GdmBaseException) {
                    GdmServerStatusException gdmServerStatusException2 = (GdmBaseException) gdmServerStatusException;
                    akException = new AkException(gdmServerStatusException2.getMessage());
                    if (gdmServerStatusException2 instanceof GdmServerStatusException) {
                        GdmServerStatusException gdmServerStatusException3 = gdmServerStatusException2;
                        akException = new AkServerStatusException(gdmServerStatusException3.code, gdmServerStatusException3.getMessage(), gdmServerStatusException3.apiName);
                        if (gdmServerStatusException3.isNeedRefreshToken()) {
                            akException.setNeedRefreshToken(true);
                        }
                    } else if (gdmServerStatusException2 instanceof GdmOceanServerHeaderException) {
                        GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) gdmServerStatusException2;
                        akException = new AeResultException(gdmOceanServerHeaderException.code, gdmOceanServerHeaderException.getMessage(), gdmOceanServerHeaderException.serverErrorCode, gdmOceanServerHeaderException.apiName);
                    }
                }
                aVar.onError(gdmMtopStreamErrorResponse.copy(akException));
            }
        }

        public final void onFinish(@NonNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-967389412")) {
                iSurgeon.surgeon$dispatch("-967389412", new Object[]{this, gdmMtopStreamFinishResponse});
                return;
            }
            try {
                e.c(((MtopBaseStreamEvent) gdmMtopStreamFinishResponse.event).headerFields);
            } catch (Exception e) {
                l.d(c.TAG, e, new Object[0]);
            }
            nc.a aVar = this.a;
            if (aVar != null) {
                aVar.onFinish(gdmMtopStreamFinishResponse);
            }
        }

        public final void onReceiveData(@NonNull GdmMtopStreamResponse gdmMtopStreamResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-947515861")) {
                iSurgeon.surgeon$dispatch("-947515861", new Object[]{this, gdmMtopStreamResponse});
                return;
            }
            try {
                e.c(gdmMtopStreamResponse.response.headerFields);
            } catch (Exception e) {
                l.d(c.TAG, e, new Object[0]);
            }
            nc.a aVar = this.a;
            if (aVar != null) {
                aVar.onReceiveData(gdmMtopStreamResponse);
            }
        }
    }

    public c(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4, true);
        addCommonParam();
    }

    public void addCommonParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701344517")) {
            iSurgeon.surgeon$dispatch("701344517", new Object[]{this});
        } else {
            e.a(this);
            super.addCommonParam();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public void asyncStreamModeRequest(nc.a aVar) {
        GdmBaseException aeNeedLoginException;
        GdmBaseException gdmBaseException;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934471486")) {
            iSurgeon.surgeon$dispatch("-1934471486", new Object[]{this, aVar});
            return;
        }
        try {
            super.asyncStreamModeRequest(new a(aVar));
        } catch (GdmBaseException e) {
            if (!(e instanceof GdmRequestException)) {
                if (e instanceof GdmServerStatusException) {
                    GdmServerStatusException gdmServerStatusException = (GdmServerStatusException) e;
                    GdmBaseException akServerStatusException = new AkServerStatusException(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.apiName);
                    if (com.alibaba.aliexpress.gundam.ocean.mtop.b.b(gdmServerStatusException.code)) {
                        akServerStatusException.setNeedRefreshToken(true);
                    }
                    gdmBaseException = akServerStatusException;
                } else if (e instanceof GdmOceanServerHeaderException) {
                    GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
                    aeNeedLoginException = new AeResultException(gdmOceanServerHeaderException.code, gdmOceanServerHeaderException.getMessage(), gdmOceanServerHeaderException.serverErrorCode, gdmOceanServerHeaderException.apiName);
                } else {
                    aeNeedLoginException = e instanceof GdmNeedLoginException ? new AeNeedLoginException(e.getMessage()) : new AkException(e.getMessage());
                }
                if (aVar != null) {
                    aVar.onError(new GdmMtopStreamErrorResponse((MtopStreamErrorEvent) null, 0, (Object) null, gdmBaseException, (ec.l) null));
                }
            }
            GdmRequestException gdmRequestException = e;
            aeNeedLoginException = new AkInvokeException(gdmRequestException.code, gdmRequestException.getMessage(), gdmRequestException.apiName);
            gdmBaseException = aeNeedLoginException;
            if (aVar != null) {
                aVar.onError(new GdmMtopStreamErrorResponse((MtopStreamErrorEvent) null, 0, (Object) null, gdmBaseException, (ec.l) null));
            }
        }
    }
}
