package com.aliexpress.android.aesearch.category.module.content;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.payment.sdk.request.Request;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.android.aesearch.category.types.CategoryLoadMoreStatus;
import com.bumptech.glide.Glide;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CategoryLoadMoreStatus.values().length];
            iArr[CategoryLoadMoreStatus.LOADING.ordinal()] = 1;
            iArr[CategoryLoadMoreStatus.COMPLETE.ordinal()] = 2;
            iArr[CategoryLoadMoreStatus.NO_MORE.ordinal()] = 3;
            iArr[CategoryLoadMoreStatus.FAILED.ordinal()] = 4;
            a = iArr;
        }
    }

    public static void a(View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938411050")) {
            iSurgeon.surgeon$dispatch("1938411050", new Object[]{view, view2});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (view2.getHeight() * 0.5f);
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public static final void b(iy.a aVar) {
        final View viewB;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254441627")) {
            iSurgeon.surgeon$dispatch("-1254441627", new Object[]{aVar});
            return;
        }
        final View viewB2 = aVar.b(2131362656);
        if (viewB2 == null || (viewB = aVar.b(2131362654)) == null) {
            return;
        }
        viewB2.post(new Runnable() { // from class: com.aliexpress.android.aesearch.category.module.content.l
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        m.a((View) viewB, (View) viewB2);
                        break;
                    default:
                        cp0.f.a((Request.a) viewB, (MtopResponse) viewB2);
                        break;
                }
            }
        });
    }

    public static final void c(iy.a aVar, boolean z) {
        rf1.k kVarU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686687833")) {
            iSurgeon.surgeon$dispatch("-1686687833", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        ImageView imageView = (ImageView) aVar.b(2131362658);
        if (imageView == null) {
            return;
        }
        try {
            if (z) {
                imageView.setVisibility(0);
                kVarU = Glide.with(imageView).l().Y(2131820545).U(imageView);
            } else {
                imageView.setVisibility(8);
                kVarU = kotlin.l.a;
            }
            Result.constructor-impl(kVarU);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final LoadMoreState d(CategoryLoadMoreStatus categoryLoadMoreStatus) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704641637")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("-704641637", new Object[]{categoryLoadMoreStatus});
        }
        int i = a.a[categoryLoadMoreStatus.ordinal()];
        if (i == 1) {
            return LoadMoreState.STATE_LOADING;
        }
        if (i == 2) {
            return LoadMoreState.STATE_COMPLETE;
        }
        if (i == 3) {
            return LoadMoreState.STATE_NO_MORE;
        }
        if (i == 4) {
            return LoadMoreState.STATE_FAILURE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final hx.n e(@NotNull hx.b bVar, @NotNull JSONArray jSONArray, @NotNull String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824332777")) {
            return (hx.n) iSurgeon.surgeon$dispatch("-824332777", new Object[]{bVar, jSONArray, str, map});
        }
        kotlin.jvm.internal.i.f(jSONArray, "hostItems");
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(map, "passThroughParams");
        return new hx.n(hx.b.a(bVar, str, jSONArray), str, map);
    }
}
