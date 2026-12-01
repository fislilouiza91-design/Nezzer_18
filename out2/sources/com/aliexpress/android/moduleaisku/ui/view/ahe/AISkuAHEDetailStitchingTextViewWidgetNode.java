package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAHEDetailStitchingTextViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXDETAILSTITCHINGTEXTVIEW_DETAILSTITCHINGTEXTVIEW = 8064575379604701527L;
    public static final long DXDETAILSTITCHINGTEXTVIEW_DICTTEXTLIST = 6160639064154513649L;
    public static final long DXDETAILSTITCHINGTEXTVIEW_SEPARATOR = 2224965791600290522L;
    public static final long DXDETAILSTITCHINGTEXTVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long DXDETAILSTITCHINGTEXTVIEW_TEXTLIST = 6751005188966745961L;
    public static final long DXDETAILSTITCHINGTEXTVIEW_TEXTSIZE = 6751005219504497256L;
    private JSONArray dictTextList;
    private String separator;
    private String textColor;
    private JSONArray textList;
    private int textSize;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1592694286") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1592694286", new Object[]{this, obj}) : new AISkuAHEDetailStitchingTextViewWidgetNode();
        }
    }

    @NonNull
    private SpannableStringBuilder getShownText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739854814")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-739854814", new Object[]{this});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.textList != null) {
            for (int i = 0; i < this.textList.size(); i++) {
                if ((this.textList.get(i) instanceof JSONObject) && ((JSONObject) this.textList.get(i)).get(AEDetailRichTextBannerItem.TYPE_TEXT) != null) {
                    try {
                        String string = ((JSONObject) this.textList.get(i)).get(AEDetailRichTextBannerItem.TYPE_TEXT).toString();
                        Object obj = ((JSONObject) this.textList.get(i)).get("extraInfo");
                        boolean booleanValue = obj != null ? ((JSONObject) obj).getBooleanValue("bold") : false;
                        if (i == 0) {
                            spannableStringBuilder.append((CharSequence) string);
                            if (booleanValue) {
                                spannableStringBuilder.setSpan(new StyleSpan(1), 0, string.length(), 17);
                            }
                        } else if (!TextUtils.isEmpty(this.separator)) {
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) this.separator).append((CharSequence) string);
                            if (booleanValue) {
                                int i2 = length + 1;
                                spannableStringBuilder.setSpan(new StyleSpan(1), i2, string.length() + i2, 17);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } else if (this.dictTextList != null) {
            for (int i3 = 0; i3 < this.dictTextList.size(); i3++) {
                if ((this.dictTextList.get(i3) instanceof JSONObject) && ((JSONObject) this.dictTextList.get(i3)).get("title") != null) {
                    try {
                        String string2 = ((JSONObject) this.dictTextList.get(i3)).get("title").toString();
                        String string3 = ((JSONObject) this.dictTextList.get(i3)).get("titleColor") != null ? ((JSONObject) this.dictTextList.get(i3)).get("titleColor").toString() : "#191919";
                        if (i3 == 0) {
                            spannableStringBuilder.append((CharSequence) string2);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(string3)), 0, spannableStringBuilder.length(), 17);
                        } else if (!TextUtils.isEmpty(this.separator)) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) this.separator).append((CharSequence) string2);
                            int i4 = length2 + 3;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(string3)), i4, string2.length() + i4, 17);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    private int measureTextViewHeight(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056533185")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2056533185", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        TextView textView = new TextView(getAHERuntimeContext().q());
        try {
            textView.setText(getShownText());
        } catch (Exception e) {
            e.printStackTrace();
        }
        textView.setTextSize(1, i);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredHeight();
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1173907575") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1173907575", new Object[]{this, obj}) : new AISkuAHEDetailStitchingTextViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393676053")) {
            iSurgeon.surgeon$dispatch("393676053", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657989053")) {
            iSurgeon.surgeon$dispatch("-657989053", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAHEDetailStitchingTextViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAHEDetailStitchingTextViewWidgetNode aISkuAHEDetailStitchingTextViewWidgetNode = (AISkuAHEDetailStitchingTextViewWidgetNode) aHEWidgetNode;
        this.separator = aISkuAHEDetailStitchingTextViewWidgetNode.separator;
        this.textColor = aISkuAHEDetailStitchingTextViewWidgetNode.textColor;
        this.textList = aISkuAHEDetailStitchingTextViewWidgetNode.textList;
        this.textSize = aISkuAHEDetailStitchingTextViewWidgetNode.textSize;
        this.dictTextList = aISkuAHEDetailStitchingTextViewWidgetNode.dictTextList;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-957529853") ? (View) iSurgeon.surgeon$dispatch("-957529853", new Object[]{this, context}) : new AppCompatTextView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118131452")) {
            iSurgeon.surgeon$dispatch("-2118131452", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            setMeasuredDimension(i, measureTextViewHeight(this.textSize, AHEWidgetNode.resolveSize(i, i)));
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930926761")) {
            iSurgeon.surgeon$dispatch("-1930926761", new Object[]{this, context, view});
            return;
        }
        try {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                int i = this.textSize;
                if (i > 0) {
                    textView.setTextSize(1, i);
                }
                if (!TextUtils.isEmpty(this.textColor)) {
                    textView.setTextColor(Color.parseColor(this.textColor));
                }
                textView.setText(getShownText());
            }
        } catch (Exception e) {
            TLog.loge("detail", "DXDetailStitchingTextViewWN", e.toString());
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887794034")) {
            iSurgeon.surgeon$dispatch("1887794034", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == 6751005219504497256L) {
            this.textSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656999808")) {
            iSurgeon.surgeon$dispatch("1656999808", new Object[]{this, Long.valueOf(j), jSONArray});
            return;
        }
        if (j == DXDETAILSTITCHINGTEXTVIEW_DICTTEXTLIST) {
            this.dictTextList = jSONArray;
        } else if (j == DXDETAILSTITCHINGTEXTVIEW_TEXTLIST) {
            this.textList = jSONArray;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464135567")) {
            iSurgeon.surgeon$dispatch("464135567", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == DXDETAILSTITCHINGTEXTVIEW_SEPARATOR) {
            this.separator = str;
        } else if (j == 5737767606580872653L) {
            this.textColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
