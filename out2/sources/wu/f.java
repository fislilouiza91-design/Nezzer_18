package wu;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.beans.CssStyle;
import com.aliexpress.android.aeaicart.types.beans.Title;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.localprice.api.Template;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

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
    public static void a(TagView tagView, Content content, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817667705")) {
            iSurgeon.surgeon$dispatch("817667705", new Object[]{tagView, content, view});
            return;
        }
        kotlin.jvm.internal.i.f(tagView, "$tagView");
        Context context = tagView.getContext();
        kotlin.jvm.internal.i.e(context, "tagView.context");
        String dialogTitle = content.getDialogTitle();
        String data = content.getData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1831399895")) {
            iSurgeon2.surgeon$dispatch("-1831399895", new Object[]{a, context, dialogTitle, data});
            return;
        }
        if ((dialogTitle == null || dialogTitle.length() == 0) && (data == null || data.length() == 0)) {
            return;
        }
        ou.f fVarK = ou.f.k(new ou.f(context).o(dialogTitle), data);
        fVarK.i(true).l(q.b(new ou.f.a(context.getString(2131888178), null, 6)), new e(fVarK)).p();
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
    public final void b(@NotNull TagView tagView, @Nullable Content content) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735129199")) {
            iSurgeon.surgeon$dispatch("-1735129199", new Object[]{this, tagView, content});
            return;
        }
        kotlin.jvm.internal.i.f(tagView, "tagView");
        String content2 = content.getContent();
        String str = InitSecurityBridge.BLANK_STRING;
        if (content2 == null) {
            content2 = InitSecurityBridge.BLANK_STRING;
        }
        String icon = content.getIcon();
        if (icon != null) {
            str = icon;
        }
        tagView.setText(content2);
        CssStyle cssStyle = content.getCssStyle();
        int i = cssStyle != null ? cssStyle.width : 0;
        CssStyle cssStyle2 = content.getCssStyle();
        int i2 = cssStyle2 != null ? cssStyle2.height : 0;
        if (i == 0) {
            CssStyle cssStyle3 = content.getCssStyle();
            i = cssStyle3 != null ? cssStyle3.fontSize : 14;
        }
        if (i2 == 0) {
            CssStyle cssStyle4 = content.getCssStyle();
            i2 = cssStyle4 != null ? cssStyle4.fontSize : 14;
        }
        if (!w.E(str)) {
            tagView.setIconEnd(str, i, i2, new l51.b(tagView, content, 1));
        }
        CssStyle cssStyle5 = content.getCssStyle();
        if (cssStyle5 != null) {
            try {
                if (cssStyle5.bold) {
                    tagView.setTypeface(Typeface.create(tagView.getTypeface(), 1));
                } else {
                    tagView.setTypeface(Typeface.create(tagView.getTypeface(), 0));
                }
                int i3 = cssStyle5.fontSize;
                if (i3 > 0) {
                    tagView.setTextSize(2, i3);
                }
                String str2 = cssStyle5.color;
                if (str2 != null && (!w.E(str2))) {
                    tagView.setTextColor(Color.parseColor(cssStyle5.color));
                }
                if (cssStyle5.strikethrough) {
                    tagView.setPaintFlags(tagView.getPaintFlags() | 16);
                } else {
                    tagView.setPaintFlags(tagView.getPaintFlags() & (-17));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0123  */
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
    public final void c(@NotNull TagView tagView, @Nullable Content content, @NotNull vh0.d dVar) {
        Object obj;
        Object obj2;
        l lVar;
        vh0.a aVarA;
        vh0.a color;
        vh0.a aVarG;
        vh0.a aVarB;
        vh0.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937161169")) {
            iSurgeon.surgeon$dispatch("937161169", new Object[]{this, tagView, content, dVar});
            return;
        }
        String content2 = content.getContent();
        String str = InitSecurityBridge.BLANK_STRING;
        if (content2 == null) {
            content2 = InitSecurityBridge.BLANK_STRING;
        }
        String icon = content.getIcon();
        if (icon != null) {
            str = icon;
        }
        tagView.setText(content2);
        CssStyle cssStyle = content.getCssStyle();
        int i = cssStyle != null ? cssStyle.width : 0;
        CssStyle cssStyle2 = content.getCssStyle();
        int i2 = cssStyle2 != null ? cssStyle2.height : 0;
        if (i == 0) {
            CssStyle cssStyle3 = content.getCssStyle();
            if ((cssStyle3 != null ? cssStyle3.fontSize : 0) > 0) {
                CssStyle cssStyle4 = content.getCssStyle();
                kotlin.jvm.internal.i.c(cssStyle4);
                i = cssStyle4.fontSize;
            } else {
                i = 14;
            }
        }
        if (i2 == 0) {
            CssStyle cssStyle5 = content.getCssStyle();
            if ((cssStyle5 != null ? cssStyle5.fontSize : 0) > 0) {
                CssStyle cssStyle6 = content.getCssStyle();
                kotlin.jvm.internal.i.c(cssStyle6);
                i2 = cssStyle6.fontSize;
            } else {
                i2 = 14;
            }
        }
        if (!w.E(str)) {
            tagView.setIconEnd(str, com.aliexpress.service.utils.a.a(tagView.getContext(), i), com.aliexpress.service.utils.a.a(tagView.getContext(), i2));
        }
        CssStyle cssStyle7 = content.getCssStyle();
        if (cssStyle7 != null) {
            try {
                int color2 = Color.parseColor("#333333");
                String str2 = cssStyle7.color;
                if (str2 != null && (w.E(str2) ^ true)) {
                    try {
                        obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(cssStyle7.color)));
                    } catch (Throwable th) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th));
                    }
                    Integer numValueOf = Integer.valueOf(color2);
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = numValueOf;
                    }
                    color2 = ((Number) obj2).intValue();
                }
                vh0.a aVarE = dVar.e();
                if (aVarE == null || (aVarA = aVarE.a(Template.DEFAULT)) == null) {
                    lVar = null;
                } else {
                    Context context = tagView.getContext();
                    int i3 = cssStyle7.fontSize;
                    vh0.a aVarD = aVarA.d(com.aliexpress.service.utils.a.a(context, i3 > 0 ? i3 : 14));
                    if (aVarD == null || (color = aVarD.setColor(color2)) == null || (aVarG = color.g(color2)) == null || (aVarB = aVarG.b(cssStyle7.bold)) == null || (aVarF = aVarB.f(cssStyle7.bold)) == null) {
                        lVar = null;
                    } else {
                        aVarF.e(tagView, false);
                        lVar = l.a;
                    }
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Result.box-impl(obj);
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
    public final void d(@NotNull TagView tagView, @Nullable Title title) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004032211")) {
            iSurgeon.surgeon$dispatch("2004032211", new Object[]{this, tagView, title});
            return;
        }
        kotlin.jvm.internal.i.f(tagView, "tagView");
        String title2 = title.getTitle();
        String str = InitSecurityBridge.BLANK_STRING;
        if (title2 == null) {
            title2 = InitSecurityBridge.BLANK_STRING;
        }
        String icon = title.getIcon();
        if (icon != null) {
            str = icon;
        }
        if (w.E(title2) && w.E(str)) {
            tagView.setVisibility(8);
            return;
        }
        tagView.setText(title2);
        CssStyle cssStyle = title.getCssStyle();
        int i = cssStyle != null ? cssStyle.width : 0;
        CssStyle cssStyle2 = title.getCssStyle();
        int i2 = cssStyle2 != null ? cssStyle2.height : 0;
        if (i == 0) {
            CssStyle cssStyle3 = title.getCssStyle();
            i = cssStyle3 != null ? cssStyle3.fontSize : 14;
        }
        if (i2 == 0) {
            CssStyle cssStyle4 = title.getCssStyle();
            i2 = cssStyle4 != null ? cssStyle4.fontSize : 14;
        }
        if (!w.E(str)) {
            if (kotlin.jvm.internal.i.a(title.getTitlePrevious(), Boolean.TRUE)) {
                tagView.setIconEnd(str, i, i2);
            } else {
                tagView.setIconStart(str, i, i2);
            }
        }
        CssStyle cssStyle5 = title.getCssStyle();
        if (cssStyle5 != null) {
            try {
                if (cssStyle5.bold) {
                    tagView.setTypeface(Typeface.create(tagView.getTypeface(), 1));
                } else {
                    tagView.setTypeface(Typeface.create(tagView.getTypeface(), 0));
                }
                int i3 = cssStyle5.fontSize;
                if (i3 > 0) {
                    tagView.setTextSize(2, i3);
                }
                String str2 = cssStyle5.color;
                if (str2 != null && (!w.E(str2))) {
                    tagView.setTextColor(Color.parseColor(cssStyle5.color));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    @NotNull
    public final CharSequence e(@NotNull Context context, @Nullable String str, @Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555254291")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-555254291", new Object[]{this, context, arrayList, str});
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        return new SpannableStringBuilder(str);
    }

    public final int f(int i, @Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611539814")) {
            return ((Integer) iSurgeon.surgeon$dispatch("611539814", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        if (str == null || w.E(str)) {
            return i;
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }
}
