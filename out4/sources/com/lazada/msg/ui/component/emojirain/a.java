package com.lazada.msg.ui.component.emojirain;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.util.BitmapUtil;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements IPhenixListener<SuccPhenixEvent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public a(c cVar, int i) {
        this.b = cVar;
        this.a = i;
    }

    public final boolean onHappen(PhenixEvent phenixEvent) {
        Bitmap bitmap;
        SuccPhenixEvent succPhenixEvent = (SuccPhenixEvent) phenixEvent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090602843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2090602843", new Object[]{this, succPhenixEvent})).booleanValue();
        }
        if (succPhenixEvent.getDrawable() != null && !succPhenixEvent.isIntermediate() && (bitmap = succPhenixEvent.getDrawable().getBitmap()) != null) {
            c cVar = this.b;
            ArrayList arrayList = cVar.a;
            int i = this.a;
            if (((EmojiRainConfigInfo) arrayList.get(i)).getBitmaps() == null) {
                ((EmojiRainConfigInfo) cVar.a.get(i)).setBitmaps(new ArrayList());
            }
            ((EmojiRainConfigInfo) cVar.a.get(i)).getBitmaps().add(BitmapUtil.zoomBitmap(bitmap, DisplayUtil.dip2px(15.0f), DisplayUtil.dip2px(15.0f)));
        }
        return true;
    }
}
