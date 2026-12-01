package zf;

import androidx.room.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.room.o
    public final String createQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "425188589") ? (String) iSurgeon.surgeon$dispatch("425188589", new Object[]{this}) : "UPDATE AGOO_PUSH_MESSAGE_TABLE SET recall_status=? WHERE message_id = ?";
    }
}
