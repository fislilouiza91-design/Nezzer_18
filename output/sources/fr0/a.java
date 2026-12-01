package fr0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderScript f52975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScriptIntrinsicYuvToRGB f52976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Type.Builder f52977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Type f52978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f52979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Allocation f52980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Allocation f52981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f52982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f52983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52984j;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629848908")) {
            iSurgeon.surgeon$dispatch("-1629848908", new Object[]{this});
            return;
        }
        Allocation allocation = this.f52980f;
        if (allocation != null) {
            allocation.destroy();
            this.f52980f = null;
        }
        Allocation allocation2 = this.f52981g;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f52981g = null;
        }
        Type type = this.f52979e;
        if (type != null) {
            type.destroy();
        }
        Type type2 = this.f52978d;
        if (type2 != null) {
            type2.destroy();
        }
    }

    public final synchronized Bitmap b(int i12, int i13, byte[] bArr) {
        Bitmap bitmapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838104637")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("838104637", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        try {
            if (this.f52982h != i12 || this.f52983i != i13 || this.f52977c == null) {
                a();
                RenderScript renderScript = this.f52975a;
                Type.Builder x12 = new Type.Builder(renderScript, Element.U8(renderScript)).setX(bArr.length);
                this.f52977c = x12;
                RenderScript renderScript2 = this.f52975a;
                Type typeCreate = x12.create();
                this.f52978d = typeCreate;
                this.f52980f = Allocation.createTyped(renderScript2, typeCreate, 1);
                RenderScript renderScript3 = this.f52975a;
                Type.Builder y12 = new Type.Builder(renderScript3, Element.RGBA_8888(renderScript3)).setX(i12).setY(i13);
                RenderScript renderScript4 = this.f52975a;
                Type typeCreate2 = y12.create();
                this.f52979e = typeCreate2;
                this.f52981g = Allocation.createTyped(renderScript4, typeCreate2, 1);
                this.f52982h = i12;
                this.f52983i = i13;
            }
            this.f52980f.copyFrom(bArr);
            this.f52976b.setInput(this.f52980f);
            this.f52976b.forEach(this.f52981g);
            bitmapC = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
            this.f52981g.copyTo(bitmapC);
        } catch (Exception unused) {
            bitmapC = c(i12, i13, bArr);
        }
        return bitmapC;
    }

    public final Bitmap c(int i12, int i13, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317214170")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1317214170", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new YuvImage(bArr, 17, i12, i13, null).compressToJpeg(new Rect(0, 0, i12, i13), 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        if (!this.f52984j) {
            this.f52984j = true;
        }
        return bitmapDecodeByteArray;
    }
}
