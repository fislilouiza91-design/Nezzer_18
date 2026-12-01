package zf;

import androidx.room.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.room.o
    public final String createQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625795409") ? (String) iSurgeon.surgeon$dispatch("-1625795409", new Object[]{this}) : "UPDATE AGOO_PUSH_MESSAGE_TABLE set recall_notify_id=? WHERE message_id=?";
    }
}
