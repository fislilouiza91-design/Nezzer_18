package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSON;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEDetailImageTextBannerWidgetNode extends AHEAeTextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEDETAILIMAGETEXTBANNER_AEDETAILIMAGETEXTBANNER = -8676010841268057138L;
    public static final long DXAEDETAILIMAGETEXTBANNER_BLOCK1 = 8911324016529090L;
    public static final long DXAEDETAILIMAGETEXTBANNER_BLOCK2 = 8911324016529155L;
    public static final long DXAEDETAILIMAGETEXTBANNER_BLOCK3 = 8911324016529220L;
    public static final long DXAEDETAILIMAGETEXTBANNER_BLOCK4 = 8911324016529285L;
    public static final long DXAEDETAILIMAGETEXTBANNER_ITEMSEPERATOR = 471473503879148401L;
    public static final long DXAEDETAILIMAGETEXTBANNER_LEFTIMAGE = -3812165193929924201L;
    public static final long DXAEDETAILIMAGETEXTBANNER_NEEDFIRSTSEPARTOR = -4099318248643724539L;
    private String block1;
    private String block2;
    private String block3;
    private String block4;
    private String itemSeperator;
    private String leftImage;
    private final String TAG = "DXAEDetailImageTextBannerWidgetNode";
    private final String ICON_SPAN_PLACEHOLDER = "    ";
    private boolean needFirstSepartor = true;

    @WidgetNode(id = AHEAEDetailImageTextBannerWidgetNode.DXAEDETAILIMAGETEXTBANNER_AEDETAILIMAGETEXTBANNER)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-408703951") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-408703951", new Object[]{this, obj}) : new AHEAEDetailImageTextBannerWidgetNode();
        }
    }

    private void addSeparatorSpan(@Nullable AEDetailRichTextBannerItem aEDetailRichTextBannerItem, SpannableStringBuilder spannableStringBuilder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809928700")) {
            iSurgeon.surgeon$dispatch("-809928700", new Object[]{this, aEDetailRichTextBannerItem, spannableStringBuilder});
        } else {
            if (aEDetailRichTextBannerItem == null || !AEDetailRichTextBannerItem.TYPE_TEXT.equals(aEDetailRichTextBannerItem.type) || TextUtils.isEmpty(aEDetailRichTextBannerItem.value)) {
                return;
            }
            runCatching(new b(spannableStringBuilder, aEDetailRichTextBannerItem));
        }
    }

    private void addTextSpan(AEDetailRichTextBannerItem aEDetailRichTextBannerItem, SpannableStringBuilder spannableStringBuilder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154081068")) {
            iSurgeon.surgeon$dispatch("1154081068", new Object[]{this, aEDetailRichTextBannerItem, spannableStringBuilder});
        } else {
            if (aEDetailRichTextBannerItem == null || !AEDetailRichTextBannerItem.TYPE_TEXT.equals(aEDetailRichTextBannerItem.type) || TextUtils.isEmpty(aEDetailRichTextBannerItem.value)) {
                return;
            }
            runCatching(new com.alibaba.global.verifysdk.card.c(spannableStringBuilder, aEDetailRichTextBannerItem, 2));
        }
    }

    private List<AEDetailRichTextBannerItem> buildBlockList(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        int i = 1;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272033160")) {
            return (List) iSurgeon.surgeon$dispatch("-272033160", new Object[]{this, str, str2, str3, str4});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            arrayList2.add(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList2.add(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            arrayList2.add(str4);
        }
        for (String str5 : arrayList2) {
            runCatching(new c(arrayList, str5, i2));
            runCatching(new com.aliexpress.android.globalhouyiadapter.j(i, str5, arrayList));
        }
        return arrayList;
    }

    @NonNull
    private String buildTag(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734056002")) {
            return (String) iSurgeon.surgeon$dispatch("-1734056002", new Object[]{this, str});
        }
        return TextUtils.isEmpty(str) ? String.valueOf(System.nanoTime()) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addSeparatorSpan$1(SpannableStringBuilder spannableStringBuilder, AEDetailRichTextBannerItem aEDetailRichTextBannerItem) {
        String str = aEDetailRichTextBannerItem.value;
        String str2 = aEDetailRichTextBannerItem.color;
        if (str2 == null) {
            str2 = "#fd384f";
        }
        spannableStringBuilder.append(str, new ForegroundColorSpan(Color.parseColor(str2)), 33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addTextSpan$0(SpannableStringBuilder spannableStringBuilder, AEDetailRichTextBannerItem aEDetailRichTextBannerItem) {
        String str = aEDetailRichTextBannerItem.value;
        String str2 = aEDetailRichTextBannerItem.color;
        if (str2 == null) {
            str2 = "#fd384f";
        }
        spannableStringBuilder.append(str, new ForegroundColorSpan(Color.parseColor(str2)), 33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$buildBlockList$2(List list, String str) {
        list.add((AEDetailRichTextBannerItem) JSON.parseObject(str, AEDetailRichTextBannerItem.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$buildBlockList$3(List list, String str) {
        list.addAll(JSON.parseArray(str, AEDetailRichTextBannerItem.class));
    }

    private AEDetailRichTextBannerItem parseTag(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419293720")) {
            return (AEDetailRichTextBannerItem) iSurgeon.surgeon$dispatch("-1419293720", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (AEDetailRichTextBannerItem) JSON.parseObject(str, AEDetailRichTextBannerItem.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void runCatching(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785319502")) {
            iSurgeon.surgeon$dispatch("-785319502", new Object[]{this, runnable});
            return;
        }
        try {
            runnable.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1303686758") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1303686758", new Object[]{this, obj}) : new AHEAEDetailImageTextBannerWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74995560")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("74995560", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109579662")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2109579662", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEDETAILIMAGETEXTBANNER_NEEDFIRSTSEPARTOR) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718584722")) {
            iSurgeon.surgeon$dispatch("1718584722", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053281114")) {
            iSurgeon.surgeon$dispatch("-1053281114", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEDetailImageTextBannerWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEDetailImageTextBannerWidgetNode aHEAEDetailImageTextBannerWidgetNode = (AHEAEDetailImageTextBannerWidgetNode) aHEWidgetNode;
        this.block1 = aHEAEDetailImageTextBannerWidgetNode.block1;
        this.block2 = aHEAEDetailImageTextBannerWidgetNode.block2;
        this.block3 = aHEAEDetailImageTextBannerWidgetNode.block3;
        this.block4 = aHEAEDetailImageTextBannerWidgetNode.block4;
        this.itemSeperator = aHEAEDetailImageTextBannerWidgetNode.itemSeperator;
        this.leftImage = aHEAEDetailImageTextBannerWidgetNode.leftImage;
        this.needFirstSepartor = aHEAEDetailImageTextBannerWidgetNode.needFirstSepartor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "886324454") ? (View) iSurgeon.surgeon$dispatch("886324454", new Object[]{this, context}) : new DraweeTextView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079218329")) {
            iSurgeon.surgeon$dispatch("-2079218329", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606018092")) {
            iSurgeon.surgeon$dispatch("-606018092", new Object[]{this, context, view});
            return;
        }
        if (view instanceof DraweeTextView) {
            LruCache<String, m.a> lruCache = m.k;
            view.setTag(2131363342, this);
        }
        super.onRenderView(context, view);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296704725")) {
            iSurgeon.surgeon$dispatch("1296704725", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == DXAEDETAILIMAGETEXTBANNER_NEEDFIRSTSEPARTOR) {
            this.needFirstSepartor = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890367630")) {
            iSurgeon.surgeon$dispatch("-1890367630", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 8911324016529090L) {
            this.block1 = str;
            return;
        }
        if (j == 8911324016529155L) {
            this.block2 = str;
            return;
        }
        if (j == 8911324016529220L) {
            this.block3 = str;
            return;
        }
        if (j == 8911324016529285L) {
            this.block4 = str;
            return;
        }
        if (j == 471473503879148401L) {
            this.itemSeperator = str;
        } else if (j == -3812165193929924201L) {
            this.leftImage = str;
        } else {
            super.onSetStringAttribute(j, str);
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
    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void setNativeText(TextView textView, CharSequence charSequence) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798152856")) {
            iSurgeon.surgeon$dispatch("-798152856", new Object[]{this, textView, charSequence});
            return;
        }
        if (textView == null) {
            super.setNativeText(null, charSequence);
            return;
        }
        AEDetailRichTextBannerItem tag = parseTag(this.leftImage);
        AEDetailRichTextBannerItem tag2 = parseTag(this.itemSeperator);
        List<AEDetailRichTextBannerItem> listBuildBlockList = buildBlockList(this.block1, this.block2, this.block3, this.block4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tag != null && AEDetailRichTextBannerItem.TYPE_ICON.equals(tag.type) && !TextUtils.isEmpty(tag.value)) {
            spannableStringBuilder.append("    ");
            int iA = com.alibaba.aliexpress.painter.util.c.a(textView.getContext(), 16.0f);
            int iE = m.e(iA, tag.value);
            if (iE <= 0) {
                iE = com.alibaba.aliexpress.painter.util.c.a(textView.getContext(), 144.0f);
            }
            WeakReference<TextView> weakReference = new WeakReference<>(textView);
            m mVar = new m(tag.value, iE, iA);
            mVar.i = iA;
            mVar.j = weakReference;
            spannableStringBuilder.setSpan(mVar, 0, 3, 33);
        }
        if (listBuildBlockList != null && !listBuildBlockList.isEmpty()) {
            for (AEDetailRichTextBannerItem aEDetailRichTextBannerItem : listBuildBlockList) {
                if (tag2 != null) {
                    if (i == 0 && this.needFirstSepartor) {
                        addSeparatorSpan(tag2, spannableStringBuilder);
                    } else if (i != 0) {
                        addSeparatorSpan(tag2, spannableStringBuilder);
                    }
                }
                addTextSpan(aEDetailRichTextBannerItem, spannableStringBuilder);
                i++;
            }
        }
        setText(spannableStringBuilder);
        if (TextUtils.isEmpty(spannableStringBuilder.toString())) {
            super.setNativeText(textView, charSequence);
        } else {
            textView.setText(spannableStringBuilder);
        }
    }
}
