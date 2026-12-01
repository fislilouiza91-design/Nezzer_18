package dd1;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.signup.components2.radioitem.WRadioItemViewHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements RadioItemView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;
    public final /* synthetic */ WRadioItemViewHolder b;

    public a(b bVar, WRadioItemViewHolder wRadioItemViewHolder) {
        this.a = bVar;
        this.b = wRadioItemViewHolder;
    }

    public final void a(@NotNull RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634014073")) {
            iSurgeon.surgeon$dispatch("1634014073", new Object[]{this, radioItem});
        } else {
            i.f(radioItem, "item");
        }
    }

    public final void c(@Nullable Context context, @NotNull RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753875034")) {
            iSurgeon.surgeon$dispatch("-1753875034", new Object[]{this, radioItem, context});
            return;
        }
        i.f(radioItem, "item");
        String helpIconUrl = radioItem.getHelpIconUrl();
        if (helpIconUrl == null || helpIconUrl.length() <= 0) {
            RadioItemView.Companion.b(context, radioItem.getHelpIconTip());
        } else {
            this.a.V0(context);
        }
    }

    public final void d(@NotNull RadioItem radioItem, @Nullable RadioItem radioItem2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-874156187")) {
            iSurgeon.surgeon$dispatch("-874156187", new Object[]{this, radioItem, radioItem2});
            return;
        }
        i.f(radioItem, "item");
        Context context = ((RecyclerView.ViewHolder) this.b).itemView.getContext();
        i.e(context, "itemView.context");
        this.a.U0(context);
    }

    public final void e(boolean z, @NotNull RadioItem radioItem, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139077496")) {
            iSurgeon.surgeon$dispatch("1139077496", new Object[]{this, Boolean.valueOf(z), radioItem, context});
        } else {
            i.f(radioItem, "mRadioItem");
        }
    }

    public final void f(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324594250")) {
            iSurgeon.surgeon$dispatch("-1324594250", new Object[]{this, radioItem});
        }
    }

    public final void g(@NotNull IconTextData iconTextData, @NotNull RadioItem radioItem, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548336499")) {
            iSurgeon.surgeon$dispatch("-548336499", new Object[]{this, iconTextData, radioItem, context});
        } else {
            i.f(iconTextData, "infoItem");
            i.f(radioItem, "mRadioItem");
        }
    }
}
