package com.aliexpress.android.aesearch.srp.module.loading;

import a10.c;
import a10.d;
import android.app.Dialog;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/loading/PageLoadingDialogFragment;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PageLoadingDialogFragment extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PageLoadingDialogFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1233037943") ? (PageLoadingDialogFragment) iSurgeon.surgeon$dispatch("-1233037943", new Object[]{this}) : new PageLoadingDialogFragment();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700589069")) {
            iSurgeon.surgeon$dispatch("700589069", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setCancelable(false);
        setStyle(1, 2131953151);
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038821033")) {
            return (View) iSurgeon.surgeon$dispatch("-1038821033", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559112, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…oading, container, false)");
        return viewInflate;
    }

    public final void onStart() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282641829")) {
            iSurgeon.surgeon$dispatch("282641829", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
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
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734969306")) {
            iSurgeon.surgeon$dispatch("-1734969306", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131364283);
        i.e(viewFindViewById, "view.findViewById(R.id.iv_loading)");
        ImageView imageView = (ImageView) viewFindViewById;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1587739708")) {
            iSurgeon2.surgeon$dispatch("-1587739708", new Object[]{this, imageView});
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            imageView.setImageResource(2131233917);
            return;
        }
        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(getResources(), 2131233917);
        i.e(sourceCreateSource, "createSource(resources, …le.search_filter_loading)");
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
        AnimatedImageDrawable animatedImageDrawableB = c.b(drawableDecodeDrawable) ? d.b(drawableDecodeDrawable) : null;
        imageView.setImageDrawable(animatedImageDrawableB);
        if (animatedImageDrawableB != null) {
            animatedImageDrawableB.start();
        }
    }
}
