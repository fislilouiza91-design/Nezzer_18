package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEOptimizeConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashSet f6915b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashSet f6916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6917b;

        public final AHEOptimizeConfig a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1265420386")) {
                return (AHEOptimizeConfig) iSurgeon.surgeon$dispatch("1265420386", new Object[]{this});
            }
            AHEOptimizeConfig aHEOptimizeConfig = new AHEOptimizeConfig();
            aHEOptimizeConfig.f6914a = this.f6917b;
            aHEOptimizeConfig.f6915b = this.f6916a;
            return aHEOptimizeConfig;
        }

        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "604443169")) {
                return (a) iSurgeon.surgeon$dispatch("604443169", new Object[]{this, 2});
            }
            this.f6917b = 2;
            return this;
        }

        public final a c(HashSet hashSet) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1830790245")) {
                return (a) iSurgeon.surgeon$dispatch("-1830790245", new Object[]{this, hashSet});
            }
            this.f6916a = hashSet;
            return this;
        }
    }
}
