package com.aliexpress.android.aesearch.srp.share.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import z10.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class SearchListParamsUseCase$1 extends FunctionReferenceImpl implements l<String, Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SearchListParamsUseCase$1(Object obj) {
        super(1, obj, j.class, "buildCommonParams", "buildCommonParams(Ljava/lang/String;)Ljava/util/Map;", 0);
    }

    @NotNull
    public final Map<String, String> invoke(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401137098")) {
            return (Map) iSurgeon.surgeon$dispatch("1401137098", new Object[]{this, str});
        }
        i.f(str, "p0");
        return ((j) ((CallableReference) this).receiver).a(str);
    }
}
