package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEWidgetRefreshOption {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5668a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5669b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5670c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHERefreshChildrenStrategy {
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5671a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5672b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5673c = false;

        public final AHEWidgetRefreshOption a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "787449821")) {
                return (AHEWidgetRefreshOption) iSurgeon.surgeon$dispatch("787449821", new Object[]{this});
            }
            AHEWidgetRefreshOption aHEWidgetRefreshOption = new AHEWidgetRefreshOption();
            aHEWidgetRefreshOption.f5668a = this.f5671a;
            aHEWidgetRefreshOption.f5669b = this.f5672b;
            aHEWidgetRefreshOption.f5670c = this.f5673c;
            return aHEWidgetRefreshOption;
        }

        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424956836")) {
                return (a) iSurgeon.surgeon$dispatch("-1424956836", new Object[]{this, 2});
            }
            this.f5672b = 2;
            return this;
        }

        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-223715242")) {
                return (a) iSurgeon.surgeon$dispatch("-223715242", new Object[]{this, Boolean.TRUE});
            }
            this.f5671a = true;
            return this;
        }

        public final a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1877349847")) {
                return (a) iSurgeon.surgeon$dispatch("1877349847", new Object[]{this, Boolean.TRUE});
            }
            this.f5673c = true;
            return this;
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-868851240") ? ((Integer) iSurgeon.surgeon$dispatch("-868851240", new Object[]{this})).intValue() : this.f5669b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1453917612") ? ((Boolean) iSurgeon.surgeon$dispatch("-1453917612", new Object[]{this})).booleanValue() : this.f5668a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-610162249") ? ((Boolean) iSurgeon.surgeon$dispatch("-610162249", new Object[]{this})).booleanValue() : this.f5670c;
    }
}
