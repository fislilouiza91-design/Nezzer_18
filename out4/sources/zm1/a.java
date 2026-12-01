package zm1;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.e0;
import com.taobao.message.opensdk.component.msgflow.QueryMsgExtraResp;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = 0;
    public long b = 0;
    public long c = -1;

    public final boolean a(List<MessageVO> list, int i, @Nullable QueryMsgExtraResp queryMsgExtraResp) {
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321090672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("321090672", new Object[]{this, list, Integer.valueOf(i), queryMsgExtraResp})).booleanValue();
        }
        if (e0.a()) {
            if (queryMsgExtraResp == null) {
                this.a = list.size();
                return false;
            }
            boolean zHasMore = queryMsgExtraResp.hasMore();
            long jCursorTime = queryMsgExtraResp.cursorTime();
            if (!queryMsgExtraResp.isOnlyFromLocal()) {
                if (jCursorTime == this.c) {
                    this.a = list.size();
                    return false;
                }
                this.c = jCursorTime;
            }
            if (list == null || list.isEmpty()) {
                this.a = 0;
                return zHasMore;
            }
            int size = list.size();
            int i3 = this.a;
            if (size <= i3) {
                this.a = size;
                return zHasMore;
            }
            int i4 = size - i3;
            this.a = size;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                MessageVO messageVO = list.get(i6);
                if (messageVO != null && ((messageVO.status == 3 && messageVO.time < this.b) || ((i2 = messageVO.dataType) >= 90000 && i2 <= 99999))) {
                    i5++;
                }
            }
            if (zHasMore && i5 == i4) {
                return true;
            }
        }
        return false;
    }

    public final void b(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667246477")) {
            iSurgeon.surgeon$dispatch("-1667246477", new Object[]{this, Long.valueOf(j)});
        } else {
            this.b = j;
        }
    }
}
