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
    public ArrayList f13967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AnimatorSet f13968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13971e;

    /* JADX INFO: renamed from: i6.a$a, reason: collision with other inner class name */
    public class C0137a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0137a() {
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
        if (this.f13970d) {
            return;
        }
        int i10 = this.f13971e;
        ArrayList arrayList = this.f13967a;
        if (i10 >= arrayList.size() - 1) {
            return;
        }
        int i11 = this.f13971e + 1;
        this.f13971e = i11;
        AnimatorSet animatorSet = (AnimatorSet) arrayList.get(i11);
        this.f13968b = animatorSet;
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
        if (this.f13969c) {
            return;
        }
        this.f13969c = true;
        Iterator it = this.f13967a.iterator();
        while (it.hasNext()) {
            ((AnimatorSet) it.next()).addListener(new C0137a());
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
        this.f13970d = true;
        if (this.f13969c && (animatorSet = this.f13968b) != null) {
            animatorSet.end();
        }
    }
}
