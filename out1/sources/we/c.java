package we;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import ef1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends com.bumptech.glide.request.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a A(@NonNull Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "302752658") ? (c) iSurgeon.surgeon$dispatch("302752658", new Object[]{this, priority}) : super/*com.bumptech.glide.request.a*/.A(priority);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a F(@NonNull ef1.e eVar, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1717730048") ? (c) iSurgeon.surgeon$dispatch("1717730048", new Object[]{this, eVar, obj}) : super/*com.bumptech.glide.request.a*/.F(eVar, obj);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a G(@NonNull ef1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1263411482") ? (c) iSurgeon.surgeon$dispatch("-1263411482", new Object[]{this, cVar}) : super/*com.bumptech.glide.request.a*/.G(cVar);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a H(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241100180") ? (c) iSurgeon.surgeon$dispatch("241100180", new Object[]{this, Boolean.TRUE}) : super/*com.bumptech.glide.request.a*/.H(true);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a I(@Nullable Resources.Theme theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1479163387") ? (c) iSurgeon.surgeon$dispatch("-1479163387", new Object[]{this, theme}) : super/*com.bumptech.glide.request.a*/.I(theme);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a K(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1487794630") ? (c) iSurgeon.surgeon$dispatch("-1487794630", new Object[]{this, iVar}) : L(iVar, true);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1906538343") ? (c) iSurgeon.surgeon$dispatch("1906538343", new Object[]{this, Boolean.TRUE}) : super/*com.bumptech.glide.request.a*/.N();
    }

    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final c a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762444474") ? (c) iSurgeon.surgeon$dispatch("762444474", new Object[]{this, aVar}) : super/*com.bumptech.glide.request.a*/.a(aVar);
    }

    @NonNull
    public final com.bumptech.glide.request.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1378282424") ? (c) iSurgeon.surgeon$dispatch("1378282424", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.b();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2000362533") ? (c) iSurgeon.surgeon$dispatch("2000362533", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.c();
    }

    @CheckResult
    public final Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672181479") ? (c) iSurgeon.surgeon$dispatch("1672181479", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.d();
    }

    @CheckResult
    public final com.bumptech.glide.request.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672181479") ? (c) iSurgeon.surgeon$dispatch("1672181479", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.d();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a e(@NonNull Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1540469367") ? (c) iSurgeon.surgeon$dispatch("-1540469367", new Object[]{this, cls}) : super/*com.bumptech.glide.request.a*/.e(cls);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a f(@NonNull com.bumptech.glide.load.engine.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1486455896") ? (c) iSurgeon.surgeon$dispatch("-1486455896", new Object[]{this, iVar}) : super/*com.bumptech.glide.request.a*/.f(iVar);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1547478246") ? (c) iSurgeon.surgeon$dispatch("-1547478246", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.g();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a i(@NonNull DownsampleStrategy downsampleStrategy) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400644635") ? (c) iSurgeon.surgeon$dispatch("-400644635", new Object[]{this, downsampleStrategy}) : super/*com.bumptech.glide.request.a*/.i(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a j(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "323797375") ? (c) iSurgeon.surgeon$dispatch("323797375", new Object[]{this, Integer.valueOf(i10)}) : super/*com.bumptech.glide.request.a*/.j(i10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a k(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-457653970") ? (c) iSurgeon.surgeon$dispatch("-457653970", new Object[]{this, drawable}) : super/*com.bumptech.glide.request.a*/.k(drawable);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a l(@NonNull DecodeFormat decodeFormat) {
        throw null;
    }

    @NonNull
    public final com.bumptech.glide.request.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677911947")) {
            return (c) iSurgeon.surgeon$dispatch("1677911947", new Object[]{this});
        }
        ((com.bumptech.glide.request.a) this).q = true;
        return this;
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264110022") ? (c) iSurgeon.surgeon$dispatch("264110022", new Object[]{this, Boolean.valueOf(z10)}) : super/*com.bumptech.glide.request.a*/.p(z10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-782835547") ? (c) iSurgeon.surgeon$dispatch("-782835547", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.q();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "837875473") ? (c) iSurgeon.surgeon$dispatch("837875473", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.t();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2023780368") ? (c) iSurgeon.surgeon$dispatch("2023780368", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.u();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a w(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "184632204") ? (c) iSurgeon.surgeon$dispatch("184632204", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)}) : super/*com.bumptech.glide.request.a*/.w(i10, i11);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a x(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26421748") ? (c) iSurgeon.surgeon$dispatch("26421748", new Object[]{this, Integer.valueOf(i10)}) : super/*com.bumptech.glide.request.a*/.x(i10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a z(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1887313049") ? (c) iSurgeon.surgeon$dispatch("1887313049", new Object[]{this, drawable}) : super/*com.bumptech.glide.request.a*/.z(drawable);
    }
}
