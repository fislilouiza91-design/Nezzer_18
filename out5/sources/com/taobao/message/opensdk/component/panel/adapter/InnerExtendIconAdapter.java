package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.util.DisplayUtil;
import java.util.List;
import kp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InnerExtendIconAdapter extends ExtendPageAdapter.ExtendIconAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public InnerExtendIconAdapter(String str, String str2) {
        super(str, str2);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503710266") ? ((Integer) iSurgeon.surgeon$dispatch("-1503710266", new Object[]{this})).intValue() : this.mIconInfoList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1749003620") ? iSurgeon.surgeon$dispatch("1749003620", new Object[]{this, Integer.valueOf(i)}) : this.mIconInfoList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828625725")) {
            return ((Long) iSurgeon.surgeon$dispatch("828625725", new Object[]{this, Integer.valueOf(i)})).longValue();
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285241587")) {
            return (View) iSurgeon.surgeon$dispatch("1285241587", new Object[]{this, Integer.valueOf(i), view, viewGroup});
        }
        ExtendVO extendVO = this.mIconInfoList.get(i);
        a.p(this.accountId, this.conversationId, extendVO);
        if (view == null) {
            view = (ViewGroup) LayoutInflater.from(this.mContext).inflate(2131559146, (ViewGroup) null);
            view.setLayoutParams(new AbsListView.LayoutParams(DisplayUtil.dip2px(Env.getApplication(), 76.0f), -2));
        }
        ImageView imageView = (ImageView) view.findViewById(2131363883);
        TextView textView = (TextView) view.findViewById(2131366846);
        imageView.setImageResource(this.mIconInfoList.get(i).iconResId);
        ImageView imageView2 = (ImageView) view.findViewById(2131362724);
        if (extendVO.isShowNewIcon) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(4);
        }
        textView.setText(extendVO.title);
        return view;
    }

    public InnerExtendIconAdapter(List<ExtendVO> list, Context context, String str, String str2) {
        super(list, context, str, str2);
    }
}
