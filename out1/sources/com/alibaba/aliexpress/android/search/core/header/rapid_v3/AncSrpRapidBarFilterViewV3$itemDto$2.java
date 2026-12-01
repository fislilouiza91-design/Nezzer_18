package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "Landroid/view/View;", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AncSrpRapidBarFilterViewV3$itemDto$2 extends Lambda implements kv1.a<Map<View, FilterDTO>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AncSrpRapidBarFilterViewV3$itemDto$2 INSTANCE = new AncSrpRapidBarFilterViewV3$itemDto$2();

    public AncSrpRapidBarFilterViewV3$itemDto$2() {
        super(0);
    }

    @NotNull
    public final Map<View, FilterDTO> invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1737829421") ? (Map) iSurgeon.surgeon$dispatch("1737829421", new Object[]{this}) : new LinkedHashMap();
    }
}
