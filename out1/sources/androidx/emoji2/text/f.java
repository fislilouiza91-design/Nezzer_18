package androidx.emoji2.text;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends EmojiCompat.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiCompat.a f2326a;

    public f(EmojiCompat.a aVar) {
        this.f2326a = aVar;
    }

    @Override // androidx.emoji2.text.EmojiCompat.g
    public final void a(@Nullable Throwable th2) {
        this.f2326a.f2309a.d(th2);
    }

    @Override // androidx.emoji2.text.EmojiCompat.g
    public final void b(@NonNull n nVar) {
        EmojiCompat.a aVar = this.f2326a;
        aVar.f2308c = nVar;
        aVar.f2307b = new i(aVar.f2308c, new EmojiCompat.h(), aVar.f2309a.f2306h);
        EmojiCompat emojiCompat = aVar.f2309a;
        emojiCompat.getClass();
        ArrayList arrayList = new ArrayList();
        emojiCompat.f2299a.writeLock().lock();
        try {
            emojiCompat.f2301c = 1;
            arrayList.addAll(emojiCompat.f2300b);
            emojiCompat.f2300b.clear();
            emojiCompat.f2299a.writeLock().unlock();
            emojiCompat.f2302d.post(new EmojiCompat.e(arrayList, emojiCompat.f2301c, null));
        } catch (Throwable th2) {
            emojiCompat.f2299a.writeLock().unlock();
            throw th2;
        }
    }
}
