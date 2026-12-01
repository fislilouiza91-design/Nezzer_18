package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ConnHistoryItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int BAN_THRESHOLD = 3;
    private static final int BAN_TIME = 300000;
    private static final long UPDATE_INTERVAL = 10000;
    private static final long VALID_PERIOD = 86400000;
    private static final long serialVersionUID = -2593797919671129367L;
    byte history = 0;
    long lastSuccess = 0;
    long lastFail = 0;
    long lastCompeteSUpdateTime = 0;
    double competeScore = -1.0d;

    public void clearCompeteScoreIfNeed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347659656")) {
            iSurgeon.surgeon$dispatch("-1347659656", new Object[]{this});
        } else {
            if (this.competeScore <= 0.0d || !isCompeteScoreExpire()) {
                return;
            }
            this.competeScore = -1.0d;
        }
    }

    public int countFail() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874927081")) {
            return ((Integer) iSurgeon.surgeon$dispatch("874927081", new Object[]{this})).intValue();
        }
        for (int i11 = this.history & 255; i11 > 0; i11 >>= 1) {
            i10 += i11 & 1;
        }
        return i10;
    }

    public double getCompeteScore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303865712") ? ((Double) iSurgeon.surgeon$dispatch("-303865712", new Object[]{this})).doubleValue() : this.competeScore;
    }

    public boolean isCompeteScoreExpire() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756485975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("756485975", new Object[]{this})).booleanValue();
        }
        return this.lastCompeteSUpdateTime != 0 && System.currentTimeMillis() - this.lastCompeteSUpdateTime > 86400000;
    }

    public boolean isExpire() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58133954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("58133954", new Object[]{this})).booleanValue();
        }
        long j10 = this.lastSuccess;
        long j11 = this.lastFail;
        if (j10 <= j11) {
            j10 = j11;
        }
        return j10 != 0 && System.currentTimeMillis() - j10 > 86400000;
    }

    public boolean latestFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874467994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1874467994", new Object[]{this})).booleanValue();
        }
        return (this.history & 1) == 1;
    }

    public boolean shouldBan() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346263797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1346263797", new Object[]{this})).booleanValue();
        }
        return countFail() >= 3 && System.currentTimeMillis() - this.lastFail <= 300000;
    }

    public void update(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351271478")) {
            iSurgeon.surgeon$dispatch("351271478", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - (z10 ? this.lastSuccess : this.lastFail) > 10000) {
            this.history = (byte) ((1 ^ (z10 ? 1 : 0)) | (this.history << 1));
            if (z10) {
                this.lastSuccess = jCurrentTimeMillis;
            } else {
                this.lastFail = jCurrentTimeMillis;
            }
        }
    }

    public void updateCompeteScore(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543862677")) {
            iSurgeon.surgeon$dispatch("-1543862677", new Object[]{this, Double.valueOf(d10)});
        } else if (d10 > 0.0d) {
            this.competeScore = d10;
            this.lastCompeteSUpdateTime = System.currentTimeMillis();
        }
    }
}
