package wo1;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile SessionIdPolicy c;
    public final SessionIdPolicy.Mode a;
    public final ec.g b;

    public h(SessionIdPolicy.Mode mode, ec.g gVar) {
        this.a = mode;
        this.b = gVar;
    }

    public static SessionIdPolicy.Mode a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579934846")) {
            return (SessionIdPolicy.Mode) iSurgeon.surgeon$dispatch("-1579934846", new Object[]{str});
        }
        JSONArray array = JSON.parseArray(str);
        if (array == null || array.isEmpty()) {
            return null;
        }
        SessionIdPolicy.Mode mode = null;
        for (Object obj : array) {
            if (!(obj instanceof JSONObject)) {
                return null;
            }
            Object obj2 = ((JSONObject) obj).get("sessionId");
            SessionIdPolicy.Mode modeClassify = obj2 instanceof String ? SessionIdFormat.classify((String) obj2) : null;
            if (modeClassify == null) {
                return null;
            }
            if (mode != null && mode != modeClassify) {
                SessionIdDiagnostics.record("request_protocol", "MIXED_SESSION_IDS");
                return null;
            }
            mode = modeClassify;
        }
        return mode;
    }

    public static void b(SessionIdPolicy sessionIdPolicy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591088117")) {
            iSurgeon.surgeon$dispatch("-591088117", new Object[]{sessionIdPolicy});
        } else {
            c = sessionIdPolicy;
        }
    }

    public static h c(GdmOceanNetScene<?> gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127368447")) {
            return (h) iSurgeon.surgeon$dispatch("-1127368447", new Object[]{gdmOceanNetScene});
        }
        SessionIdPolicy sessionIdPolicy = c;
        if (sessionIdPolicy != null && (sessionIdPolicy.status != SessionIdPolicy.Status.AVAILABLE || sessionIdPolicy.mode != SessionIdPolicy.Mode.PLAIN)) {
            try {
                if (e.a(gdmOceanNetScene.getApiName())) {
                    return d(gdmOceanNetScene.getApiName(), ((com.alibaba.aliexpress.gundam.ocean.netscene.e) gdmOceanNetScene).rr.a.b(), gdmOceanNetScene.getExtraHeaders(), sessionIdPolicy);
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("request_snapshot", e, true);
            }
        }
        return null;
    }

    public static h d(String str, Map<String, String> map, ec.g gVar, SessionIdPolicy sessionIdPolicy) {
        SessionIdPolicy.Mode modeClassify;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682413248")) {
            return (h) iSurgeon.surgeon$dispatch("-682413248", new Object[]{str, map, gVar, sessionIdPolicy});
        }
        if (sessionIdPolicy != null) {
            SessionIdPolicy.Status status = sessionIdPolicy.status;
            SessionIdPolicy.Status status2 = SessionIdPolicy.Status.AVAILABLE;
            if ((status != status2 || sessionIdPolicy.mode != SessionIdPolicy.Mode.PLAIN) && e.a(str)) {
                try {
                    if (sessionIdPolicy.status != status2) {
                        SessionIdDiagnostics.record("request_protocol", "INVALID_POLICY");
                        return new h(null, gVar);
                    }
                    String lowerCase = str.toLowerCase(Locale.US);
                    if (lowerCase.equals("mtop.ae.im.receiver.app.buyer.immessage.batchsendimmessage")) {
                        modeClassify = a(map == null ? null : map.get("imMessages"));
                    } else {
                        String strE = e(lowerCase);
                        if (strE == null) {
                            modeClassify = sessionIdPolicy.mode;
                        } else {
                            modeClassify = SessionIdFormat.classify(map == null ? null : map.get(strE));
                        }
                    }
                    if (modeClassify == null) {
                        return new h(null, gVar);
                    }
                    ec.g.a aVar = gVar == null ? new ec.g.a() : gVar.d();
                    aVar.e(sessionIdPolicy.requestKey);
                    if (modeClassify == SessionIdPolicy.Mode.CIPHER) {
                        aVar.a(sessionIdPolicy.requestKey, sessionIdPolicy.requestValue);
                    }
                    SessionIdDiagnostics.record("request_protocol", modeClassify.name());
                    return new h(modeClassify, aVar.c());
                } catch (Exception e) {
                    SessionIdDiagnostics.exception("request_protocol", e, true);
                    return new h(null, gVar);
                }
            }
        }
        return new h(null, gVar);
    }

    public static String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174545194")) {
            return (String) iSurgeon.surgeon$dispatch("1174545194", new Object[]{str});
        }
        if (str.equals("mtop.ae.im.receiver.app.buyer.immessage.sendimmessage") || str.equals("mtop.ae.im.receiver.app.buyer.usermessage.putrangereadoffset") || str.equals("mtop.im.ae.receiver.buyer.sessionview.unpush")) {
            return "sessionId";
        }
        if (str.equals("mtop.ae.im.biz.session.enter") || str.equals("mtop.ae.im.biz.session.leave") || str.equals("mtop.ae.im.receiver.buyer.msg.recall") || str.equals("mtop.ae.im.buyer.messagebox.queryallmessagelistbysessionid") || str.equals("mtop.ae.im.buyer.messagebox.querymessagelistbysessionid") || str.equals("mtop.ae.imba.app.buyer.messagebox.querymessagelistbysessionid") || str.equals("mtop.ae.imba.receiver.app.buyer.usermessage.putrangereadoffset") || str.equals("mtop.ae.imba.receiver.app.buyer.usermessage.readmessage")) {
            return EventConstants.EVENT_KEY_SESSION_VIEW_ID;
        }
        return null;
    }
}
