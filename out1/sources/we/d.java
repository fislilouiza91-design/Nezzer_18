package we;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Priority;
import com.bumptech.glide.i;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<TranscodeType> extends i<TranscodeType> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d() {
        throw null;
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a A(@NonNull Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "183678192") ? (d) iSurgeon.surgeon$dispatch("183678192", new Object[]{this, priority}) : super/*com.bumptech.glide.request.a*/.A(priority);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a F(@NonNull ef1.e eVar, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "10178142") ? (d) iSurgeon.surgeon$dispatch("10178142", new Object[]{this, eVar, obj}) : super/*com.bumptech.glide.request.a*/.F(eVar, obj);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a G(@NonNull ef1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177526726") ? (d) iSurgeon.surgeon$dispatch("177526726", new Object[]{this, cVar}) : super/*com.bumptech.glide.request.a*/.G(cVar);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a H(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966868172") ? (d) iSurgeon.surgeon$dispatch("-1966868172", new Object[]{this, Boolean.valueOf(z10)}) : super/*com.bumptech.glide.request.a*/.H(z10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a I(@Nullable Resources.Theme theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437516901") ? (d) iSurgeon.surgeon$dispatch("437516901", new Object[]{this, theme}) : super/*com.bumptech.glide.request.a*/.I(theme);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a K(@NonNull ef1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2076126952") ? (d) iSurgeon.surgeon$dispatch("-2076126952", new Object[]{this, iVar}) : L(iVar, true);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278691771") ? (d) iSurgeon.surgeon$dispatch("-1278691771", new Object[]{this, Boolean.TRUE}) : super/*com.bumptech.glide.request.a*/.N();
    }

    @NonNull
    @CheckResult
    public final i O(@Nullable com.bumptech.glide.request.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "170330098") ? (d) iSurgeon.surgeon$dispatch("170330098", new Object[]{this, fVar}) : (d) super.O(fVar);
    }

    @NonNull
    @CheckResult
    public final i T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793637275") ? (d) iSurgeon.surgeon$dispatch("-793637275", new Object[]{this}) : new d(this).a(i.J);
    }

    @NonNull
    @CheckResult
    public final i W(@Nullable com.bumptech.glide.request.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "961132297") ? (d) iSurgeon.surgeon$dispatch("961132297", new Object[]{this, fVar}) : (d) super.W(fVar);
    }

    @NonNull
    @CheckResult
    public final i X(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "491523301") ? (d) iSurgeon.surgeon$dispatch("491523301", new Object[]{this, uri}) : (d) super.X(uri);
    }

    @NonNull
    @CheckResult
    public final i Y(@Nullable @DrawableRes @RawRes Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2090414859") ? (d) iSurgeon.surgeon$dispatch("-2090414859", new Object[]{this, num}) : (d) super.Y(num);
    }

    @NonNull
    @CheckResult
    public final i Z(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2094786294") ? (d) iSurgeon.surgeon$dispatch("-2094786294", new Object[]{this, obj}) : (d) c0(obj);
    }

    @NonNull
    @CheckResult
    public final i a0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584309924") ? (d) iSurgeon.surgeon$dispatch("-1584309924", new Object[]{this, str}) : (d) c0(str);
    }

    @NonNull
    @CheckResult
    public final i b0(@Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "247659711") ? (d) iSurgeon.surgeon$dispatch("247659711", new Object[]{this, bArr}) : (d) super.b0(bArr);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a e(@NonNull Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2045054247") ? (d) iSurgeon.surgeon$dispatch("2045054247", new Object[]{this, cls}) : super/*com.bumptech.glide.request.a*/.e(cls);
    }

    @NonNull
    @CheckResult
    public final i e0(@Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404328472") ? (d) iSurgeon.surgeon$dispatch("-404328472", new Object[]{this, iVar}) : (d) super.e0(iVar);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a f(@NonNull com.bumptech.glide.load.engine.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "113381574") ? (d) iSurgeon.surgeon$dispatch("113381574", new Object[]{this, iVar}) : super/*com.bumptech.glide.request.a*/.f(iVar);
    }

    @NonNull
    @CheckResult
    public final i f0(@NonNull k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359489168") ? (d) iSurgeon.surgeon$dispatch("1359489168", new Object[]{this, kVar}) : (d) super.f0(kVar);
    }

    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final d<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-289478182") ? (d) iSurgeon.surgeon$dispatch("-289478182", new Object[]{this, aVar}) : (d) super.P(aVar);
    }

    @CheckResult
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final d<TranscodeType> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-492633019") ? (d) iSurgeon.surgeon$dispatch("-492633019", new Object[]{this}) : (d) super.S();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a i(@NonNull DownsampleStrategy downsampleStrategy) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1595054789") ? (d) iSurgeon.surgeon$dispatch("1595054789", new Object[]{this, downsampleStrategy}) : super/*com.bumptech.glide.request.a*/.i(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a j(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1523663265") ? (d) iSurgeon.surgeon$dispatch("-1523663265", new Object[]{this, Integer.valueOf(i10)}) : super/*com.bumptech.glide.request.a*/.j(i10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a k(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824091404") ? (d) iSurgeon.surgeon$dispatch("824091404", new Object[]{this, drawable}) : super/*com.bumptech.glide.request.a*/.k(drawable);
    }

    @NonNull
    public final com.bumptech.glide.request.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328423765")) {
            return (d) iSurgeon.surgeon$dispatch("-1328423765", new Object[]{this});
        }
        ((com.bumptech.glide.request.a) this).q = true;
        return this;
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-201426266") ? (d) iSurgeon.surgeon$dispatch("-201426266", new Object[]{this, Boolean.valueOf(z10)}) : super/*com.bumptech.glide.request.a*/.p(z10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "96558085") ? (d) iSurgeon.surgeon$dispatch("96558085", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.q();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "849734193") ? (d) iSurgeon.surgeon$dispatch("849734193", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.t();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1161449746") ? (d) iSurgeon.surgeon$dispatch("-1161449746", new Object[]{this}) : super/*com.bumptech.glide.request.a*/.u();
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a w(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-635666452") ? (d) iSurgeon.surgeon$dispatch("-635666452", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)}) : super/*com.bumptech.glide.request.a*/.w(i10, i11);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a x(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278435820") ? (d) iSurgeon.surgeon$dispatch("-1278435820", new Object[]{this, Integer.valueOf(i10)}) : super/*com.bumptech.glide.request.a*/.x(i10);
    }

    @NonNull
    @CheckResult
    public final com.bumptech.glide.request.a z(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942620471") ? (d) iSurgeon.surgeon$dispatch("942620471", new Object[]{this, drawable}) : super/*com.bumptech.glide.request.a*/.z(drawable);
    }
}
