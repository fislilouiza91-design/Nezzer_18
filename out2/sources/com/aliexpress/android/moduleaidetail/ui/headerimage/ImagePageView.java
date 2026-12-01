package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0013J\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0014¢\u0006\u0004\b\u0010\u0010\u0015J-\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00052\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ImagePageView;", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", InitSecurityBridge.BLANK_STRING, "Lkotlin/ParameterName;", "name", "position", "La60/c;", "item", "Lkotlin/l;", "onClick", "<init>", "(Landroid/content/Context;Lkv1/p;)V", "La60/c$c;", "bindData", "(La60/c$c;I)V", "La60/c$i;", "(La60/c$i;I)V", "La60/c$d;", "(La60/c$d;)V", "Lwe/h;", "Landroid/graphics/drawable/Drawable;", "loadListener", "bindDataWithLoadListener", "(La60/c$c;ILwe/h;)V", "(La60/c$c;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ImagePageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final kv1.p<Integer, a60.c, kotlin.l> C;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ImagePageView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        kv1.p pVar = null;
        this(context, pVar, 2, pVar);
    }

    public static void c(kv1.p pVar, int i, a60.c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169464235")) {
            iSurgeon.surgeon$dispatch("-1169464235", new Object[]{pVar, Integer.valueOf(i), cVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "$cb");
        kotlin.jvm.internal.i.f(cVar, "$item");
        pVar.invoke(Integer.valueOf(i), cVar);
    }

    public final void bindData(@NotNull a60.c.C0001c item, int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550469992")) {
            iSurgeon.surgeon$dispatch("1550469992", new Object[]{this, item, Integer.valueOf(position)});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.a().length() > 0) {
            load(item.a());
        }
        d(position, item);
    }

    public final void bindDataWithLoadListener(@NotNull a60.c.C0001c item, int position, @Nullable we.h<Drawable> loadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342995099")) {
            iSurgeon.surgeon$dispatch("1342995099", new Object[]{this, item, Integer.valueOf(position), loadListener});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (loadListener != null) {
            setImageLoadListener(loadListener);
        }
        if (item.a().length() > 0) {
            load(item.a());
        }
        d(position, item);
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
    public final void d(final int i, final a60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7878466")) {
            iSurgeon.surgeon$dispatch("7878466", new Object[]{this, Integer.valueOf(i), cVar});
            return;
        }
        final kv1.p<Integer, a60.c, kotlin.l> pVar = this.C;
        if (pVar == null) {
            return;
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePageView.c(pVar, i, cVar, view);
            }
        });
    }

    public /* synthetic */ ImagePageView(Context context, kv1.p pVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : pVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ImagePageView(@NotNull Context context, @Nullable kv1.p<? super Integer, ? super a60.c, kotlin.l> pVar) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.C = pVar;
        ((RemoteImageView) this).scaleType = ImageView.ScaleType.CENTER_CROP;
    }

    public final void bindData(@NotNull a60.c.i item, int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843970221")) {
            iSurgeon.surgeon$dispatch("1843970221", new Object[]{this, item, Integer.valueOf(position)});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.c().length() > 0) {
            load(item.c());
        }
        d(position, item);
    }

    public final void bindData(@NotNull a60.c.d item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70919978")) {
            iSurgeon.surgeon$dispatch("-70919978", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.a().length() > 0) {
            load(item.a());
        }
    }

    @Deprecated(message = "Use bindData(item, position) so click can be wired with current pager position", replaceWith = @ReplaceWith(expression = "bindData(item, position)", imports = {}))
    public final void bindData(@NotNull a60.c.C0001c item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227080453")) {
            iSurgeon.surgeon$dispatch("-227080453", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.a().length() > 0) {
            load(item.a());
        }
    }
}
