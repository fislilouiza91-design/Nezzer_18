package jn1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.r;
import com.taobao.alivfssdk.cache.IAVFSCache;
import java.util.LinkedHashMap;
import kn1.c;
import kn1.d;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements kn1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // kn1.a
    public final void a(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741985456")) {
            iSurgeon.surgeon$dispatch("-741985456", new Object[]{this, cVar});
            return;
        }
        d dVarC = cVar.c();
        i.e(dVarC, "chain.request()");
        if (!i.a(dVarC.b().getPath(), "/app/call_phone.html")) {
            cVar.b(dVarC);
            return;
        }
        String string = dVarC.a().getString("phoneNumber");
        if (string == null || string.length() == 0) {
            return;
        }
        Context contextA = cVar.a();
        i.e(contextA, "chain.context()");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-686132922")) {
            iSurgeon2.surgeon$dispatch("-686132922", new Object[]{this, contextA, string});
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.fromParts("tel", string, null));
            if (!(contextA instanceof Activity)) {
                intent.addFlags(IAVFSCache.CACHE_KEY_NO_ENCRYPTION);
            }
            if (intent.resolveActivity(contextA.getPackageManager()) == null) {
                r.a("Page_IM_Custom", "action_dial_error", "", "", "", i0.e());
            } else {
                contextA.startActivity(intent);
                r.a("Page_IM_Custom", "action_dial", "", "", "", i0.e());
            }
        } catch (Exception e) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error", e.toString());
            r.a("Page_IM_Custom", "action_dial_error", "", "", "", linkedHashMap);
        }
    }
}
