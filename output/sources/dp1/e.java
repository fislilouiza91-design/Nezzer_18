package dp1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements gn1.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.f
    public final Drawable b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "691623970") ? (Drawable) iSurgeon.surgeon$dispatch("691623970", new Object[]{this, context}) : Env.getApplication().getResources().getDrawable(2131231548);
    }

    @Override // gn1.f
    public final Drawable g(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1860106591") ? (Drawable) iSurgeon.surgeon$dispatch("1860106591", new Object[]{this, context}) : Env.getApplication().getResources().getDrawable(2131231552);
    }

    @Override // gn1.f
    public final int h(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "462968081") ? ((Integer) iSurgeon.surgeon$dispatch("462968081", new Object[]{this, context})).intValue() : Env.getApplication().getResources().getColor(2131100385);
    }
}
