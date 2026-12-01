package zm1;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageVO a;
    public final /* synthetic */ e b;

    public d(e eVar, MessageVO messageVO) {
        this.b = eVar;
        this.a = messageVO;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857864520")) {
            iSurgeon.surgeon$dispatch("1857864520", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        e eVar = this.b;
        MessageVO messageVO = this.a;
        if (i == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((MessageDO) messageVO.tag);
            eVar.b.sendMessage(arrayList, 1);
        } else if (i == 1) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(((MessageDO) messageVO.tag).messageCode);
            eVar.b.removeMessages(arrayList2);
        }
    }
}
