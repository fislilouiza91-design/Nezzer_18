package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAERichTextViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAERICHTEXTVIEW_AERICHTEXTVIEW = -6758978403987474342L;
    public static final long DXAERICHTEXTVIEW_AUTOSIZE = 1174195049226651996L;
    public static final long DXAERICHTEXTVIEW_ISBOLD = 9423384817756195L;
    public static final long DXAERICHTEXTVIEW_MAXLINES = 4685059187929305417L;
    public static final long DXAERICHTEXTVIEW_MAXWIDTH = 4685059378591825230L;
    public static final long DXAERICHTEXTVIEW_TEXT = 38178040921L;
    public static final long DXAERICHTEXTVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long DXAERICHTEXTVIEW_TEXTSIZE = 6751005219504497256L;
    private boolean autoSize;
    private boolean isBold;
    private AppCompatTextView mTextView;
    private String maxLines;
    private int maxWidth;
    private String text;
    private String textColor;
    private int textSize;

    @WidgetNode(id = AHEAERichTextViewWidgetNode.DXAERICHTEXTVIEW_AERICHTEXTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-240726354") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-240726354", new Object[]{this, obj}) : new AHEAERichTextViewWidgetNode();
        }
    }

    private int measureTextViewHeight(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700006879")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1700006879", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        TextView textView = new TextView(getAHERuntimeContext().q());
        try {
            if (this.maxWidth > 0 && !TextUtils.isEmpty(this.maxLines)) {
                textView.setWidth(this.maxWidth);
                textView.setMaxLines(Integer.parseInt(this.maxLines));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        textView.setText(Html.fromHtml(this.text));
        textView.setTextSize(1, i);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredHeight();
    }

    private int measureTextViewWidth(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052827812")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2052827812", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        TextView textView = new TextView(getAHERuntimeContext().q());
        textView.setText(Html.fromHtml(this.text));
        try {
            if (this.maxWidth > 0 && !TextUtils.isEmpty(this.maxLines)) {
                textView.setWidth(this.maxWidth);
                textView.setMaxLines(Integer.parseInt(this.maxLines));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        textView.setTextSize(1, i);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredWidth();
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1514357015") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1514357015", new Object[]{this, obj}) : new AHEAERichTextViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110012299")) {
            iSurgeon.surgeon$dispatch("-110012299", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578048739")) {
            iSurgeon.surgeon$dispatch("578048739", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAERichTextViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAERichTextViewWidgetNode aHEAERichTextViewWidgetNode = (AHEAERichTextViewWidgetNode) aHEWidgetNode;
        this.autoSize = aHEAERichTextViewWidgetNode.autoSize;
        this.isBold = aHEAERichTextViewWidgetNode.isBold;
        this.maxLines = aHEAERichTextViewWidgetNode.maxLines;
        this.maxWidth = aHEAERichTextViewWidgetNode.maxWidth;
        this.text = aHEAERichTextViewWidgetNode.text;
        this.textColor = aHEAERichTextViewWidgetNode.textColor;
        this.textSize = aHEAERichTextViewWidgetNode.textSize;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666514525")) {
            return (View) iSurgeon.surgeon$dispatch("-1666514525", new Object[]{this, context});
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        this.mTextView = appCompatTextView;
        return appCompatTextView;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869868636")) {
            iSurgeon.surgeon$dispatch("-1869868636", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            setMeasuredDimension(measureTextViewWidth(this.textSize, AHEWidgetNode.resolveSize(i, i)), measureTextViewHeight(this.textSize, AHEWidgetNode.resolveSize(i, i)));
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860352183")) {
            iSurgeon.surgeon$dispatch("1860352183", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        try {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                textView.setGravity(16);
                int i = this.textSize;
                if (i > 0) {
                    textView.setTextSize(1, i);
                }
                if (!TextUtils.isEmpty(this.textColor)) {
                    textView.setTextColor(Color.parseColor(this.textColor));
                }
                if (!TextUtils.isEmpty(this.text)) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        textView.setText(Html.fromHtml(this.text, 63, new k(textView), null));
                    } else {
                        Html.fromHtml(this.text, new k(textView), null);
                    }
                }
                if (!TextUtils.isEmpty(this.maxLines)) {
                    try {
                        textView.setMaxLines(Integer.parseInt(this.maxLines));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (!"true".equals(Boolean.valueOf(this.autoSize)) || Build.VERSION.SDK_INT < 26) {
                    return;
                }
                int i2 = this.textSize;
                if (i2 <= 0) {
                    i2 = 11;
                }
                textView.setAutoSizeTextTypeUniformWithConfiguration(3, i2, 1, 1);
            }
        } catch (Exception e2) {
            TLog.loge("detail", "DXDetailRichTextWidgetNode", e2.toString());
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927742482")) {
            iSurgeon.surgeon$dispatch("1927742482", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 1174195049226651996L) {
            this.autoSize = i != 0;
            return;
        }
        if (j == 9423384817756195L) {
            this.isBold = i != 0;
            return;
        }
        if (j == 4685059378591825230L) {
            this.maxWidth = i;
        } else if (j == 6751005219504497256L) {
            this.textSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222111279")) {
            iSurgeon.surgeon$dispatch("222111279", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 4685059187929305417L) {
            this.maxLines = str;
            return;
        }
        if (j == 38178040921L) {
            this.text = str;
        } else if (j == 5737767606580872653L) {
            this.textColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
