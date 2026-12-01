package org.android.spdy;

import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StrategyInfo {
    private int seq;
    private StrategyStatus status;
    private String tunnelHost;
    private int tunnelPort;

    public enum StrategyStatus {
        UNUSED(0),
        SUCCESS(1),
        FAIL(2);

        private int strategyStatus;

        StrategyStatus(int i12) {
            this.strategyStatus = i12;
        }

        public int getStrategyStatusInt() {
            return this.strategyStatus;
        }

        public void setStrategyStatus(int i12) {
            this.strategyStatus = i12;
        }

        public static StrategyStatus valueOf(int i12) {
            if (i12 != 1) {
                return i12 != 2 ? UNUSED : FAIL;
            }
            return SUCCESS;
        }
    }

    public StrategyInfo(String str, int i12, int i13) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = 443;
        this.tunnelHost = str;
        if (i12 > 0) {
            this.tunnelPort = i12;
        }
        this.seq = i13 < 0 ? -i13 : i13;
    }

    public String getTunnelStrategyHost() {
        return this.tunnelHost;
    }

    public int getTunnelStrategyPort() {
        return this.tunnelPort;
    }

    public int getTunnelStrategySeq() {
        return this.seq;
    }

    public StrategyStatus getTunnelStrategyStatus() {
        return this.status;
    }

    public String infoToString() {
        return this.tunnelHost + BaseParamBuilder.DIVIDER + this.tunnelPort + BaseParamBuilder.DIVIDER + this.seq;
    }

    public void setStrategyStatus(int i12) {
        this.status.setStrategyStatus(i12);
    }

    public StrategyInfo(StrategyInfo strategyInfo) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = 443;
        if (strategyInfo != null) {
            this.tunnelHost = strategyInfo.tunnelHost;
            this.tunnelPort = strategyInfo.tunnelPort;
            this.seq = strategyInfo.seq;
            this.status = strategyInfo.status;
        }
    }
}
