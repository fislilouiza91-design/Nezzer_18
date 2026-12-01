package qm1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chatsetting.colortags.ColorTagInfo;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static List<ColorTagInfo> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844902438")) {
            return (List) iSurgeon.surgeon$dispatch("-844902438", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        ColorTagInfo colorTagInfo = new ColorTagInfo();
        colorTagInfo.setTagIconId(2131232595);
        colorTagInfo.setTagColor(Env.getApplication().getResources().getString(2131888068));
        colorTagInfo.setTagId("star-rd");
        colorTagInfo.setBackgroundId(2131234013);
        colorTagInfo.setCheck(false);
        colorTagInfo.setCheckIcon(2131232539);
        arrayList.add(colorTagInfo);
        ColorTagInfo colorTagInfo2 = new ColorTagInfo();
        colorTagInfo2.setTagIconId(2131232596);
        colorTagInfo2.setTagColor(Env.getApplication().getResources().getString(2131888069));
        colorTagInfo2.setTagId("star-yl");
        colorTagInfo2.setBackgroundId(2131234014);
        colorTagInfo2.setCheck(false);
        colorTagInfo2.setCheckIcon(2131232540);
        arrayList.add(colorTagInfo2);
        ColorTagInfo colorTagInfo3 = new ColorTagInfo();
        colorTagInfo3.setTagIconId(2131232592);
        colorTagInfo3.setTagColor(Env.getApplication().getResources().getString(2131888066));
        colorTagInfo3.setTagId("star-gn");
        colorTagInfo3.setBackgroundId(2131234011);
        colorTagInfo3.setCheck(false);
        colorTagInfo3.setCheckIcon(2131232537);
        arrayList.add(colorTagInfo3);
        ColorTagInfo colorTagInfo4 = new ColorTagInfo();
        colorTagInfo4.setTagIconId(2131232590);
        colorTagInfo4.setTagColor(Env.getApplication().getResources().getString(2131888064));
        colorTagInfo4.setTagId("star-bu");
        colorTagInfo4.setBackgroundId(2131234008);
        colorTagInfo4.setCheck(false);
        colorTagInfo4.setCheckIcon(2131232536);
        arrayList.add(colorTagInfo4);
        ColorTagInfo colorTagInfo5 = new ColorTagInfo();
        colorTagInfo5.setTagIconId(2131232594);
        colorTagInfo5.setTagColor(Env.getApplication().getResources().getString(2131888067));
        colorTagInfo5.setTagId("star-pl");
        colorTagInfo5.setBackgroundId(2131234012);
        colorTagInfo5.setCheck(false);
        colorTagInfo5.setCheckIcon(2131232538);
        arrayList.add(colorTagInfo5);
        ColorTagInfo colorTagInfo6 = new ColorTagInfo();
        colorTagInfo6.setTagIconId(2131232591);
        colorTagInfo6.setTagColor(Env.getApplication().getResources().getString(2131888065));
        colorTagInfo6.setTagId("star-empty");
        colorTagInfo6.setBackgroundId(2131234009);
        arrayList.add(colorTagInfo6);
        return arrayList;
    }
}
