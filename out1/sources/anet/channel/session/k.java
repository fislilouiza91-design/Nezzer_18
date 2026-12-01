package anet.channel.session;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements Comparator<SessionRaceManager.ScoreRecord> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(SessionRaceManager.ScoreRecord scoreRecord, SessionRaceManager.ScoreRecord scoreRecord2) {
        SessionRaceManager.ScoreRecord scoreRecord3 = scoreRecord;
        SessionRaceManager.ScoreRecord scoreRecord4 = scoreRecord2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323216034") ? ((Integer) iSurgeon.surgeon$dispatch("-1323216034", new Object[]{this, scoreRecord3, scoreRecord4})).intValue() : Long.compare(scoreRecord4.timestamp, scoreRecord3.timestamp);
    }
}
