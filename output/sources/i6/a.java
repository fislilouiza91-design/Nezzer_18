package i6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public ArrayList f55740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AnimatorSet f55741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f55744e;

    /* JADX INFO: renamed from: i6.a$a, reason: collision with other inner class name */
    public class C0623a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0623a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1744048395")) {
                iSurgeon.surgeon$dispatch("1744048395", new Object[]{this, animator});
            } else {
                a.this.a();
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458374698")) {
            iSurgeon.surgeon$dispatch("1458374698", new Object[]{this});
            return;
        }
        if (this.f55743d) {
            return;
        }
        int i12 = this.f55744e;
        ArrayList arrayList = this.f55740a;
        if (i12 >= arrayList.size() - 1) {
            return;
        }
        int i13 = this.f55744e + 1;
        this.f55744e = i13;
        AnimatorSet animatorSet = (AnimatorSet) arrayList.get(i13);
        this.f55741b = animatorSet;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159640311")) {
            iSurgeon.surgeon$dispatch("159640311", new Object[]{this});
            return;
        }
        if (this.f55742c) {
            return;
        }
        this.f55742c = true;
        Iterator it = this.f55740a.iterator();
        while (it.hasNext()) {
            ((AnimatorSet) it.next()).addListener(new C0623a());
        }
        a();
    }

    public final void c() {
        AnimatorSet animatorSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783168881")) {
            iSurgeon.surgeon$dispatch("-1783168881", new Object[]{this});
            return;
        }
        this.f55743d = true;
        if (this.f55742c && (animatorSet = this.f55741b) != null) {
            animatorSet.end();
        }
    }
}
