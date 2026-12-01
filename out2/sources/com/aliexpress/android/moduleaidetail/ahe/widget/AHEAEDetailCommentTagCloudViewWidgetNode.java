package com.aliexpress.android.moduleaidetail.ahe.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.feedback.service.pojo.EvaluationImpression;
import com.aliexpress.service.utils.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEDetailCommentTagCloudViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_AEDETAILCOMMENTTAGCLOUDVIEW = 5177670678334759797L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_ISBOLD = 9423384817756195L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_PRODUCTID = -619016291716490057L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBACKGROUNDCOLOR = -3490278586632980147L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBORDERCOLOR = 8887628129868146087L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBORDERWIDTH = 8889056034009503912L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGCORNERRADIUS = 156018954298829084L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGSDATA = 6746346130533660497L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long AHEAEDETAILCOMMENTTAGCLOUDVIEW_TEXTSIZE = 6751005219504497256L;
    private int hoziSpace;
    private String productId;
    private int tagHeight;
    private int tagInnerHorizPadding;
    private DXImpressionTagsView tagView;
    private JSONArray tagsdata;
    private TextPaint textPaint;
    private int verticalSpace;
    private boolean isBold = false;
    private int tagBackgroundColor = Color.parseColor("#F4F4F4");
    private int tagBorderColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    private double tagBorderWidth = 0.0d;
    private int tagCornerRadius = a.a(com.aidc.immortal.a.a, 2.0f);
    private int textColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    private int textSize = a.a(com.aidc.immortal.a.a, 12.0f);
    private int maxLine = 2;
    private int canShowItemCount = 0;
    private final Set<Integer> ignoreIndex = new HashSet(2);

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1597234430") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1597234430", new Object[]{this, obj}) : new AHEAEDetailCommentTagCloudViewWidgetNode();
        }
    }

    public AHEAEDetailCommentTagCloudViewWidgetNode() {
        int dimensionPixelOffset = com.aidc.immortal.a.a.getResources().getDimensionPixelOffset(2131165681);
        this.hoziSpace = dimensionPixelOffset;
        this.verticalSpace = dimensionPixelOffset;
        this.tagInnerHorizPadding = com.aidc.immortal.a.a.getResources().getDimensionPixelOffset(2131165680);
        this.tagHeight = com.aidc.immortal.a.a.getResources().getDimensionPixelOffset(2131165679);
        this.textPaint = new TextPaint();
    }

    private float measureSingleTagWith(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923139225")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1923139225", new Object[]{this, jSONObject})).floatValue();
        }
        return this.textPaint.measureText(jSONObject.getString("content") + " (" + jSONObject.getString("num") + ")");
    }

    private void setTagViewData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498531692")) {
            iSurgeon.surgeon$dispatch("498531692", new Object[]{this});
            return;
        }
        if (this.tagsdata == null || this.tagView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Math.min(this.tagsdata.size(), this.ignoreIndex.size() + this.canShowItemCount); i++) {
            if (!this.ignoreIndex.contains(Integer.valueOf(i))) {
                JSONObject jSONObject = this.tagsdata.getJSONObject(i);
                this.productId = jSONObject.getString("productId");
                try {
                    DXImpressionTagsView.b bVarA = DXImpressionTagsView.b.d.a((EvaluationImpression) JSON.parseObject(jSONObject.toString(), EvaluationImpression.class));
                    if (bVarA != null) {
                        arrayList.add(bVarA);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        this.tagView.setDataWithTagAttr(arrayList, this.productId, new DXImpressionTagsView.c(this.isBold, this.tagBackgroundColor, this.tagBorderColor, this.tagBorderWidth, this.tagCornerRadius, this.textColor, this.textSize));
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161732245") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-161732245", new Object[]{this, obj}) : new AHEAEDetailCommentTagCloudViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050495071")) {
            iSurgeon.surgeon$dispatch("-2050495071", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1915592247")) {
            iSurgeon.surgeon$dispatch("1915592247", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEDetailCommentTagCloudViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEDetailCommentTagCloudViewWidgetNode aHEAEDetailCommentTagCloudViewWidgetNode = (AHEAEDetailCommentTagCloudViewWidgetNode) aHEWidgetNode;
        this.productId = aHEAEDetailCommentTagCloudViewWidgetNode.productId;
        this.tagsdata = aHEAEDetailCommentTagCloudViewWidgetNode.tagsdata;
        this.isBold = aHEAEDetailCommentTagCloudViewWidgetNode.isBold;
        this.tagBackgroundColor = aHEAEDetailCommentTagCloudViewWidgetNode.tagBackgroundColor;
        this.tagBorderColor = aHEAEDetailCommentTagCloudViewWidgetNode.tagBorderColor;
        this.tagBorderWidth = aHEAEDetailCommentTagCloudViewWidgetNode.tagBorderWidth;
        this.tagCornerRadius = aHEAEDetailCommentTagCloudViewWidgetNode.tagCornerRadius;
        this.textColor = aHEAEDetailCommentTagCloudViewWidgetNode.textColor;
        this.textSize = aHEAEDetailCommentTagCloudViewWidgetNode.textSize;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903288567")) {
            return (View) iSurgeon.surgeon$dispatch("903288567", new Object[]{this, context});
        }
        DXImpressionTagsView dXImpressionTagsView = new DXImpressionTagsView(context);
        this.tagView = dXImpressionTagsView;
        dXImpressionTagsView.addView();
        setTagViewData();
        return this.tagView;
    }

    public void onMeasure(int i, int i2) {
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322308856")) {
            iSurgeon.surgeon$dispatch("1322308856", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        JSONArray jSONArray = this.tagsdata;
        if (jSONArray == null || jSONArray.size() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        this.textPaint.setTextSize(this.textSize);
        int size = this.tagsdata.size();
        float f = this.tagHeight;
        int iResolveSize = AHEWidgetNode.resolveSize(i, i);
        this.canShowItemCount = 0;
        float f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        int i4 = 1;
        while (i3 < size) {
            float fMeasureSingleTagWith = measureSingleTagWith(this.tagsdata.getJSONObject(i3)) + (this.tagInnerHorizPadding * 2);
            float f3 = iResolveSize;
            if (fMeasureSingleTagWith >= f3) {
                this.ignoreIndex.add(Integer.valueOf(i3));
            } else {
                float f4 = f2 + fMeasureSingleTagWith;
                if (f4 < f3) {
                    f2 = f4 + this.hoziSpace;
                    this.canShowItemCount++;
                } else {
                    if (i4 >= this.maxLine) {
                        break;
                    }
                    i4++;
                    f += this.verticalSpace + this.tagHeight;
                    i3--;
                    f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                }
            }
            i3++;
        }
        if (i4 > 0 && f == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            f = this.tagHeight;
        }
        setMeasuredDimension(i, (int) f);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80130589")) {
            iSurgeon.surgeon$dispatch("-80130589", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776043301")) {
            iSurgeon.surgeon$dispatch("1776043301", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j != AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBORDERWIDTH) {
            super.onSetDoubleAttribute(j, d);
        } else {
            if (d < 0.0d) {
                return;
            }
            this.tagBorderWidth = d;
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949119334")) {
            iSurgeon.surgeon$dispatch("1949119334", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 9423384817756195L) {
            this.isBold = i != 0;
            return;
        }
        if (j == AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBACKGROUNDCOLOR) {
            this.tagBackgroundColor = i;
            return;
        }
        if (j == AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGBORDERCOLOR) {
            this.tagBorderColor = i;
            return;
        }
        if (j == AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGCORNERRADIUS) {
            if (i < 0) {
                return;
            }
            this.tagCornerRadius = i;
        } else if (j == 5737767606580872653L) {
            this.textColor = i;
        } else if (j != 6751005219504497256L) {
            super.onSetIntAttribute(j, i);
        } else {
            if (i < 0) {
                return;
            }
            this.textSize = a.a(com.aidc.immortal.a.a, i);
        }
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246497420")) {
            iSurgeon.surgeon$dispatch("-246497420", new Object[]{this, Long.valueOf(j), jSONArray});
        } else if (j == AHEAEDETAILCOMMENTTAGCLOUDVIEW_TAGSDATA) {
            this.tagsdata = jSONArray;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423206013")) {
            iSurgeon.surgeon$dispatch("-423206013", new Object[]{this, Long.valueOf(j), str});
        } else if (j == AHEAEDETAILCOMMENTTAGCLOUDVIEW_PRODUCTID) {
            this.productId = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
