package com.ahe.android.hybridengine.animation;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f4939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f4940b;

    public final void a(@NonNull AHERootView aHERootView, @NonNull String str, @NonNull AHEWidgetNode aHEWidgetNode, @NonNull e0 e0Var, a.C0051a c0051a) {
        List linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621265657")) {
            iSurgeon.surgeon$dispatch("-1621265657", new Object[]{this, aHERootView, str, aHEWidgetNode, e0Var, c0051a});
            return;
        }
        if (this.f4940b == null) {
            this.f4940b = new HashMap();
        }
        AHEAnimationSpec aHEAnimationSpecD = e0Var.d();
        String str2 = aHEWidgetNode.getUserId() + "$" + aHEAnimationSpecD.getName();
        if (this.f4940b.get(str) != null) {
            linkedList = (List) this.f4940b.get(str);
            if (linkedList != null) {
                for (int i10 = 0; i10 < linkedList.size(); i10++) {
                    if (str2.equals(((i0) linkedList.get(i10)).a())) {
                        return;
                    }
                }
            }
        } else {
            linkedList = null;
        }
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        h0 h0Var = new h0();
        h0Var.f4994c = false;
        h0Var.f4974h = 0;
        h0Var.f4975i = 0;
        h0Var.f4976j = 0;
        h0Var.f4977k = 0;
        h0Var.f4978l = new WeakReference<>(aHEWidgetNode);
        com.ahe.android.hybridengine.n jSContextWrapper = aHERootView.getJSContextWrapper();
        if (jSContextWrapper != null) {
            jSContextWrapper.d();
        }
        h0Var.b(jSContextWrapper, e0Var, c0051a);
        linkedList.add(new i0(aHEWidgetNode, h0Var, aHEAnimationSpecD.getName()));
        this.f4940b.put(str, linkedList);
    }

    public final void b(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691665614")) {
            iSurgeon.surgeon$dispatch("-691665614", new Object[]{this, jSONObject});
            return;
        }
        if (this.f4940b == null || (string = (jSONObject2 = jSONObject.getJSONObject("params")).getString("sourceId")) == null) {
            return;
        }
        String string2 = jSONObject2.getString("action");
        List list = (List) this.f4940b.get(string);
        if (list == null) {
            return;
        }
        int iIntValue = jSONObject2.containsKey("offsetX") ? jSONObject2.getInteger("offsetX").intValue() : 0;
        int iIntValue2 = jSONObject2.containsKey("offsetY") ? jSONObject2.getInteger("offsetY").intValue() : 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            i0 i0Var = (i0) list.get(i10);
            if ("scroll_beigin".equalsIgnoreCase(string2)) {
                i0Var.f4981a.f();
            } else if ("scrolling".equalsIgnoreCase(string2)) {
                i0Var.f4981a.g(iIntValue, iIntValue2);
            } else if ("scroll_end".equalsIgnoreCase(string2)) {
                i0Var.f4981a.e(iIntValue, iIntValue2);
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915071192")) {
            iSurgeon.surgeon$dispatch("-915071192", new Object[]{this});
            return;
        }
        HashMap map = this.f4940b;
        if (map == null) {
            return;
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            List list = (List) this.f4940b.get((String) it.next());
            if (list != null) {
                list.clear();
            }
        }
        this.f4940b.clear();
        this.f4940b = null;
        HashMap map2 = this.f4939a;
        if (map2 != null) {
            map2.clear();
        }
    }

    public final void d(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862640062")) {
            iSurgeon.surgeon$dispatch("-862640062", new Object[]{this, recyclerView, "out_scroll"});
            return;
        }
        if (recyclerView == null || TextUtils.isEmpty("out_scroll")) {
            return;
        }
        if (this.f4939a == null) {
            this.f4939a = new HashMap();
        }
        this.f4939a.put("out_scroll", new WeakReference(recyclerView));
        recyclerView.addOnScrollListener(new b(this));
    }

    public final void e(AHEWidgetNode aHEWidgetNode, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578979211")) {
            iSurgeon.surgeon$dispatch("578979211", new Object[]{this, aHEWidgetNode, str});
            return;
        }
        if (this.f4940b == null) {
            return;
        }
        String str2 = aHEWidgetNode.getUserId() + "$" + str;
        for (String str3 : this.f4940b.keySet()) {
            List list = (List) this.f4940b.get(str3);
            LinkedList linkedList = new LinkedList();
            if (list != null) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    i0 i0Var = (i0) list.get(i10);
                    if (!i0Var.a().equals(str2)) {
                        linkedList.add(i0Var);
                    }
                }
                this.f4940b.put(str3, linkedList);
            }
        }
    }
}
