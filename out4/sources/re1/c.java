package re1;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.setting.bean.SettingItemDTO;
import hd1.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSettingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingAdapter.kt\ncom/aliexpress/w/library/page/setting/adapter/SettingViewHolder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,67:1\n125#2:68\n152#2,3:69\n*S KotlinDebug\n*F\n+ 1 SettingAdapter.kt\ncom/aliexpress/w/library/page/setting/adapter/SettingViewHolder\n*L\n62#1:68\n62#1:69,3\n*E\n"})
public final class c extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final o0 b;

    public c(@NotNull View view) {
        super(view);
        this.a = view;
        o0 o0VarA = o0.a(view);
        i.e(o0VarA, "bind(item)");
        this.b = o0VarA;
    }

    public static void S(SettingItemDTO settingItemDTO, c cVar, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961298290")) {
            iSurgeon.surgeon$dispatch("-1961298290", new Object[]{settingItemDTO, cVar, str, view});
            return;
        }
        i.f(settingItemDTO, "$data");
        i.f(cVar, "this$0");
        Bundle bundle = new Bundle();
        bundle.putSerializable("bundle_data", settingItemDTO);
        HashMap<String, String> extraMap = settingItemDTO.getExtraMap();
        if (extraMap != null) {
            ArrayList arrayList = new ArrayList(extraMap.size());
            for (Map.Entry<String, String> entry : extraMap.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
                arrayList.add(l.a);
            }
        }
        Nav.d(cVar.a.getContext()).C(bundle).z(str);
    }

    public final void T(@NotNull final SettingItemDTO settingItemDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129518069")) {
            iSurgeon.surgeon$dispatch("-129518069", new Object[]{this, settingItemDTO});
            return;
        }
        i.f(settingItemDTO, "data");
        o0 o0Var = this.b;
        o0Var.c.setText(settingItemDTO.getTitle());
        o0Var.b.setText(settingItemDTO.getContent());
        final String url = settingItemDTO.getUrl();
        if (url != null) {
            o0Var.b().setOnClickListener(new View.OnClickListener() { // from class: re1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.S(settingItemDTO, this, url, view);
                }
            });
        }
    }
}
