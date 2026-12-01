package com.alibaba.aliexpress.android.search.core.header.rapid.biz;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/alibaba/aliexpress/android/search/core/header/rapid/biz/NewCateDiscountPresenter$init$1$1", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/l;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NewCateDiscountPresenter$init$1$1 extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ a this$0;

    public NewCateDiscountPresenter$init$1$1(a aVar) {
        this.this$0 = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760329398")) {
            iSurgeon.surgeon$dispatch("1760329398", new Object[]{this, context, intent});
            return;
        }
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        Object obj = extras != null ? extras.get("param") : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (i.a(jSONObject != null ? jSONObject.getString("eventId") : null, "1001")) {
            this.this$0.getClass();
            this.this$0.getClass();
            throw null;
        }
    }
}
