package com.taobao.message.kit.sessionid;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SessionIdPolicy {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String REQUEST_KEY = "requestKey_ae_v2";
    public static final String REQUEST_VALUE = "requestValue_ae_v2";
    public final Mode mode;
    public final String requestKey;
    public final String requestValue;
    public final Source source;
    public final Status status;

    public enum Mode {
        PLAIN,
        CIPHER
    }

    public enum Source {
        LOCAL,
        ORANGE
    }

    public enum Status {
        AVAILABLE,
        UNAVAILABLE,
        ERROR
    }

    private SessionIdPolicy(Source source, Status status, Mode mode, String str, String str2) {
        this.source = source;
        this.status = status;
        this.mode = mode;
        this.requestKey = str;
        this.requestValue = str2;
    }

    private static SessionIdPolicy cipher(Source source, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216919154")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("216919154", new Object[]{source, str, str2});
        }
        return (empty(str) || empty(str2)) ? error(source) : new SessionIdPolicy(source, Status.AVAILABLE, Mode.CIPHER, str, str2);
    }

    private static boolean empty(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857292827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1857292827", new Object[]{str})).booleanValue();
        }
        return str == null || str.length() == 0;
    }

    public static SessionIdPolicy error(Source source) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828640019") ? (SessionIdPolicy) iSurgeon.surgeon$dispatch("828640019", new Object[]{source}) : new SessionIdPolicy(source, Status.ERROR, null, "", "");
    }

    public static SessionIdPolicy fromLocal(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872177240")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-1872177240", new Object[]{map});
        }
        if (map == null) {
            return unavailable(Source.LOCAL);
        }
        String strString = string(map.get("targetMode"));
        if ("PLAIN".equals(strString)) {
            return plain(Source.LOCAL);
        }
        return !"CIPHER".equals(strString) ? error(Source.LOCAL) : cipher(Source.LOCAL, string(map.get("requestKey")), string(map.get("requestValue")));
    }

    public static SessionIdPolicy fromOrange(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551500729")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-551500729", new Object[]{map});
        }
        if (map == null) {
            return unavailable(Source.ORANGE);
        }
        String str = map.get(REQUEST_KEY);
        String str2 = map.get(REQUEST_VALUE);
        return (empty(str) && empty(str2)) ? plain(Source.ORANGE) : cipher(Source.ORANGE, str, str2);
    }

    private static SessionIdPolicy plain(Source source) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1118422673") ? (SessionIdPolicy) iSurgeon.surgeon$dispatch("1118422673", new Object[]{source}) : new SessionIdPolicy(source, Status.AVAILABLE, Mode.PLAIN, "", "");
    }

    private static String string(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503021563")) {
            return (String) iSurgeon.surgeon$dispatch("-503021563", new Object[]{obj});
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private static SessionIdPolicy unavailable(Source source) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-854994421") ? (SessionIdPolicy) iSurgeon.surgeon$dispatch("-854994421", new Object[]{source}) : new SessionIdPolicy(source, Status.UNAVAILABLE, null, "", "");
    }

    public static boolean usesLocalOverride(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116516614")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-116516614", new Object[]{map})).booleanValue();
        }
        return map != null && Boolean.TRUE.equals(map.get("overrideEnabled"));
    }
}
