package n70;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$1;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$2;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$3;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.service.nav.Nav;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public volatile boolean a;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1200463426") ? ((Boolean) iSurgeon.surgeon$dispatch("-1200463426", new Object[]{this})).booleanValue() : this.a;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1943829658")) {
                iSurgeon.surgeon$dispatch("-1943829658", new Object[]{this, Boolean.TRUE});
            } else {
                this.a = true;
            }
        }
    }

    public static void a(View view, AIProductDetailFragment$onBindFindSimilarChip$1 aIProductDetailFragment$onBindFindSimilarChip$1, t70.d dVar, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430600143")) {
            iSurgeon.surgeon$dispatch("-430600143", new Object[]{view, aIProductDetailFragment$onBindFindSimilarChip$1, dVar, view2});
            return;
        }
        Context context = view.getContext();
        i.e(context, "chipRoot.context");
        d dVar2 = a;
        dVar2.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1221045906")) {
            iSurgeon2.surgeon$dispatch("-1221045906", new Object[]{dVar2, context, aIProductDetailFragment$onBindFindSimilarChip$1, dVar});
            return;
        }
        if (dVar != null) {
            dVar.a("BDG_unavailable_mainsearch_Click", "unavailable_mainsearch");
        }
        FindSimilarRouteParams findSimilarRouteParams = (FindSimilarRouteParams) aIProductDetailFragment$onBindFindSimilarChip$1.invoke();
        if (findSimilarRouteParams == null) {
            return;
        }
        t70.c cVar = t70.c.a;
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(cVar.a(findSimilarRouteParams)).z(cVar.c(findSimilarRouteParams))));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void b(Ref.ObjectRef objectRef, View view, AIProductDetailFragment$onBindFindSimilarChip$2 aIProductDetailFragment$onBindFindSimilarChip$2, AIProductDetailFragment$onBindFindSimilarChip$3 aIProductDetailFragment$onBindFindSimilarChip$3, a aVar, t70.d dVar, Boolean bool) {
        TextView textView;
        RemoteImageView remoteImageViewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682239427")) {
            iSurgeon.surgeon$dispatch("682239427", new Object[]{objectRef, view, aIProductDetailFragment$onBindFindSimilarChip$2, aIProductDetailFragment$onBindFindSimilarChip$3, aVar, dVar, bool});
            return;
        }
        i.f(aVar, "$exposureGuard");
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        if (i.a(objectRef.element, Boolean.valueOf(zBooleanValue))) {
            return;
        }
        objectRef.element = Boolean.valueOf(zBooleanValue);
        view.setVisibility(zBooleanValue ? 0 : 8);
        if (zBooleanValue) {
            d dVar2 = a;
            dVar2.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-535444234")) {
                iSurgeon2.surgeon$dispatch("-535444234", new Object[]{dVar2, view, aIProductDetailFragment$onBindFindSimilarChip$2});
            } else {
                String str = (String) aIProductDetailFragment$onBindFindSimilarChip$2.invoke();
                if (str != null) {
                    if (w.E(str)) {
                        str = null;
                    }
                    if (str != null && (textView = (TextView) view.findViewById(2131367385)) != null) {
                        textView.setText(str);
                    }
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2082813118")) {
                iSurgeon3.surgeon$dispatch("-2082813118", new Object[]{dVar2, view, aIProductDetailFragment$onBindFindSimilarChip$3});
            } else {
                String str2 = (String) aIProductDetailFragment$onBindFindSimilarChip$3.invoke();
                if (str2 != null) {
                    String str3 = w.E(str2) ? null : str2;
                    if (str3 != null && (remoteImageViewFindViewById = view.findViewById(2131364227)) != null) {
                        remoteImageViewFindViewById.load(str3);
                    }
                }
            }
            if (aVar.a()) {
                return;
            }
            aVar.b();
            if (dVar != null) {
                dVar.b("Page_Detail_BDG_unavailable_mainsearch_Exposure", "unavailable_mainsearch", true);
            }
        }
    }

    public final void c(@NotNull final View view, @NotNull x xVar, @NotNull LiveData liveData, @NotNull final AIProductDetailFragment$onBindFindSimilarChip$1 aIProductDetailFragment$onBindFindSimilarChip$1, @NotNull final AIProductDetailFragment$onBindFindSimilarChip$2 aIProductDetailFragment$onBindFindSimilarChip$2, @NotNull final AIProductDetailFragment$onBindFindSimilarChip$3 aIProductDetailFragment$onBindFindSimilarChip$3, @Nullable final t70.d dVar, @NotNull final a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497065232")) {
            iSurgeon.surgeon$dispatch("1497065232", new Object[]{this, view, xVar, liveData, aIProductDetailFragment$onBindFindSimilarChip$1, aIProductDetailFragment$onBindFindSimilarChip$2, aIProductDetailFragment$onBindFindSimilarChip$3, dVar, aVar});
            return;
        }
        i.f(liveData, "showLiveData");
        i.f(aVar, "exposureGuard");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        liveData.f(xVar, new f0() { // from class: n70.b
            public final void onChanged(Object obj) {
                d.b(objectRef, view, aIProductDetailFragment$onBindFindSimilarChip$2, aIProductDetailFragment$onBindFindSimilarChip$3, aVar, dVar, (Boolean) obj);
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: n70.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.a(view, aIProductDetailFragment$onBindFindSimilarChip$1, dVar, view2);
            }
        });
    }
}
