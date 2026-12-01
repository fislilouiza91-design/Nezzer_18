package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEMessageContentView extends AHEContentView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHEMessageContentView(@NonNull Context context) {
        super(context);
    }

    public void setMessage(@NonNull MessageVO<?> messageVO, int i, @NonNull BizType bizType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107156647")) {
            iSurgeon.surgeon$dispatch("2107156647", new Object[]{this, messageVO, Integer.valueOf(i), bizType});
            return;
        }
        String str = messageVO.type;
        if (this.rootView == 0 || this.templateItem == 0) {
            return;
        }
        setData(nn1.b.b(messageVO, getContext(), str, bizType), i);
    }

    public AHEMessageContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public AHEMessageContentView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEMessageContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
