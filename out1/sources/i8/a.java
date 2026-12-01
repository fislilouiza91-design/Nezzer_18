package i8;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f13993a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f13994b = {"shadingKeyword", "shadingKeyWord"};

    @NotNull
    public final AeSearchBarActionPointDTO a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038403048")) {
            return (AeSearchBarActionPointDTO) iSurgeon.surgeon$dispatch("2038403048", new Object[]{this, str});
        }
        AeSearchBarActionPointDTO aeSearchBarActionPointDTO = new AeSearchBarActionPointDTO();
        aeSearchBarActionPointDTO.placeholder = str;
        return aeSearchBarActionPointDTO;
    }

    @Nullable
    public final String b(@Nullable Context context, @Nullable Bundle bundle, @NotNull String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655700163") ? (String) iSurgeon.surgeon$dispatch("-655700163", new Object[]{this, context, bundle, strArr}) : b.f13995a.l(context, bundle, strArr);
    }

    @Nullable
    public final String c(@Nullable Context context, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1446106117") ? (String) iSurgeon.surgeon$dispatch("-1446106117", new Object[]{this, context, bundle}) : b(context, bundle, f13994b);
    }
}
