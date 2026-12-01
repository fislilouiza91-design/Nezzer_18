package va0;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.RateUtil;
import com.aliexpress.service.utils.l;
import ec.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a<T> extends GdmOceanNetScene<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean isAddTestContorl1 = false;
    public static int isAddTestContorl2 = -1;
    private final int API_NAME;
    private final int API_TAG;
    private final int API_VERSION;
    private final int REQUEST_TYPE;

    @Deprecated
    public a(String[] strArr) {
        super((String) null);
        this.API_TAG = 0;
        this.API_NAME = 1;
        this.API_VERSION = 2;
        this.REQUEST_TYPE = 3;
        if (strArr != null) {
            ((GdmOceanNetScene) this).apiTag = strArr[0];
            ((GdmOceanNetScene) this).apiName = strArr[1];
            ((GdmOceanNetScene) this).apiVersion = strArr[2];
            ((GdmOceanNetScene) this).apiMethod = strArr[3];
        }
        addCommonParam();
    }

    private void addTestParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765713967")) {
            iSurgeon.surgeon$dispatch("1765713967", new Object[]{this});
            return;
        }
        if (isAddTestContorl1) {
            putRequest("t", "1");
            putRequest("f", "1");
        }
        int i = isAddTestContorl2;
        if (i != -1) {
            putRequest("g", String.valueOf(i));
        }
    }

    private void commitMtopError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022410184")) {
            iSurgeon.surgeon$dispatch("-1022410184", new Object[]{this});
            return;
        }
        try {
            if (com.alibaba.aliexpress.gundam.ocean.mtop.a.c().e(getApiName(), getApiVersion())) {
                hb0.c cVar = new hb0.c();
                cVar.a = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(((GdmOceanNetScene) this).apiName, ((GdmOceanNetScene) this).apiVersion);
                cVar.c = Integer.valueOf(getResponseHeader().code).intValue();
                cVar.d = getResponseHeader().serverErrorCode;
                cVar.e = getResponseHeader().message;
                cVar.b = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.b.f;
                hb0.b.a.d(cVar);
            }
        } catch (Exception unused) {
        }
    }

    private String getRequestParamString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624754780")) {
            return (String) iSurgeon.surgeon$dispatch("-1624754780", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.a.d().entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            g extraHeaders = getExtraHeaders();
            if (extraHeaders != null) {
                Iterator it = extraHeaders.c().iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (it.hasNext()) {
                        jSONObject.put(str, (String) it.next());
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    private void handleUTABHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828287500")) {
            iSurgeon.surgeon$dispatch("-828287500", new Object[]{this});
            return;
        }
        try {
            if (getResponseHeader() != null) {
                e.b(getResponseHeader().ab);
            }
        } catch (Exception e) {
            l.d("ut-ab", e, new Object[0]);
        }
    }

    private void injectDeserializer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020185957")) {
            iSurgeon.surgeon$dispatch("2020185957", new Object[]{this});
            return;
        }
        if (getDeserializerFactory() != null) {
            d deserializerFactory = getDeserializerFactory();
            for (Class<?> cls : deserializerFactory.b()) {
                if (!ParserConfig.getGlobalInstance().containsKey(cls)) {
                    ParserConfig.getGlobalInstance().putDeserializer(cls, deserializerFactory.a());
                }
            }
        }
    }

    private void logToTlogIfNoBusinessData(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623673050")) {
            iSurgeon.surgeon$dispatch("-1623673050", new Object[]{this, t});
            return;
        }
        String str = getTlogBusinessModel() + ".HttpEngine";
        try {
            if (needTlogNoBusinessData(t)) {
                l.c(str, "no business data returned, api: " + ((GdmOceanNetScene) this).apiName + ", request params: " + getRequestParamString(), new Object[0]);
            }
        } catch (Exception e) {
            l.d(str, e, new Object[0]);
        }
    }

    private void trackApiStat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800223418")) {
            iSurgeon.surgeon$dispatch("-800223418", new Object[]{this});
            return;
        }
        try {
            if (com.alibaba.aliexpress.gundam.ocean.mtop.a.c().e(getApiName(), getApiVersion())) {
                rc.d dVar = new rc.d();
                dVar.a = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(((GdmOceanNetScene) this).apiName, ((GdmOceanNetScene) this).apiVersion);
                ec.l lVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.b;
                dVar.e = lVar.f;
                dVar.a = String.valueOf(lVar.e);
                hb0.b.a.c(dVar);
                return;
            }
            rc.d dVar2 = new rc.d();
            dVar2.a = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(((GdmOceanNetScene) this).apiName, ((GdmOceanNetScene) this).apiVersion);
            ec.l lVar2 = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.b;
            dVar2.e = lVar2.f;
            dVar2.a = String.valueOf(lVar2.e);
            hb0.b.a.b(dVar2);
        } catch (Throwable th) {
            l.d("Network.AENetscene", th, new Object[0]);
        }
    }

    private void trackMonitor(Class cls, long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29935683")) {
            iSurgeon.surgeon$dispatch("29935683", new Object[]{this, cls, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (cls != null) {
            RateUtil.Rate rate = RateUtil.Rate.IMAGE_RECODE_ERR_A;
            Random random = RateUtil.a;
            if (rate.getRate() > 0 && RateUtil.a.nextInt(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL) / rate.getRate() == 0) {
                HashMap map = new HashMap();
                map.put("className", cls.getSimpleName());
                HashMap map2 = new HashMap();
                long j3 = j2 - j;
                map2.put("time", String.valueOf(j3));
                hb0.b.a("json", "json2pojo", map, map2);
                l.a("json2pojo", cls.getSimpleName() + " take time:" + j3, new Object[0]);
            }
        }
    }

    public void addCommonParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123461816")) {
            iSurgeon.surgeon$dispatch("-2123461816", new Object[]{this});
        } else {
            e.a(this);
            super.addCommonParam();
        }
    }

    public d getDeserializerFactory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060156659")) {
            return (d) iSurgeon.surgeon$dispatch("-2060156659", new Object[]{this});
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public String getDomain() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939816455")) {
            return (String) iSurgeon.surgeon$dispatch("-1939816455", new Object[]{this});
        }
        if (!av0.b.a()) {
            String str = ((GdmOceanNetScene) this).wholeUrl;
            if (str != null) {
                return str;
            }
            return getOceanDomain() + "/openapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
        }
        ?? r1 = com.aidc.immortal.a.a;
        String string = r1.getSharedPreferences(r1.getPackageName(), 0).getString("mockUser", InitSecurityBridge.BLANK_STRING);
        if (TextUtils.isEmpty(string)) {
            String str2 = ((GdmOceanNetScene) this).wholeUrl;
            if (str2 != null) {
                return str2;
            }
            return getOceanDomain() + "/openapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
        }
        putRequest("mock", string);
        String str3 = ((GdmOceanNetScene) this).wholeUrl;
        if (str3 != null) {
            return str3;
        }
        return getOceanDomain() + "/mockapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public T getResponse() throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030729976")) {
            return (T) iSurgeon.surgeon$dispatch("-1030729976", new Object[]{this});
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        injectDeserializer();
        T t = (T) super.getResponse();
        if (t != null && getCacheTTL() == 0 && !(t instanceof String)) {
            trackMonitor(t.getClass(), jCurrentTimeMillis, System.currentTimeMillis());
        }
        logToTlogIfNoBusinessData(t);
        return t;
    }

    public String getTlogBusinessModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "917346426") ? (String) iSurgeon.surgeon$dispatch("917346426", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    public boolean isRequestFirstPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573612589")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1573612589", new Object[]{this})).booleanValue();
        }
        try {
            String strA = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.a.a("offset");
            return TextUtils.isEmpty(strA) || Integer.parseInt(strA) <= 1;
        } catch (Exception unused) {
        }
    }

    public boolean needTlogNoBusinessData(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178875496")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-178875496", new Object[]{this, t})).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException, com.aliexpress.common.io.net.akita.exception.AkException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public T request() throws GdmBaseException {
        ?? akInvokeException;
        AkServerStatusException akServerStatusException;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82022944")) {
            return (T) iSurgeon.surgeon$dispatch("-82022944", new Object[]{this});
        }
        try {
            if (y51.c.b().a().isDebug()) {
                addTestParam();
            }
            T t = (T) super.request();
            handleUTABHeader();
            return t;
        } catch (GdmBaseException e) {
            commitMtopError();
            if (e instanceof GdmRequestException) {
                GdmRequestException gdmRequestException = (GdmRequestException) e;
                akInvokeException = new AkInvokeException(gdmRequestException.code, gdmRequestException.getMessage(), gdmRequestException.apiName);
            } else if (e instanceof GdmServerStatusException) {
                GdmServerStatusException gdmServerStatusException = e;
                akServerStatusException = new AkServerStatusException(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.apiName);
                if (com.alibaba.aliexpress.gundam.ocean.mtop.b.b(gdmServerStatusException.code)) {
                    akInvokeException = akServerStatusException;
                    akServerStatusException.setNeedRefreshToken(true);
                    akInvokeException = akServerStatusException;
                }
            } else if (e instanceof GdmOceanServerHeaderException) {
                GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
                akInvokeException = new AeResultException(gdmOceanServerHeaderException.code, gdmOceanServerHeaderException.getMessage(), gdmOceanServerHeaderException.serverErrorCode, gdmOceanServerHeaderException.apiName);
            } else {
                akInvokeException = e instanceof GdmNeedLoginException ? new AeNeedLoginException(e.getMessage()) : new AkException(e.getMessage());
            }
            akInvokeException = akServerStatusException;
            akInvokeException.setTrackURL(e.getTrackURL());
            try {
                com.aliexpress.common.util.e.b(akInvokeException, this);
                throw akInvokeException;
            } catch (Error unused) {
                throw akInvokeException;
            }
        }
    }

    public a(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.API_TAG = 0;
        this.API_NAME = 1;
        this.API_VERSION = 2;
        this.REQUEST_TYPE = 3;
        addCommonParam();
    }
}
