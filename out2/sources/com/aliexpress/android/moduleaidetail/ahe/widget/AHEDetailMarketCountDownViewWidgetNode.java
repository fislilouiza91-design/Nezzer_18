package com.aliexpress.android.moduleaidetail.ahe.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.TLog;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDetailMarketCountDownViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEDETAILMARKETCOUNTDOWNVIEW_DETAILMARKETCOUNTDOWNVIEW = 3874461104183013388L;
    public static final long DXDETAILMARKETCOUNTDOWNVIEW_COLOR = 17177074245540L;
    public static final long DXDETAILMARKETCOUNTDOWNVIEW_END = 518607882;
    public static final long DXDETAILMARKETCOUNTDOWNVIEW_LABEL = 18464863811493L;
    public static final long DXDETAILMARKETCOUNTDOWNVIEW_SHOWCOUNTDOWN = -7569987237275810417L;
    public static final long DXDETAILMARKETCOUNTDOWNVIEW_SLOAGNIMG = 6337357370369546410L;
    private String color;
    private long end;
    private String label;
    private boolean showCountdown;
    private String sloagnImg;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1509809313") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1509809313", new Object[]{this, obj}) : new AHEDetailMarketCountDownViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1705709046") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1705709046", new Object[]{this, obj}) : new AHEDetailMarketCountDownViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735210786")) {
            iSurgeon.surgeon$dispatch("1735210786", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332552470")) {
            iSurgeon.surgeon$dispatch("332552470", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEDetailMarketCountDownViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEDetailMarketCountDownViewWidgetNode aHEDetailMarketCountDownViewWidgetNode = (AHEDetailMarketCountDownViewWidgetNode) aHEWidgetNode;
        this.color = aHEDetailMarketCountDownViewWidgetNode.color;
        this.end = aHEDetailMarketCountDownViewWidgetNode.end;
        this.label = aHEDetailMarketCountDownViewWidgetNode.label;
        this.showCountdown = aHEDetailMarketCountDownViewWidgetNode.showCountdown;
        this.sloagnImg = aHEDetailMarketCountDownViewWidgetNode.sloagnImg;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194124118") ? (View) iSurgeon.surgeon$dispatch("194124118", new Object[]{this, context}) : new DetailCountDownView3(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460297769")) {
            iSurgeon.surgeon$dispatch("-460297769", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589392028")) {
            iSurgeon.surgeon$dispatch("-589392028", new Object[]{this, context, view});
            return;
        }
        try {
            if (view instanceof DetailCountDownView3) {
                ((DetailCountDownView3) view).startCountDown(this.label, 0L, this.end, b.c(), Color.parseColor(this.color), Boolean.valueOf(this.showCountdown), 12.0f);
            }
        } catch (Throwable th) {
            TLog.loge("MarketCountDownViewWN", th.toString());
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1833600699")) {
            iSurgeon.surgeon$dispatch("-1833600699", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == -7569987237275810417L) {
            this.showCountdown = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346640215")) {
            iSurgeon.surgeon$dispatch("1346640215", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == 518607882) {
            this.end = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531444254")) {
            iSurgeon.surgeon$dispatch("-1531444254", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 17177074245540L) {
            this.color = str;
            return;
        }
        if (j == 18464863811493L) {
            this.label = str;
        } else if (j == 6337357370369546410L) {
            this.sloagnImg = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
