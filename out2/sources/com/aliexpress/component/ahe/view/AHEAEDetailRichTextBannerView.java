package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/component/ahe/view/AHEAEDetailRichTextBannerView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "getImageTag", "()Ljava/lang/String;", "leftImage", "separator", "block1", "block2", "block3", "block4", "Lkotlin/l;", "refreshData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEAEDetailRichTextBannerView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEAEDetailRichTextBannerView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131363342;
        this.b = "0   ";
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public final String getImageTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417680379")) {
            return (String) iSurgeon.surgeon$dispatch("417680379", new Object[]{this});
        }
        Object tag = getTag(this.a);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public static /* synthetic */ void refreshData$default(AHEAEDetailRichTextBannerView aHEAEDetailRichTextBannerView, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        aHEAEDetailRichTextBannerView.refreshData(str, str2, str3, str4, str5, str6);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000695685")) {
            iSurgeon.surgeon$dispatch("-1000695685", new Object[]{this});
        }
    }

    public final AEDetailRichTextBannerItem a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649742436")) {
            return (AEDetailRichTextBannerItem) iSurgeon.surgeon$dispatch("-1649742436", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.c(str);
            return (AEDetailRichTextBannerItem) JSON.parseObject(str, AEDetailRichTextBannerItem.class);
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return null;
            }
            thA.printStackTrace();
            return null;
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
    public final void refreshData(@Nullable String leftImage, @Nullable String separator, @Nullable String block1, @Nullable String block2, @Nullable String block3, @Nullable String block4) {
        String strValueOf;
        List<AEDetailRichTextBannerItem> list;
        SpannableStringBuilder spannableStringBuilder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980951441")) {
            iSurgeon.surgeon$dispatch("1980951441", new Object[]{this, leftImage, separator, block1, block2, block3, block4});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "154257266")) {
            strValueOf = (String) iSurgeon2.surgeon$dispatch("154257266", new Object[]{this, leftImage});
        } else if (TextUtils.isEmpty(leftImage)) {
            strValueOf = String.valueOf(System.nanoTime());
        } else {
            kotlin.jvm.internal.i.c(leftImage);
            strValueOf = leftImage;
        }
        setTag(this.a, strValueOf);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        AEDetailRichTextBannerItem aEDetailRichTextBannerItemA = a(leftImage);
        AEDetailRichTextBannerItem aEDetailRichTextBannerItemA2 = a(separator);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1558556972")) {
            list = (List) iSurgeon3.surgeon$dispatch("1558556972", new Object[]{this, block1, block2, block3, block4});
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList<String> arrayList2 = new ArrayList();
            if (block1 != null) {
                arrayList2.add(block1);
            }
            if (block2 != null) {
                arrayList2.add(block2);
            }
            if (block3 != null) {
                arrayList2.add(block3);
            }
            if (block4 != null) {
                arrayList2.add(block4);
            }
            for (String str : arrayList2) {
                try {
                    AEDetailRichTextBannerItem aEDetailRichTextBannerItem = (AEDetailRichTextBannerItem) JSON.parseObject(str, AEDetailRichTextBannerItem.class);
                    kotlin.jvm.internal.i.e(aEDetailRichTextBannerItem, "blockItem");
                    Result.constructor-impl(Boolean.valueOf(arrayList.add(aEDetailRichTextBannerItem)));
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                try {
                    List array = JSON.parseArray(str, AEDetailRichTextBannerItem.class);
                    kotlin.jvm.internal.i.e(array, "blockItemList");
                    Result.constructor-impl(Boolean.valueOf(arrayList.addAll(array)));
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            list = arrayList;
        }
        if (aEDetailRichTextBannerItemA == null) {
            spannableStringBuilder = spannableStringBuilder2;
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1116887337")) {
                iSurgeon4.surgeon$dispatch("-1116887337", new Object[]{this, aEDetailRichTextBannerItemA, spannableStringBuilder2, this});
            } else if (kotlin.jvm.internal.i.a(aEDetailRichTextBannerItemA.type, AEDetailRichTextBannerItem.TYPE_ICON) && !TextUtils.isEmpty(aEDetailRichTextBannerItemA.value)) {
                spannableStringBuilder2.append((CharSequence) this.b);
                spannableStringBuilder = spannableStringBuilder2;
                te.g.n().q(new d(this, getImageTag(), spannableStringBuilder, this, com.alibaba.aliexpress.painter.util.c.a(getContext(), 16.0f), getContext()), RequestParams.p().O0(aEDetailRichTextBannerItemA.value).e(true));
            }
            spannableStringBuilder = spannableStringBuilder2;
        }
        for (AEDetailRichTextBannerItem aEDetailRichTextBannerItem2 : list) {
            String str2 = "#fd384f";
            if (spannableStringBuilder.length() > 0 && aEDetailRichTextBannerItemA2 != null) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-631356488")) {
                    iSurgeon5.surgeon$dispatch("-631356488", new Object[]{this, aEDetailRichTextBannerItemA2, spannableStringBuilder});
                } else if (kotlin.jvm.internal.i.a(aEDetailRichTextBannerItemA2.type, AEDetailRichTextBannerItem.TYPE_TEXT) && !TextUtils.isEmpty(aEDetailRichTextBannerItemA2.value)) {
                    try {
                        String str3 = aEDetailRichTextBannerItemA2.value;
                        String str4 = aEDetailRichTextBannerItemA2.color;
                        if (str4 == null) {
                            str4 = "#fd384f";
                        }
                        Result.constructor-impl(spannableStringBuilder.append(str3, new ForegroundColorSpan(Color.parseColor(str4)), 33));
                    } catch (Throwable th3) {
                        Result.constructor-impl(kotlin.g.a(th3));
                    }
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1558604552")) {
                iSurgeon6.surgeon$dispatch("-1558604552", new Object[]{this, aEDetailRichTextBannerItem2, spannableStringBuilder});
            } else if (kotlin.jvm.internal.i.a(aEDetailRichTextBannerItem2.type, AEDetailRichTextBannerItem.TYPE_TEXT) && !TextUtils.isEmpty(aEDetailRichTextBannerItem2.value)) {
                try {
                    String str5 = aEDetailRichTextBannerItem2.value;
                    String str6 = aEDetailRichTextBannerItem2.color;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    Result.constructor-impl(spannableStringBuilder.append(str5, new ForegroundColorSpan(Color.parseColor(str2)), 33));
                } catch (Throwable th4) {
                    Result.constructor-impl(kotlin.g.a(th4));
                }
            }
        }
        setText(spannableStringBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEAEDetailRichTextBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131363342;
        this.b = "0   ";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEAEDetailRichTextBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131363342;
        this.b = "0   ";
    }
}
