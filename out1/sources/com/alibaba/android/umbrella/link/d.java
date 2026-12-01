package com.alibaba.android.umbrella.link;

import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9251a = new HashMap();

    public static d a(@Nullable bi.a aVar) {
        d dVar = new d();
        if (aVar == null) {
            dVar.b(CodeInputView.EMPTY_TEXT, "userData");
            return dVar;
        }
        boolean zA = m.a(CodeInputView.EMPTY_TEXT);
        HashMap map = aVar.f4546a;
        if (!zA) {
            map.put("msg", CodeInputView.EMPTY_TEXT);
        }
        dVar.b(map, "userData");
        return dVar;
    }

    public final void b(@Nullable Object obj, @Nullable String str) {
        if (m.a(str) || obj == null) {
            return;
        }
        this.f9251a.put(str, obj);
    }
}
