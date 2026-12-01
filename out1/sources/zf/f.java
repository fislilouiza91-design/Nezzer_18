package zf;

import androidx.room.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.room.o
    public final String createQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-600303410") ? (String) iSurgeon.surgeon$dispatch("-600303410", new Object[]{this}) : "DELETE FROM AGOO_PUSH_MESSAGE_TABLE WHERE recall_receive_time < ?";
    }
}
