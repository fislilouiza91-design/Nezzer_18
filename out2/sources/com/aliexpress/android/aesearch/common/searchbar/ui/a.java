package com.aliexpress.android.aesearch.common.searchbar.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public a(@NotNull Context context) {
        this.a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945173342")) {
            iSurgeon.surgeon$dispatch("-945173342", new Object[]{this});
            return;
        }
        Context context = this.a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
    }

    public final void b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570214008")) {
            iSurgeon.surgeon$dispatch("1570214008", new Object[]{this, map});
        } else {
            i.f(map, "params");
            Nav.d(this.a).C(f(map)).z("https://msg.aliexpress.com/buyerMsgList.htm");
        }
    }

    public final void c(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493490500")) {
            iSurgeon.surgeon$dispatch("-493490500", new Object[]{this, map});
        } else {
            i.f(map, "params");
            Nav.d(this.a).C(f(map)).z("https://m.aliexpress.com/app/search/imageSearch.html");
        }
    }

    public final void d(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767863082")) {
            iSurgeon.surgeon$dispatch("1767863082", new Object[]{this, map});
        } else {
            i.f(map, "params");
            Nav.d(this.a).C(f(map)).z("https://m.aliexpress.com/search.htm");
        }
    }

    public final void e(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724177876")) {
            iSurgeon.surgeon$dispatch("1724177876", new Object[]{this, map});
        } else {
            i.f(map, "params");
            Nav.d(this.a).C(f(map)).z("https://m.aliexpress.com/app/search.htm");
        }
    }

    public final Bundle f(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-676228715")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-676228715", new Object[]{this, map});
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                bundle.putString(key, (String) value);
            } else if (value != null) {
                bundle.putString(key, value.toString());
            }
        }
        return bundle;
    }
}
