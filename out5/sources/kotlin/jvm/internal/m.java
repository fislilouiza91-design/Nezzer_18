package kotlin.jvm.internal;

import java.util.List;
import kotlin.SinceKotlin;
import kotlin.reflect.KFunction;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class m {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public kotlin.reflect.d createKotlinClass(Class cls) {
        return new d(cls);
    }

    public KFunction function(FunctionReference functionReference) {
        return functionReference;
    }

    public kotlin.reflect.d getOrCreateKotlinClass(Class cls) {
        return new d(cls);
    }

    public kotlin.reflect.g getOrCreateKotlinPackage(Class cls, String str) {
        return new k(cls, str);
    }

    @SinceKotlin(version = "1.6")
    public kotlin.reflect.p mutableCollectionType(kotlin.reflect.p pVar) {
        t tVar = (t) pVar;
        return new t(pVar.a(), pVar.b(), tVar.c, tVar.d | 2);
    }

    public kotlin.reflect.i mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public kotlin.reflect.j mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public kotlin.reflect.k mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    @SinceKotlin(version = "1.6")
    public kotlin.reflect.p nothingType(kotlin.reflect.p pVar) {
        t tVar = (t) pVar;
        return new t(pVar.a(), pVar.b(), tVar.c, tVar.d | 4);
    }

    @SinceKotlin(version = "1.6")
    public kotlin.reflect.p platformType(kotlin.reflect.p pVar, kotlin.reflect.p pVar2) {
        return new t(pVar.a(), pVar.b(), pVar2, ((t) pVar).d);
    }

    public kotlin.reflect.m property0(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public kotlin.reflect.n property1(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public kotlin.reflect.o property2(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    @SinceKotlin(version = "1.1")
    public String renderLambdaToString(Lambda lambda) {
        return renderLambdaToString((g) lambda);
    }

    @SinceKotlin(version = "1.4")
    public void setUpperBounds(kotlin.reflect.q qVar, List<kotlin.reflect.p> upperBounds) {
        r rVar = (r) qVar;
        rVar.getClass();
        i.f(upperBounds, "upperBounds");
        if (rVar.d == null) {
            rVar.d = upperBounds;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + rVar + "' have already been initialized.").toString());
    }

    @SinceKotlin(version = "1.4")
    public kotlin.reflect.p typeOf(kotlin.reflect.f classifier, List<kotlin.reflect.r> arguments, boolean z) {
        i.f(classifier, "classifier");
        i.f(arguments, "arguments");
        return new t(classifier, arguments, null, z ? 1 : 0);
    }

    @SinceKotlin(version = "1.4")
    public kotlin.reflect.q typeParameter(Object obj, String str, KVariance kVariance, boolean z) {
        return new r(obj, str, kVariance);
    }

    public kotlin.reflect.d createKotlinClass(Class cls, String str) {
        return new d(cls);
    }

    public kotlin.reflect.d getOrCreateKotlinClass(Class cls, String str) {
        return new d(cls);
    }

    @SinceKotlin(version = "1.3")
    public String renderLambdaToString(g gVar) {
        String string = gVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith(KOTLIN_JVM_FUNCTIONS) ? string.substring(21) : string;
    }
}
