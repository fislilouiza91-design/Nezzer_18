package com.aliexpress.business.cpm;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010\u0011¨\u00064"}, d2 = {"Lcom/aliexpress/business/cpm/AdModel;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "trace", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "getParamMap", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "getEurlParamMap", "()Ljava/util/Map;", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "eurlParams", "getEurlParams", "setEurlParams", "nextPageTrace", "getNextPageTrace", "setNextPageTrace", "displayFrame", "getDisplayFrame", "setDisplayFrame", InitSecurityBridge.BLANK_STRING, "serverCachedStatus", "I", "getServerCachedStatus", "()I", "setServerCachedStatus", "(I)V", InitSecurityBridge.BLANK_STRING, "clientIsFromCached", "Ljava/lang/Boolean;", "getClientIsFromCached", "()Ljava/lang/Boolean;", "setClientIsFromCached", "(Ljava/lang/Boolean;)V", "getCachedStatus", "cachedStatus", "Companion", "a", "library_release"}, k = 1, mv = {1, 4, 0})
public final class AdModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private JSONObject eurlParams;

    @Nullable
    private String id;

    @Nullable
    private JSONObject nextPageTrace;

    @Nullable
    private JSONObject trace;

    @NotNull
    private String displayFrame = ImageSet.ID_ALL_MEDIA;
    private int serverCachedStatus = -1;

    @Nullable
    private Boolean clientIsFromCached = Boolean.FALSE;

    /* JADX INFO: renamed from: com.aliexpress.business.cpm.AdModel$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final AdModel a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "477508311")) {
                return (AdModel) iSurgeon.surgeon$dispatch("477508311", new Object[]{this, bool, bool2, str, jSONObject});
            }
            AdModel adModel = new AdModel();
            adModel.setDisplayFrame(String.valueOf(str));
            Object obj = jSONObject != null ? jSONObject.get("p4p_uniq_id") : null;
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            adModel.setId(str2);
            adModel.setTrace(jSONObject != null ? jSONObject.getJSONObject("trace") : null);
            adModel.setEurlParams(jSONObject != null ? jSONObject.getJSONObject("eurlParams") : null);
            adModel.setNextPageTrace(jSONObject != null ? jSONObject.getJSONObject("nextPageTrace") : null);
            if (bool2 == null) {
                adModel.setServerCachedStatus(-1);
            } else {
                adModel.setServerCachedStatus(bool2.equals(Boolean.TRUE) ? 2 : 0);
            }
            adModel.setClientIsFromCached(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
            return adModel;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> getParamMap(JSONObject trace) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380413625")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1380413625", new Object[]{this, trace});
        }
        HashMap<String, String> map = new HashMap<>();
        if (trace != null) {
            for (Map.Entry entry : trace.entrySet()) {
                Object key = entry.getKey();
                i.b(key, "it.key");
                Object value = entry.getValue();
                map.put(key, value != null ? value.toString() : null);
            }
        }
        return map;
    }

    @JvmStatic
    @NotNull
    public static final AdModel transformAdModel(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836076751") ? (AdModel) iSurgeon.surgeon$dispatch("836076751", new Object[]{bool, bool2, str, jSONObject}) : INSTANCE.a(bool, bool2, str, jSONObject);
    }

    @NotNull
    public final String getCachedStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652149205")) {
            return (String) iSurgeon.surgeon$dispatch("-652149205", new Object[]{this});
        }
        int i = this.serverCachedStatus;
        if (i != -1) {
            return String.valueOf(i);
        }
        return i.a(this.clientIsFromCached, Boolean.TRUE) ? "1" : "0";
    }

    @Nullable
    public final Boolean getClientIsFromCached() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1086489221") ? (Boolean) iSurgeon.surgeon$dispatch("1086489221", new Object[]{this}) : this.clientIsFromCached;
    }

    @NotNull
    public final String getDisplayFrame() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588954306") ? (String) iSurgeon.surgeon$dispatch("588954306", new Object[]{this}) : this.displayFrame;
    }

    @NotNull
    public final Map<String, String> getEurlParamMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-17999803") ? (Map) iSurgeon.surgeon$dispatch("-17999803", new Object[]{this}) : getParamMap(this.eurlParams);
    }

    @Nullable
    public final JSONObject getEurlParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1458724953") ? (JSONObject) iSurgeon.surgeon$dispatch("1458724953", new Object[]{this}) : this.eurlParams;
    }

    @Nullable
    public final String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "756374802") ? (String) iSurgeon.surgeon$dispatch("756374802", new Object[]{this}) : this.id;
    }

    @Nullable
    public final JSONObject getNextPageTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "287569950") ? (JSONObject) iSurgeon.surgeon$dispatch("287569950", new Object[]{this}) : this.nextPageTrace;
    }

    public final int getServerCachedStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453747781") ? ((Integer) iSurgeon.surgeon$dispatch("1453747781", new Object[]{this})).intValue() : this.serverCachedStatus;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1456675292") ? (JSONObject) iSurgeon.surgeon$dispatch("1456675292", new Object[]{this}) : this.trace;
    }

    public final void setClientIsFromCached(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026928721")) {
            iSurgeon.surgeon$dispatch("1026928721", new Object[]{this, bool});
        } else {
            this.clientIsFromCached = bool;
        }
    }

    public final void setDisplayFrame(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475595356")) {
            iSurgeon.surgeon$dispatch("1475595356", new Object[]{this, str});
        } else {
            i.g(str, "<set-?>");
            this.displayFrame = str;
        }
    }

    public final void setEurlParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521902877")) {
            iSurgeon.surgeon$dispatch("-521902877", new Object[]{this, jSONObject});
        } else {
            this.eurlParams = jSONObject;
        }
    }

    public final void setId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814134540")) {
            iSurgeon.surgeon$dispatch("814134540", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public final void setNextPageTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734751706")) {
            iSurgeon.surgeon$dispatch("-1734751706", new Object[]{this, jSONObject});
        } else {
            this.nextPageTrace = jSONObject;
        }
    }

    public final void setServerCachedStatus(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335137539")) {
            iSurgeon.surgeon$dispatch("-1335137539", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.serverCachedStatus = i;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96244776")) {
            iSurgeon.surgeon$dispatch("96244776", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }
}
