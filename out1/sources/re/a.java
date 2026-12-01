package re;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.engine.s;
import ef1.f;
import ef1.g;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import jf1.i;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements g<ByteBuffer, se.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15662a;

    public a(ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f15662a = arrayList;
        l.c(bVar, "Argument must not be null");
    }

    public final boolean a(@NonNull Object obj, @NonNull f fVar) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1723475040")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1723475040", new Object[]{this, byteBuffer, fVar})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final s b(@NonNull Object obj, int i10, int i11, @NonNull f fVar) throws IOException {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2 = (ByteBuffer) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586409709")) {
            return (s) iSurgeon.surgeon$dispatch("586409709", new Object[]{this, byteBuffer2, Integer.valueOf(i10), Integer.valueOf(i11), fVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1671771688")) {
            byteBuffer = (ByteBuffer) iSurgeon2.surgeon$dispatch("1671771688", new Object[]{this, byteBuffer2});
        } else {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer2.remaining());
            byteBufferAllocateDirect.put(byteBuffer2);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        se.a aVar = new se.a();
        aVar.f15805a = uf1.a.d(byteBuffer);
        aVar.f15810f = com.bumptech.glide.load.a.c(this.f15662a, byteBuffer);
        return new i(aVar);
    }
}
