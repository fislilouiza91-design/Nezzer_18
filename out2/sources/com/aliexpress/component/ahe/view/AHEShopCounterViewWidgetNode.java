package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.widgets.ShopCounterView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEShopCounterViewWidgetNode extends AHEWidgetNode implements ShopCounterView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHESHOPCOUNTERVIEW_MAXLIMITTIP = -7948220084423521155L;
    public static final long AHESHOPCOUNTERVIEW_MINUSEDITABLE = 8196390347365161299L;
    public static final long AHESHOPCOUNTERVIEW_ONDELETEEVENT = -1448895331283422401L;
    public static final long AHESHOPCOUNTERVIEW_ONQUANTITYCHANGED = 2568679406799352311L;
    public static final long AHESHOPCOUNTERVIEW_PLUSEDITABLE = -7170207808494609174L;
    public static final long AHESHOPCOUNTERVIEW_QUANTITY = 5885795224709947015L;
    public static final long AHESHOPCOUNTERVIEW_QUANTITYEDITABLE = -7257362703109358167L;
    public static final long AHESHOPCOUNTERVIEW_QUANTITYMAX = -7522562048236222032L;
    public static final long AHESHOPCOUNTERVIEW_QUANTITYMIN = -7522562048232029778L;
    public static final long AHESHOPCOUNTERVIEW_STROKECOLOR = 1904134416384250786L;
    public static final long AHESHOPCOUNTERVIEW_STROKEWIDTH = 1904312980655574691L;
    public static final long AHE_WIDGET_SHOPCOUNTERVIEW = 2074249190213197348L;
    private boolean plusEditable = true;
    private boolean minusEditable = true;
    private int quantityMax = 1;
    private boolean quantityEditable = true;
    private String maxLimitTip = InitSecurityBridge.BLANK_STRING;
    private int quantityMin = 1;
    private int quantity = 1;
    private String quantityString = InitSecurityBridge.BLANK_STRING;
    private int strokeColor = Color.parseColor("#EBEBEB");
    private int strokeWidth = 1;
    private Paint textPaint = new Paint(1);
    private Rect textBounds = new Rect();
    private int numberMinWidth = com.aliexpress.service.utils.a.a(AHEngine.p(), 21.0f);
    private int buttonWidth = com.aliexpress.service.utils.a.a(AHEngine.p(), 24.0f);

    @WidgetNode(id = AHEShopCounterViewWidgetNode.AHE_WIDGET_SHOPCOUNTERVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "706083037") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("706083037", new Object[]{this, obj}) : new AHEShopCounterViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1174080070") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1174080070", new Object[]{this, obj}) : new AHEShopCounterViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333168542")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1333168542", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == AHESHOPCOUNTERVIEW_QUANTITY || j == AHESHOPCOUNTERVIEW_MINUSEDITABLE || j == AHESHOPCOUNTERVIEW_PLUSEDITABLE || j == AHESHOPCOUNTERVIEW_QUANTITYMIN || j == AHESHOPCOUNTERVIEW_QUANTITYMAX || j == AHESHOPCOUNTERVIEW_QUANTITYEDITABLE) {
            return 1;
        }
        if (j == AHESHOPCOUNTERVIEW_STROKECOLOR) {
            return 0;
        }
        if (j == AHESHOPCOUNTERVIEW_STROKEWIDTH) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139738577")) {
            return (String) iSurgeon.surgeon$dispatch("-1139738577", new Object[]{this, Long.valueOf(j)});
        }
        return j == AHESHOPCOUNTERVIEW_MAXLIMITTIP ? InitSecurityBridge.BLANK_STRING : super.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90820762")) {
            iSurgeon.surgeon$dispatch("-90820762", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082477138")) {
            iSurgeon.surgeon$dispatch("1082477138", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEShopCounterViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEShopCounterViewWidgetNode aHEShopCounterViewWidgetNode = (AHEShopCounterViewWidgetNode) aHEWidgetNode;
        this.plusEditable = aHEShopCounterViewWidgetNode.plusEditable;
        this.minusEditable = aHEShopCounterViewWidgetNode.minusEditable;
        this.quantityMax = aHEShopCounterViewWidgetNode.quantityMax;
        this.quantityEditable = aHEShopCounterViewWidgetNode.quantityEditable;
        this.maxLimitTip = aHEShopCounterViewWidgetNode.maxLimitTip;
        this.quantityMin = aHEShopCounterViewWidgetNode.quantityMin;
        this.quantity = aHEShopCounterViewWidgetNode.quantity;
        this.quantityString = aHEShopCounterViewWidgetNode.quantityString;
        this.strokeColor = aHEShopCounterViewWidgetNode.strokeColor;
        this.strokeWidth = aHEShopCounterViewWidgetNode.strokeWidth;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-418969454") ? (View) iSurgeon.surgeon$dispatch("-418969454", new Object[]{this, context}) : new ShopCounterView(context);
    }

    @Override // com.aliexpress.component.ahe.view.widgets.ShopCounterView.b
    public void onDelete() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325440078")) {
            iSurgeon.surgeon$dispatch("1325440078", new Object[]{this});
        } else {
            postEvent(new p4.c(AHESHOPCOUNTERVIEW_ONDELETEEVENT));
        }
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109493485")) {
            iSurgeon.surgeon$dispatch("-109493485", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        Paint paint = this.textPaint;
        String str = this.quantityString;
        paint.getTextBounds(str, 0, str.length(), this.textBounds);
        setMeasuredDimension(AHEWidgetNode.resolveSize((this.buttonWidth * 2) + Math.max(com.aliexpress.service.utils.a.a(AHEngine.p(), 8.0f) + this.textBounds.width(), this.numberMinWidth), i), AHEWidgetNode.resolveSize(com.aliexpress.service.utils.a.a(AHEngine.p(), 24.0f), i2));
    }

    @Override // com.aliexpress.component.ahe.view.widgets.ShopCounterView.b
    public void onQuantityChanged(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861795387")) {
            iSurgeon.surgeon$dispatch("-861795387", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        p4.b bVar = new p4.b(AHESHOPCOUNTERVIEW_ONQUANTITYCHANGED);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("quantity", Integer.valueOf(i));
        jSONObject.put("mode", str);
        bVar.i(jSONObject);
        bVar.h("onQuantityChanged");
        postEvent(bVar);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879543720")) {
            iSurgeon.surgeon$dispatch("1879543720", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view != null && (view instanceof ShopCounterView) && com.aliexpress.service.utils.u.b()) {
            ShopCounterView shopCounterView = (ShopCounterView) view;
            shopCounterView.setBorderColor(this.strokeColor);
            shopCounterView.setBorderWidth(this.strokeWidth);
            shopCounterView.setQuantity(this.quantity);
            shopCounterView.setMinusEditable(this.minusEditable);
            shopCounterView.setPlusEditable(this.plusEditable);
            shopCounterView.setMinMaxQuantity(this.quantityMin, this.quantityMax);
            shopCounterView.setMaxLimitTip(this.maxLimitTip);
            shopCounterView.setQuantityListener(this);
            this.textPaint.setTextScaleX(com.aliexpress.service.utils.a.a(AHEngine.p(), 12.0f));
            this.textPaint.setTextAlign(Paint.Align.CENTER);
            this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29316737")) {
            iSurgeon.surgeon$dispatch("29316737", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_QUANTITY) {
            this.quantity = i;
            this.quantityString = String.valueOf(i);
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_MINUSEDITABLE) {
            this.minusEditable = i != 0;
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_PLUSEDITABLE) {
            this.plusEditable = i != 0;
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_QUANTITYMIN) {
            this.quantityMin = i;
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_QUANTITYMAX) {
            this.quantityMax = i;
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_QUANTITYEDITABLE) {
            this.quantityEditable = i != 0;
            return;
        }
        if (j == AHESHOPCOUNTERVIEW_STROKECOLOR) {
            this.strokeColor = i;
        } else if (j == AHESHOPCOUNTERVIEW_STROKEWIDTH) {
            this.strokeWidth = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889907998")) {
            iSurgeon.surgeon$dispatch("889907998", new Object[]{this, Long.valueOf(j), str});
        } else if (j == AHESHOPCOUNTERVIEW_MAXLIMITTIP) {
            this.maxLimitTip = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
