package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EmojiPageAdapter extends ExpressionSimpleAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Context mContext;

    public EmojiPageAdapter(Context context, @NonNull List<ExpressionInfo> list) {
        super(context, list);
        this.mContext = context;
    }

    @Override // com.taobao.message.opensdk.component.panel.adapter.ExpressionSimpleAdapter
    public ExpressionSimpleAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-48269566") ? (ExpressionSimpleAdapter.ViewHolder) iSurgeon.surgeon$dispatch("-48269566", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new ExpressionSimpleAdapter.ViewHolder(LayoutInflater.from(this.mContext).inflate(2131560110, viewGroup, false));
    }
}
