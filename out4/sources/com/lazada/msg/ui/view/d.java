package com.lazada.msg.ui.view;

import android.content.Context;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageView.kt\ncom/lazada/msg/ui/view/ImageViewKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n81#1,5:92\n63#1:97\n81#1,5:98\n64#1,14:103\n81#1,5:118\n81#1,5:123\n17#1,8:128\n1#2:117\n*S KotlinDebug\n*F\n+ 1 ImageView.kt\ncom/lazada/msg/ui/view/ImageViewKt\n*L\n44#1:92,5\n52#1:97\n52#1:98,5\n52#1:103,14\n63#1:118,5\n89#1:123,5\n-1#1:128,8\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(RequestParams requestParams, Context context, ImageView imageView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574069810")) {
            iSurgeon.surgeon$dispatch("-1574069810", new Object[]{requestParams, context, imageView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(imageView, "$this_loadPhotoWaitForLayout");
        if (i <= 0 || i2 <= 0) {
            requestParams.d0(true);
        } else {
            requestParams.S0(i).P(i2);
        }
        te.g.h(context).q(imageView, requestParams);
    }

    public static final void b(@NotNull ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212680366")) {
            iSurgeon.surgeon$dispatch("-1212680366", new Object[]{imageView});
            return;
        }
        kotlin.jvm.internal.i.f(imageView, "<this>");
        Object tag = imageView.getTag(2131368474);
        i iVar = tag instanceof i ? (i) tag : null;
        if (iVar != null) {
            iVar.a();
            imageView.setTag(2131368474, null);
        }
        te.g.h(imageView.getContext()).c(imageView);
    }

    @JvmOverloads
    @Nullable
    public static final void c(@NotNull ImageView imageView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990803721")) {
            return;
        }
        kotlin.jvm.internal.i.f(imageView, "<this>");
        Context context = imageView.getContext();
        kotlin.jvm.internal.i.e(context, "getContext()");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "232832105")) {
            return;
        }
        Object tag = imageView.getTag(2131368474);
        i iVar = tag instanceof i ? (i) tag : null;
        if (iVar != null) {
            iVar.a();
            imageView.setTag(2131368474, null);
        }
        te.g.h(context).c(imageView);
        RequestParams requestParamsP = RequestParams.p();
        if (str == null || str.length() == 0) {
            str = " ";
        }
        RequestParams requestParamsO0 = requestParamsP.O0(str);
        if (requestParamsO0.R0() > 0 && requestParamsO0.O() > 0) {
            te.g.h(context).q(imageView, requestParamsO0);
            return;
        }
        b bVar = new b(requestParamsO0, context, imageView);
        Object tag2 = imageView.getTag(2131368474);
        i iVar2 = tag2 instanceof i ? (i) tag2 : null;
        if (iVar2 != null) {
            iVar2.a();
            imageView.setTag(2131368474, null);
        }
        h hVar = new h(imageView);
        if (hVar.c(new c(bVar, imageView))) {
            i iVar3 = new i();
            iVar3.a = hVar;
            imageView.setTag(2131368474, iVar3);
        }
        new WeakReference(imageView);
    }
}
