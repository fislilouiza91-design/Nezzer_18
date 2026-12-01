package z6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends a<ShapeData, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeData f17409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f17410j;

    public l(List<e7.a<ShapeData>> list) {
        super(list);
        this.f17409i = new ShapeData();
        this.f17410j = new Path();
    }

    @Override // z6.a
    public final Path g(e7.a<ShapeData> aVar, float f10) {
        ShapeData shapeData = aVar.f13047b;
        ShapeData shapeData2 = aVar.f13048c;
        ShapeData shapeData3 = this.f17409i;
        shapeData3.interpolateBetween(shapeData, shapeData2, f10);
        Path path = this.f17410j;
        PointF pointF = d7.h.f12837a;
        path.reset();
        PointF initialPoint = shapeData3.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        PointF pointF2 = d7.h.f12837a;
        pointF2.set(initialPoint.x, initialPoint.y);
        for (int i10 = 0; i10 < shapeData3.getCurves().size(); i10++) {
            CubicCurveData cubicCurveData = shapeData3.getCurves().get(i10);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            if (controlPoint1.equals(pointF2) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
            } else {
                path.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            pointF2.set(vertex.x, vertex.y);
        }
        if (shapeData3.isClosed()) {
            path.close();
        }
        return path;
    }
}
