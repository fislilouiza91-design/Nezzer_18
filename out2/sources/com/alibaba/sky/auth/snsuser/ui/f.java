package com.alibaba.sky.auth.snsuser.ui;

import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements tl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthInfo a;
    public final /* synthetic */ SnsLoginActivity b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SnsLoginInfo a;

        public a(SnsLoginInfo snsLoginInfo) {
            this.a = snsLoginInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1992663570")) {
                iSurgeon.surgeon$dispatch("-1992663570", new Object[]{this});
            } else {
                f fVar = f.this;
                SnsLoginActivity.access$1000(fVar.b, fVar.a, this.a);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SnsLoginErrorInfo a;

        public b(SnsLoginErrorInfo snsLoginErrorInfo) {
            this.a = snsLoginErrorInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "494849263")) {
                iSurgeon.surgeon$dispatch("494849263", new Object[]{this});
            } else {
                f fVar = f.this;
                SnsLoginActivity.access$1100(fVar.b, fVar.a, this.a);
            }
        }
    }

    public f(SnsLoginActivity snsLoginActivity, SnsAuthInfo snsAuthInfo) {
        this.b = snsLoginActivity;
        this.a = snsAuthInfo;
    }

    @Override // tl.a
    public final void a(SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682189234")) {
            iSurgeon.surgeon$dispatch("682189234", new Object[]{this, snsLoginErrorInfo});
        } else {
            this.b.runOnUiThread(new b(snsLoginErrorInfo));
        }
    }

    @Override // tl.a
    public final void b(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811860526")) {
            iSurgeon.surgeon$dispatch("811860526", new Object[]{this, snsLoginInfo});
        } else {
            ql.a.e().w(this.a, snsLoginInfo);
            this.b.runOnUiThread(new a(snsLoginInfo));
        }
    }
}
