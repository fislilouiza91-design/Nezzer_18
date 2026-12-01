package org.android.spdy;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionInfo {
    private static final int INVALID_PUBLIC_SEQNUM = -1;
    private final String domain;
    private final String host;
    private final int mode;
    private final int port;
    private final String proxyHost;
    private final int proxyPort;
    private int recvRateBps;
    private final SessionCb sessionCb;
    private SessionCustomExtraCb sessionCustomExtraCb;
    private final Object sessionUserData;
    private int setMSS;
    private int tunnelRetryTimes;
    private String certHost = null;
    private volatile int connectIndex = 0;
    private boolean tryForceCellular = false;
    private ArrayList<StrategyInfo> tunnelInfoArrayList = null;
    private String tunnelInfo = null;
    private final String tunnelDomain = "test.xquic.com";
    private boolean multiPathCompensateEnable = false;
    private boolean multiPathParallelAddSpeedEnable = false;
    private int pubkey_seqnum = -1;
    private int connTimeoutMs = -1;
    private int cong_control = 0;

    public SessionInfo(String str, int i, String str2, String str3, int i2, Object obj, SessionCb sessionCb, int i3) {
        this.host = str;
        this.port = i;
        this.domain = str2;
        this.proxyHost = str3;
        this.proxyPort = i2;
        this.sessionUserData = obj;
        this.sessionCb = sessionCb;
        this.mode = i3;
    }

    public String getAuthority() {
        if (this.proxyHost == null || this.proxyPort == 0) {
            return this.host + ":" + this.port;
        }
        return this.host + ":" + this.port + "/" + this.proxyHost + ":" + this.proxyPort;
    }

    public String getCertHost() {
        if (this.pubkey_seqnum != -1) {
            return null;
        }
        return this.certHost;
    }

    public int getConnectIndex() {
        return this.connectIndex;
    }

    public int getConnectionTimeoutMs() {
        return this.connTimeoutMs;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getMode() {
        return this.mode;
    }

    public int getMss() {
        return this.setMSS;
    }

    public boolean getMultiPathCompensateEnable() {
        return this.multiPathCompensateEnable;
    }

    public boolean getMultiPathParallelAddSpeedEnable() {
        return this.multiPathParallelAddSpeedEnable;
    }

    public int getPubKeySeqNum() {
        return this.pubkey_seqnum;
    }

    public int getRecvRateBps() {
        return this.recvRateBps;
    }

    public SessionCb getSessionCb() {
        return this.sessionCb;
    }

    public SessionCustomExtraCb getSessionCustomExtraCb() {
        return this.sessionCustomExtraCb;
    }

    public Object getSessonUserData() {
        return this.sessionUserData;
    }

    public String getTunnelDomain() {
        return "test.xquic.com";
    }

    public ArrayList<StrategyInfo> getTunnelStrategyList() {
        return this.tunnelInfoArrayList;
    }

    public int getXquicCongControl() {
        return this.cong_control;
    }

    public boolean isTryForceCellular() {
        return this.tryForceCellular;
    }

    public void setCertHost(String str) {
        this.certHost = str;
    }

    public void setConnectIndex(int i) {
        this.connectIndex = i;
    }

    public void setConnectionTimeoutMs(int i) {
        this.connTimeoutMs = i;
    }

    public void setMss(int i) {
        if (i > 0) {
            this.setMSS = i;
        }
    }

    public SessionInfo setMultiPathCompensateEnable(boolean z) {
        this.multiPathCompensateEnable = z;
        return this;
    }

    public SessionInfo setMultiPathParallelAddSpeedEnable(boolean z) {
        this.multiPathParallelAddSpeedEnable = z;
        return this;
    }

    public void setPubKeySeqNum(int i) {
        this.pubkey_seqnum = i;
    }

    public void setRecvRateBps(int i) {
        this.recvRateBps = i;
    }

    public SessionInfo setSessionCustomExtraCb(SessionCustomExtraCb sessionCustomExtraCb) {
        if (sessionCustomExtraCb != null) {
            this.sessionCustomExtraCb = sessionCustomExtraCb;
        }
        return this;
    }

    public SessionInfo setTryForceCellular(boolean z) {
        this.tryForceCellular = z;
        return this;
    }

    public void setTunnelInfos(ArrayList<StrategyInfo> arrayList) {
        if (arrayList == null || arrayList == Collections.EMPTY_LIST) {
            return;
        }
        this.tunnelInfoArrayList = new ArrayList<>(arrayList);
    }

    public void setXquicCongControl(int i) {
        this.cong_control = i;
    }

    @Deprecated
    public void setXquicLossDetect(boolean z) {
    }

    @Deprecated
    public void setXquicPacing(int i) {
    }
}
