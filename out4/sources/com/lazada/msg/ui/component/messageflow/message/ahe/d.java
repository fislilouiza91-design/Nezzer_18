package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends gn1.b<f, c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final h d;
    public x0 e;
    public i f;
    public final HashMap<Integer, Integer> g;
    public final HashMap<Integer, Integer> h;
    public final a i;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @NonNull
        public final c a(@NonNull View view, @NonNull d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1323951588")) {
                return (c) iSurgeon.surgeon$dispatch("1323951588", new Object[]{this, view, dVar});
            }
            d dVar2 = d.this;
            return new c(dVar2.a, view, dVar, dVar2.e, dVar2.d, dVar2.f);
        }
    }

    public d(String str, @NonNull SessionBriefInfo sessionBriefInfo, @Nullable h hVar) {
        this.c = str;
        this.g = new HashMap<>(16);
        this.h = new HashMap<>(16);
        this.i = new a();
        this.d = hVar;
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292898155")) {
            iSurgeon.surgeon$dispatch("-1292898155", new Object[0]);
        }
    }

    public final int a(MsgViewDelegate.Host host, HashMap<Integer, Integer> map, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132813349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2132813349", new Object[]{this, host, map, Integer.valueOf(i)})).intValue();
        }
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), Integer.valueOf(host.allocateType()));
        }
        return map.get(Integer.valueOf(i)).intValue();
    }

    public final void b(x0 x0Var, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437926166")) {
            iSurgeon.surgeon$dispatch("1437926166", new Object[]{this, x0Var, iVar});
        } else {
            this.e = x0Var;
            this.f = iVar;
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907234666") ? (f) iSurgeon.surgeon$dispatch("-1907234666", new Object[]{this, map, map2}) : new f().a(map);
    }

    public final String getRenderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164116802") ? (String) iSurgeon.surgeon$dispatch("164116802", new Object[]{this}) : "ahe";
    }

    public final int getType(MessageVO<f> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234858034")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1234858034", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue();
        }
        return messageVO.direction == 1 ? a(this.a.i(), this.g, Integer.valueOf(messageVO.type).intValue()) : a(this.a.i(), this.h, Integer.valueOf(messageVO.type).intValue());
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608387109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1608387109", new Object[]{this, messageVO})).booleanValue();
        }
        x0 x0Var = this.e;
        return (x0Var == null || messageVO == null || k.d(x0Var, messageVO, this.d, this.f) == null) ? false : true;
    }

    public final gn1.h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-658705097") ? (c) iSurgeon.surgeon$dispatch("-658705097", new Object[]{this, viewGroup, Integer.valueOf(i)}) : (c) this.a.d(viewGroup, this.g.values().contains(Integer.valueOf(i)), this, this.i);
    }
}
