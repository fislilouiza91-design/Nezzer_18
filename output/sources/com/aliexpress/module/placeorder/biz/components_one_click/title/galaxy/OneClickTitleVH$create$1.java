package com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p004lifecycle.e0;
import ax0.g;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.b0;
import com.aliexpress.module.placeorder.biz.components_one_click.title.TitleData;
import com.aliexpress.module.placeorder.engine.component.galaxy.POBaseComponent;
import com.aliexpress.w.counter.signup.model.StateEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/module/placeorder/biz/components_one_click/title/galaxy/OneClickTitleVH$create$1", "Lcom/aliexpress/module/placeorder/engine/component/galaxy/POBaseComponent$POBaseViewHolder;", "Lcom/aliexpress/module/placeorder/biz/components_one_click/title/galaxy/c;", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OneClickTitleVH$create$1 extends POBaseComponent.POBaseViewHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f33718i = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f33719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f33720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final View f33721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final RemoteImageView f33722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f33723h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneClickTitleVH$create$1(ViewGroup viewGroup, View view) {
        super(view, null, 6);
        this.f33723h = viewGroup;
        i.e(view, "view");
        View viewFindViewById = view.findViewById(2131368062);
        i.e(viewFindViewById, "view.findViewById(R.id.tv_title)");
        this.f33719d = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367211);
        i.e(viewFindViewById2, "view.findViewById(R.id.tv_content)");
        this.f33720e = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367179);
        i.e(viewFindViewById3, "view.findViewById(R.id.tv_close)");
        this.f33721f = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131364911);
        i.e(viewFindViewById4, "view.findViewById(R.id.loading)");
        this.f33722g = (RemoteImageView) viewFindViewById4;
    }

    public static void W(OneClickTitleVH$create$1$onBind$1 oneClickTitleVH$create$1$onBind$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951405503")) {
            iSurgeon.surgeon$dispatch("-1951405503", new Object[]{oneClickTitleVH$create$1$onBind$1, obj});
        } else {
            oneClickTitleVH$create$1$onBind$1.invoke(obj);
        }
    }

    public static void X(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461254181")) {
            iSurgeon.surgeon$dispatch("1461254181", new Object[]{cVar, view});
        } else {
            cVar.dispatch(new g(StateEvent.QUIT, cVar));
        }
    }

    public final void Y(c cVar) {
        String str;
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178358326")) {
            iSurgeon.surgeon$dispatch("-1178358326", new Object[]{this, cVar});
            return;
        }
        if (cVar != null) {
            try {
                boolean zJ1 = cVar.j1();
                TextView textView = this.f33719d;
                View view = this.f33721f;
                TextView textView2 = this.f33720e;
                RemoteImageView remoteImageView = this.f33722g;
                if (zJ1) {
                    TitleData titleDataI1 = cVar.i1();
                    textView.setText(titleDataI1 != null ? titleDataI1.titleFail : null);
                    textView2.setVisibility(0);
                    textView2.setText(cVar.h1());
                    remoteImageView.setVisibility(8);
                    TitleData titleDataI2 = cVar.i1();
                    str = titleDataI2 != null ? titleDataI2.titleFailPicUrl : null;
                    if (str != null && !w.E(str)) {
                        remoteImageView.setVisibility(0);
                        TitleData titleDataI3 = cVar.i1();
                        i.c(titleDataI3);
                        remoteImageView.load(titleDataI3.titleFailPicUrl);
                    }
                    view.setVisibility(0);
                } else {
                    TitleData titleDataI4 = cVar.i1();
                    textView.setText(titleDataI4 != null ? titleDataI4.title : null);
                    textView2.setVisibility(8);
                    remoteImageView.setVisibility(8);
                    TitleData titleDataI5 = cVar.i1();
                    str = titleDataI5 != null ? titleDataI5.titleLoadingPicUrl : null;
                    if (str != null && !w.E(str)) {
                        remoteImageView.setVisibility(0);
                        TitleData titleDataI6 = cVar.i1();
                        i.c(titleDataI6);
                        remoteImageView.load(titleDataI6.titleLoadingPicUrl);
                    }
                    view.setVisibility(8);
                }
                view.setOnClickListener(new b0(cVar, i12));
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    @Override // com.aliexpress.module.placeorder.engine.component.galaxy.POBaseComponent.POBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final c cVar) {
        e0<Integer> e0VarG1;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679169488")) {
            iSurgeon.surgeon$dispatch("1679169488", new Object[]{this, cVar});
            return;
        }
        Y(cVar);
        if (cVar == null || (e0VarG1 = cVar.g1()) == null) {
            return;
        }
        Context context = this.f33723h.getContext();
        i.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        e0VarG1.f((AppCompatActivity) context, new a(new kv1.l<Integer, l>() { // from class: com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.OneClickTitleVH$create$1$onBind$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(Integer num) {
                invoke2(num);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1377462684")) {
                    iSurgeon2.surgeon$dispatch("-1377462684", new Object[]{this, num});
                    return;
                }
                OneClickTitleVH$create$1 oneClickTitleVH$create$1 = this.this$0;
                c cVar2 = cVar;
                int i13 = OneClickTitleVH$create$1.f33718i;
                oneClickTitleVH$create$1.Y(cVar2);
            }
        }, i12));
    }
}
