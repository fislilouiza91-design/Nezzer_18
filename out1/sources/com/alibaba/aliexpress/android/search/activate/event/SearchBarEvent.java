package com.alibaba.aliexpress.android.search.activate.event;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SearchBarEvent {

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6613a;

        public static a a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493534988")) {
                return (a) iSurgeon.surgeon$dispatch("-493534988", new Object[]{str});
            }
            a aVar = new a();
            aVar.f6613a = str;
            return aVar;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2102557747")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2102557747", new Object[]{this})).booleanValue();
            }
            String str = this.f6613a;
            return TextUtils.isEmpty(str) || str.length() == 0;
        }
    }
}
