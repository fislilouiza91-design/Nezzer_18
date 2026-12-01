package com.lazada.msg.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SearchTitleBar extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public LinearLayout mBtnBack;
    public TextView mBtnCancel;
    public ImageView mBtnClear;
    public Context mContext;
    public EditText mEditText;

    public SearchTitleBar(Context context) {
        this(context, null);
    }

    public SearchTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchTitleBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mContext = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944765323")) {
            iSurgeon.surgeon$dispatch("1944765323", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(this.mContext).inflate(2131560616, this);
        this.mEditText = (EditText) viewInflate.findViewById(2131366856);
        this.mBtnBack = (LinearLayout) viewInflate.findViewById(2131366853);
        this.mBtnClear = (ImageView) viewInflate.findViewById(2131366855);
        this.mBtnCancel = (TextView) viewInflate.findViewById(2131366854);
    }
}
