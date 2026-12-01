package zf;

import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends androidx.room.e<AgooPushMessage> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.room.e
    public final void bind(o2.f fVar, AgooPushMessage agooPushMessage) {
        AgooPushMessage agooPushMessage2 = agooPushMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709965054")) {
            iSurgeon.surgeon$dispatch("709965054", new Object[]{this, fVar, agooPushMessage2});
        } else if (agooPushMessage2.getMessageId() == null) {
            fVar.b0(1);
        } else {
            fVar.M(1, agooPushMessage2.getMessageId());
        }
    }

    @Override // androidx.room.e, androidx.room.o
    public final String createQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "618187889") ? (String) iSurgeon.surgeon$dispatch("618187889", new Object[]{this}) : "DELETE FROM `agoo_push_message_table` WHERE `message_id` = ?";
    }
}
