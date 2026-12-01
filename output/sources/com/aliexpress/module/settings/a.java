package com.aliexpress.module.settings;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.network.networkspeed.ConnectionQuality;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements ph0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f35113c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35114a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f35115b = false;

    /* JADX INFO: renamed from: com.aliexpress.module.settings.a$a, reason: collision with other inner class name */
    public class C0314a implements t51.b.InterfaceC0951b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // t51.b.InterfaceC0951b
        public final void a(ConnectionQuality connectionQuality) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "48167230")) {
                iSurgeon.surgeon$dispatch("48167230", new Object[]{this, connectionQuality});
                return;
            }
            com.aliexpress.service.utils.l.a("CountSource2", "count2: end:2  facebook speed:" + connectionQuality.name(), new Object[0]);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.put("quality", String.valueOf(connectionQuality.ordinal()));
            hb0.b.a("painter", "speedTest", map, map2);
        }
    }

    public a() {
        t51.b.c().d(new C0314a());
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064090893") ? (a) iSurgeon.surgeon$dispatch("-1064090893", new Object[0]) : f35113c;
    }

    public static void e(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789976639")) {
            iSurgeon.surgeon$dispatch("1789976639", new Object[]{Boolean.valueOf(z12)});
        }
    }

    @Override // ph0.b
    public final /* synthetic */ String a() {
        return null;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417605621")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-417605621", new Object[]{this})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1054433425")) {
            iSurgeon2.surgeon$dispatch("-1054433425", new Object[]{this});
        } else if (!this.f35115b) {
            synchronized (this) {
                try {
                    if (!this.f35115b) {
                        d(com.aidc.immortal.a.f8351a.getSharedPreferences("qualityMode", 0).getInt("mode", 0));
                        this.f35115b = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f35114a;
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859191135")) {
            iSurgeon.surgeon$dispatch("859191135", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f35114a = i12;
        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.f8351a.getSharedPreferences("qualityMode", 0).edit();
        editorEdit.putInt("mode", i12);
        editorEdit.apply();
    }
}
