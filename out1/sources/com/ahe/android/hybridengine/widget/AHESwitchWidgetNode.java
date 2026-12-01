package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeSwitch;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHESwitchWidgetNode extends AHEWidgetNode implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_SWITCH_OFFCOLOR = 5279668588453924930L;
    public static final long AHE_SWITCH_ONCOLOR = 5176469557014791523L;
    public static final long AHE_SWITCH_SWITCHON = 6477083193262386775L;
    public static final int OFF = 0;
    public static final int ON = 1;
    private static int TAG_SWITCH_OFF_COLOR = 2131362116;
    private static int TAG_SWITCH_ON_COLOR = 2131362117;
    protected int switchOn;
    private int onColor = -2948324;
    private int offColor = -1710619;
    protected boolean isInitSwitchState = false;

    @WidgetNode(id = 8090027633104832023L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1564021587") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1564021587", new Object[]{this, obj}) : new AHESwitchWidgetNode();
        }
    }

    public class a implements CompoundButton.OnCheckedChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1347450852")) {
                iSurgeon.surgeon$dispatch("1347450852", new Object[]{this, compoundButton, Boolean.valueOf(z10)});
                return;
            }
            AHESwitchWidgetNode aHESwitchWidgetNode = AHESwitchWidgetNode.this;
            if (aHESwitchWidgetNode.isInitSwitchState) {
                return;
            }
            p4.b bVar = new p4.b(5288679823228297259L);
            bVar.h("onSwitch");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", (Object) String.valueOf(z10));
            bVar.i(jSONObject);
            aHESwitchWidgetNode.postEvent(bVar);
        }
    }

    public AHESwitchWidgetNode() {
        this.accessibility = 1;
    }

    private StateListDrawable getSelector(Drawable drawable, Drawable drawable2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901999380") ? (StateListDrawable) iSurgeon.surgeon$dispatch("-1901999380", new Object[]{this, drawable, drawable2}) : o6.b.b(drawable, drawable2, o6.b.f15036a);
    }

    private GradientDrawable getThumbDrawable(Context context, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1778800725") ? (GradientDrawable) iSurgeon.surgeon$dispatch("-1778800725", new Object[]{this, context, Integer.valueOf(i10)}) : o6.b.c((int) o.b(context, 1, 2.0f), i10 / 2, -1, i10, i10);
    }

    private GradientDrawable getTrackDrawable(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "397841115") ? (GradientDrawable) iSurgeon.surgeon$dispatch("397841115", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)}) : o6.b.c(0, i11 / 2, i10, i11, i11);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1887632060") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1887632060", new Object[]{this, obj}) : new AHESwitchWidgetNode();
    }

    public int getOffColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-273833711") ? ((Integer) iSurgeon.surgeon$dispatch("-273833711", new Object[]{this})).intValue() : this.offColor;
    }

    public int getOnColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2016390951") ? ((Integer) iSurgeon.surgeon$dispatch("2016390951", new Object[]{this})).intValue() : this.onColor;
    }

    public int getSwitchOn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1750800462") ? ((Integer) iSurgeon.surgeon$dispatch("-1750800462", new Object[]{this})).intValue() : this.switchOn;
    }

    public boolean isInitSwitchState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "598749417") ? ((Boolean) iSurgeon.surgeon$dispatch("598749417", new Object[]{this})).booleanValue() : this.isInitSwitchState;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927140304")) {
            iSurgeon.surgeon$dispatch("-1927140304", new Object[]{this, context, view, Long.valueOf(j10)});
        } else if (view != null && (view instanceof AHENativeSwitch) && j10 == 5288679823228297259L) {
            ((AHENativeSwitch) view).setOnCheckedChangeListener(new a());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285450568")) {
            iSurgeon.surgeon$dispatch("285450568", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHESwitchWidgetNode) {
            AHESwitchWidgetNode aHESwitchWidgetNode = (AHESwitchWidgetNode) aHEWidgetNode;
            this.switchOn = aHESwitchWidgetNode.switchOn;
            this.offColor = aHESwitchWidgetNode.offColor;
            this.onColor = aHESwitchWidgetNode.onColor;
            this.isInitSwitchState = aHESwitchWidgetNode.isInitSwitchState;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-201110904") ? (View) iSurgeon.surgeon$dispatch("-201110904", new Object[]{this, context}) : new AHENativeSwitch(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684431351")) {
            iSurgeon.surgeon$dispatch("-1684431351", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        setMeasuredDimension(iA == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i10) : 0, iA2 == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i11) : 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43224178")) {
            iSurgeon.surgeon$dispatch("43224178", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof AHENativeSwitch)) {
            return;
        }
        AHENativeSwitch aHENativeSwitch = (AHENativeSwitch) view;
        aHENativeSwitch.setClickable(true);
        aHENativeSwitch.setTextOn(CodeInputView.EMPTY_TEXT);
        aHENativeSwitch.setTextOff(CodeInputView.EMPTY_TEXT);
        aHENativeSwitch.setShowText(false);
        aHENativeSwitch.setThumbTextPadding(0);
        aHENativeSwitch.setSplitTrack(false);
        setBackground(context, aHENativeSwitch, getMeasuredHeight());
        this.isInitSwitchState = true;
        aHENativeSwitch.setChecked(this.switchOn == 1);
        this.isInitSwitchState = false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212360055")) {
            iSurgeon.surgeon$dispatch("212360055", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (5176469557014791523L == j10) {
            this.onColor = i10;
            return;
        }
        if (5279668588453924930L == j10) {
            this.offColor = i10;
        } else if (AHE_SWITCH_SWITCHON == j10) {
            this.switchOn = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void setBackground(Context context, AHENativeSwitch aHENativeSwitch, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986650749")) {
            iSurgeon.surgeon$dispatch("-986650749", new Object[]{this, context, aHENativeSwitch, Integer.valueOf(i10)});
            return;
        }
        Object tag = aHENativeSwitch.getTag(TAG_SWITCH_ON_COLOR);
        Object tag2 = aHENativeSwitch.getTag(TAG_SWITCH_OFF_COLOR);
        if (tag == null || tag2 == null || ((Integer) tag).intValue() != this.onColor || ((Integer) tag2).intValue() != this.offColor) {
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("onColor", 1, this.onColor);
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("offColor", 1, this.offColor);
            GradientDrawable thumbDrawable = getThumbDrawable(context, i10);
            aHENativeSwitch.setTrackDrawable(getSelector(getTrackDrawable(iTryFetchDarkModeColor, i10), getTrackDrawable(iTryFetchDarkModeColor2, i10)));
            aHENativeSwitch.setThumbDrawable(thumbDrawable);
            aHENativeSwitch.setTag(TAG_SWITCH_ON_COLOR, Integer.valueOf(iTryFetchDarkModeColor));
            aHENativeSwitch.setTag(TAG_SWITCH_OFF_COLOR, Integer.valueOf(iTryFetchDarkModeColor2));
        }
    }

    public void setInitSwitchState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267248093")) {
            iSurgeon.surgeon$dispatch("267248093", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isInitSwitchState = z10;
        }
    }

    public void setOffColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011871921")) {
            iSurgeon.surgeon$dispatch("1011871921", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.offColor = i10;
        }
    }

    public void setOnColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606870979")) {
            iSurgeon.surgeon$dispatch("606870979", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.onColor = i10;
        }
    }

    public void setSwitchOn(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824424400")) {
            iSurgeon.surgeon$dispatch("-1824424400", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.switchOn = i10;
        }
    }
}
