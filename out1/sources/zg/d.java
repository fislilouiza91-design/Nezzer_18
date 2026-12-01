package zg;

import aj1.j;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.n;
import com.alibaba.aliexpresshd.push.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.description.e;
import com.aliexpress.module.home.debug.k;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lzg/d;", "Landroidx/fragment/app/n;", "<init>", "()V", "a", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17469a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static i f17470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static d f17471c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a(@NotNull i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1459724534")) {
                return (d) iSurgeon.surgeon$dispatch("1459724534", new Object[]{this, iVar});
            }
            d.f17470b = iVar;
            if (d.f17471c == null) {
                d.f17471c = new d();
            }
            d dVar = d.f17471c;
            if (dVar != null) {
                return dVar;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpresshd.push.ui.WhatsappChangeConfirmDialog");
        }
    }

    public static void E2(d dVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079879053")) {
            iSurgeon.surgeon$dispatch("1079879053", new Object[]{dVar, view});
            return;
        }
        j.c("AENotificationSetttingWhatsapp", "popViewKeepClick", (Map) null);
        i iVar = f17470b;
        if (iVar != null) {
            iVar.a();
        }
        dVar.dismiss();
    }

    public static void F2(d dVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129363186")) {
            iSurgeon.surgeon$dispatch("-129363186", new Object[]{dVar, view});
            return;
        }
        j.c("AENotificationSetttingWhatsapp", "popViewDisableClick", (Map) null);
        i iVar = f17470b;
        if (iVar != null) {
            iVar.b();
        }
        dVar.dismiss();
    }

    public static void G2(d dVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005846004")) {
            iSurgeon.surgeon$dispatch("-2005846004", new Object[]{dVar, view});
            return;
        }
        j.c("AENotificationSetttingWhatsapp", "popViewCloseClick", (Map) null);
        i iVar = f17470b;
        if (iVar != null) {
            iVar.a();
        }
        dVar.dismiss();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981496918")) {
            iSurgeon.surgeon$dispatch("-1981496918", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setStyle(1, 2131952381);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666693530")) {
            return (View) iSurgeon.surgeon$dispatch("666693530", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560994, viewGroup, false);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(2131366536);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(2131363126);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(2131364194);
        j.i("AENotificationSetttingWhatsapp", "popViewShow", (Map) null);
        appCompatImageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, 6));
        relativeLayout.setOnClickListener(new e(this, 7));
        relativeLayout2.setOnClickListener(new k(this, 4));
        return viewInflate;
    }
}
