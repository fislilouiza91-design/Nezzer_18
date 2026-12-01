package y60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;
    public final boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        JSONObject fields = galaxyComponent.getFields();
        String string = fields != null ? fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        this.g = string;
        String string2 = fields != null ? fields.getString("originalPrice") : null;
        this.h = string2;
        this.i = fields != null ? fields.getString("title") : null;
        this.j = fields != null ? fields.getString("content") : null;
        this.k = (string == null || string.length() == 0 || string2 == null || string2.length() == 0) ? false : true;
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1432252826") ? (String) iSurgeon.surgeon$dispatch("1432252826", new Object[]{this}) : this.h;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1934963072") ? ((Boolean) iSurgeon.surgeon$dispatch("1934963072", new Object[]{this})).booleanValue() : this.k;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508042433") ? (String) iSurgeon.surgeon$dispatch("1508042433", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1271294245") ? (String) iSurgeon.surgeon$dispatch("-1271294245", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-610223878") ? (String) iSurgeon.surgeon$dispatch("-610223878", new Object[]{this}) : this.i;
    }
}
