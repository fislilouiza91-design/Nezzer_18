package sm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chattingReport.bean.RemoteExtendTool;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.opensdk.component.panel.adapter.ExtendPageAdapter;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.util.DisplayUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends ExtendPageAdapter.ExtendIconAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: sm1.a$a, reason: collision with other inner class name */
    public static class C0126a {
        public TextView a;
        public ImageView b;
        public MessageUrlImageView c;
        public TextView d;
        public ImageView e;
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1371594586") ? ((Integer) iSurgeon.surgeon$dispatch("1371594586", new Object[]{this})).intValue() : ((ExtendPageAdapter.ExtendIconAdapter) this).mIconInfoList.size();
    }

    public final Object getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513794992") ? iSurgeon.surgeon$dispatch("-513794992", new Object[]{this, Integer.valueOf(i)}) : ((ExtendPageAdapter.ExtendIconAdapter) this).mIconInfoList.get(i);
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962350127")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1962350127", new Object[]{this, Integer.valueOf(i)})).longValue();
        }
        return 0L;
    }

    public final View getView(int i, View view, ViewGroup viewGroup) {
        C0126a c0126a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897710047")) {
            return (View) iSurgeon.surgeon$dispatch("897710047", new Object[]{this, Integer.valueOf(i), view, viewGroup});
        }
        if (view == null) {
            view = (ViewGroup) LayoutInflater.from(((ExtendPageAdapter.ExtendIconAdapter) this).mContext).inflate(2131558876, (ViewGroup) null);
            view.setLayoutParams(new AbsListView.LayoutParams(((ExtendPageAdapter.ExtendIconAdapter) this).mPerItemWidth, DisplayUtil.dip2px(80.0f)));
            c0126a = new C0126a();
            view.setTag(c0126a);
            c0126a.a = (TextView) view.findViewById(2131363883);
            c0126a.b = (ImageView) view.findViewById(2131363868);
            c0126a.c = (MessageUrlImageView) view.findViewById(2131363874);
            c0126a.d = (TextView) view.findViewById(2131366846);
            c0126a.e = (ImageView) view.findViewById(2131362724);
        } else {
            c0126a = (C0126a) view.getTag();
        }
        ExtendVO extendVO = (ExtendVO) ((ExtendPageAdapter.ExtendIconAdapter) this).mIconInfoList.get(i);
        kp1.a.p(((ExtendPageAdapter.ExtendIconAdapter) this).accountId, ((ExtendPageAdapter.ExtendIconAdapter) this).conversationId, extendVO);
        if (!extendVO.isLocalData) {
            RemoteExtendTool remoteExtendTool = extendVO.remoteExtendTool;
            if (remoteExtendTool != null) {
                c0126a.b.setVisibility(8);
                c0126a.a.setVisibility(8);
                c0126a.c.setVisibility(0);
                c0126a.c.setTag(remoteExtendTool.icon);
                c0126a.c.setImageUrl(remoteExtendTool.icon);
                c0126a.c.setPlaceHoldImageResId(2131231537);
                c0126a.e.setVisibility(4);
                c0126a.d.setText(remoteExtendTool.title);
            }
            return view;
        }
        c0126a.c.setVisibility(8);
        c0126a.c.setTag(null);
        if (extendVO.iconResId > 0) {
            c0126a.b.setVisibility(0);
            c0126a.a.setVisibility(8);
            c0126a.b.setImageResource(extendVO.iconResId);
        } else {
            c0126a.b.setVisibility(8);
            c0126a.a.setVisibility(0);
            c0126a.a.setText(extendVO.iconId);
        }
        if (extendVO.isShowNewIcon) {
            c0126a.e.setVisibility(0);
        } else {
            c0126a.e.setVisibility(4);
        }
        c0126a.d.setText(extendVO.title);
        return view;
    }
}
