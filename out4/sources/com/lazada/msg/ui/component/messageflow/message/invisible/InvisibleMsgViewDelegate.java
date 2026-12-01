package com.lazada.msg.ui.component.messageflow.message.invisible;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.NetworkUtil;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.h;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class InvisibleMsgViewDelegate extends MsgViewDelegate<Object, h<Object>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;

    public static class InvisibleLayout extends ViewGroup {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public InvisibleLayout(Context context) {
            super(context);
            super.setVisibility(8);
        }

        @Override // android.view.ViewGroup
        public void addView(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1771870326")) {
                iSurgeon.surgeon$dispatch("-1771870326", new Object[]{this, view});
            }
        }

        @Override // android.view.View
        @SuppressLint({"MissingSuperCall"})
        public void draw(Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1244451955")) {
                iSurgeon.surgeon$dispatch("-1244451955", new Object[]{this, canvas});
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "409490145")) {
                iSurgeon.surgeon$dispatch("409490145", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            }
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1601912721")) {
                iSurgeon.surgeon$dispatch("-1601912721", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.view.ViewGroup
        public void addView(View view, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "906624185")) {
                iSurgeon.surgeon$dispatch("906624185", new Object[]{this, view, Integer.valueOf(i)});
            }
        }

        public InvisibleLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            super.setVisibility(8);
        }

        @Override // android.view.ViewGroup
        public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1508477564")) {
                iSurgeon.surgeon$dispatch("-1508477564", new Object[]{this, view, Integer.valueOf(i), layoutParams});
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewManager
        public void addView(View view, ViewGroup.LayoutParams layoutParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1655253331")) {
                iSurgeon.surgeon$dispatch("1655253331", new Object[]{this, view, layoutParams});
            }
        }

        public InvisibleLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            super.setVisibility(8);
        }

        public InvisibleLayout(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
            super.setVisibility(8);
        }
    }

    public final int getType(MessageVO<Object> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039537797")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2039537797", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue();
        }
        if (this.a == -1) {
            MsgViewDelegate.Host host = getHost();
            this.a = host != null ? host.allocateType() : NetworkUtil.UNAVAILABLE;
        }
        return this.a;
    }

    public final void handleBurnableMessage(h<Object> hVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545226857")) {
            iSurgeon.surgeon$dispatch("-1545226857", new Object[]{this, hVar, Boolean.valueOf(z)});
        }
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607158396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-607158396", new Object[]{this, messageVO})).booleanValue();
        }
        int i = messageVO.dataType;
        return i >= 90000 && i <= 99999;
    }

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85213514")) {
            iSurgeon.surgeon$dispatch("85213514", new Object[]{this, list});
        }
    }

    public final void onBindViewHolder(h<Object> hVar, MessageVO<Object> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667544871")) {
            iSurgeon.surgeon$dispatch("1667544871", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
        }
    }

    public final h<Object> onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423209933")) {
            return (h) iSurgeon.surgeon$dispatch("-1423209933", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        InvisibleLayout invisibleLayout = new InvisibleLayout(viewGroup.getContext());
        invisibleLayout.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        return new h<>(invisibleLayout, this);
    }
}
